package com.campus.fashionswap.controller;

import com.campus.fashionswap.entity.FashionItem;
import com.campus.fashionswap.service.FashionItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@Controller
public class FashionItemController {

    @Autowired
    private FashionItemService service;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("items", service.findAvailable());
        return "index";
    }

    @GetMapping("/items")
    public String list(@RequestParam(required = false) String keyword, Model model) {
        List<FashionItem> items = (keyword == null || keyword.isEmpty())
                ? service.findAll()
                : service.searchByTitle(keyword);
        model.addAttribute("items", items);
        model.addAttribute("keyword", keyword);
        return "list";
    }

    @GetMapping("/items/add")
    public String addForm(Model model) {
        model.addAttribute("item", new FashionItem());
        return "add";
    }

    @PostMapping("/items/add")
    public String addSubmit(@Valid @ModelAttribute("item") FashionItem item,
                            BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "add";
        }
        service.save(item);
        return "redirect:/items";
    }

    @GetMapping("/items/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        FashionItem item = service.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("无效ID: " + id));
        model.addAttribute("item", item);
        return "edit";
    }

    @PostMapping("/items/edit/{id}")
    public String editSubmit(@PathVariable Long id,
                             @Valid @ModelAttribute("item") FashionItem item,
                             BindingResult result) {
        if (result.hasErrors()) {
            return "edit";
        }
        item.setId(id);
        service.save(item);
        return "redirect:/items";
    }

    @GetMapping("/items/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/items";
    }

    @GetMapping("/items/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        FashionItem item = service.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("无效ID: " + id));
        model.addAttribute("item", item);
        return "view";
    }

    @PostMapping("/items/mark-swapped/{id}")
    public String markSwapped(@PathVariable Long id) {
        service.findById(id).ifPresent(item -> {
            item.setStatus("已交换");
            service.save(item);
        });
        return "redirect:/items";
    }
}
