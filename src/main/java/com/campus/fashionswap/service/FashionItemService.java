package com.campus.fashionswap.service;

import com.campus.fashionswap.entity.FashionItem;
import com.campus.fashionswap.exception.ItemNotFoundException;
import com.campus.fashionswap.repository.FashionItemRepository;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class FashionItemService {

    /** 物品可选分类，顺序即页面展示顺序 */
    public static final List<String> CATEGORIES =
            List.of("上衣", "裤子", "裙子", "鞋子", "配饰", "其他");

    private final FashionItemRepository repository;

    // 构造器注入，便于测试且保证依赖不可变
    public FashionItemService(FashionItemRepository repository) {
        this.repository = repository;
    }

    public List<FashionItem> findAll() {
        return repository.findAll();
    }

    public List<FashionItem> findAvailable() {
        return repository.search(null, null, FashionItem.STATUS_AVAILABLE);
    }

    public FashionItem getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ItemNotFoundException(id));
    }

    public FashionItem save(FashionItem item) {
        return repository.save(item);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    /** 列表页组合筛选：关键字 + 分类 + 状态 */
    public List<FashionItem> search(String keyword, String category, String status) {
        return repository.search(trimToNull(keyword), trimToNull(category), trimToNull(status));
    }

    /** 首页统计：各状态数量，用于展示平台活跃度 */
    public Map<String, Long> stats() {
        Map<String, Long> stats = new LinkedHashMap<>();
        stats.put("available", repository.countByStatus(FashionItem.STATUS_AVAILABLE));
        stats.put("swapped", repository.countByStatus(FashionItem.STATUS_SWAPPED));
        stats.put("total", repository.count());
        return stats;
    }

    private static String trimToNull(String s) {
        if (s == null) {
            return null;
        }
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }
}
