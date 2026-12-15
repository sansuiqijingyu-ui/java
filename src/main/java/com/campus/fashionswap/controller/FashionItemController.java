package com.campus.fashionswap.controller;

import com.campus.fashionswap.entity.FashionItem;
import com.campus.fashionswap.service.FashionItemService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class FashionItemController {

    private final FashionItemService service;

    public FashionItemController(FashionItemService service) {
        this.service = service;
    }

    /** 首页：最新可交换物品（取前 6 件）+ 平台统计 + 分类导航 */
    @GetMapping("/")
    public String home(Model model) {
        List<FashionItem> available = service.findAvailable();
        model.addAttribute("latestItems", available.subList(0, Math.min(6, available.size())));
        model.addAttribute("availableCount", available.size());
        model.addAttribute("stats", service.stats());
        model.addAttribute("categories", FashionItemService.CATEGORIES);
        return "index";
    }

    /** 列表页：关键字 + 分类 + 状态组合筛选 */
    @GetMapping("/items")
    public String list(@RequestParam(required = false) String keyword,
                       @RequestParam(required = false) String category,
                       @RequestParam(required = false) String status,
                       Model model) {
        model.addAttribute("items", service.search(keyword, category, status));
        model.addAttribute("keyword", keyword);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("selectedStatus", status);
        model.addAttribute("categories", FashionItemService.CATEGORIES);
        return "list";
    }

    /** 详情页 */
    @GetMapping("/items/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        model.addAttribute("item", service.getById(id));
        return "view";
    }

    @GetMapping("/items/add")
    public String addForm(Model model) {
        model.addAttribute("item", new FashionItem());
        return "add";
    }

    @PostMapping("/items/add")
    public String addSubmit(@Valid @ModelAttribute("item") FashionItem item,
                            BindingResult result,
                            RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "add";
        }
        service.save(item);
        redirect.addFlashAttribute("message", "「" + item.getTitle() + "」发布成功，等待有缘人来交换吧！");
        redirect.addFlashAttribute("messageType", "success");
        return "redirect:/items";
    }

    @GetMapping("/items/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("item", service.getById(id));
        return "edit";
    }

    @PostMapping("/items/edit/{id}")
    public String editSubmit(@PathVariable Long id,
                             @Valid @ModelAttribute("item") FashionItem item,
                             BindingResult result,
                             RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return "edit";
        }
        item.setId(id);
        service.save(item);
        redirect.addFlashAttribute("message", "修改已保存。");
        redirect.addFlashAttribute("messageType", "success");
        return "redirect:/items/view/" + id;
    }

    /** 删除改为 POST 请求，避免 GET 链接被浏览器预取/爬虫误触发 */
    @PostMapping("/items/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        FashionItem item = service.getById(id);
        service.deleteById(id);
        redirect.addFlashAttribute("message", "「" + item.getTitle() + "」已删除。");
        redirect.addFlashAttribute("messageType", "warning");
        return "redirect:/items";
    }

    @PostMapping("/items/mark-swapped/{id}")
    public String markSwapped(@PathVariable Long id, RedirectAttributes redirect) {
        FashionItem item = service.getById(id);
        item.setStatus(FashionItem.STATUS_SWAPPED);
        service.save(item);
        redirect.addFlashAttribute("message", "恭喜！「" + item.getTitle() + "」已标记为交换成功。");
        redirect.addFlashAttribute("messageType", "success");
        return "redirect:/items/view/" + id;
    }
}
