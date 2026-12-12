package com.campus.fashionswap.service;

import com.campus.fashionswap.entity.FashionItem;
import com.campus.fashionswap.repository.FashionItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FashionItemService {

    @Autowired
    private FashionItemRepository repository;

    public List<FashionItem> findAll() {
        return repository.findAll();
    }

    public List<FashionItem> findAvailable() {
        return repository.findByStatusOrderByCreateTimeDesc("可交换");
    }

    public Optional<FashionItem> findById(Long id) {
        return repository.findById(id);
    }

    public FashionItem save(FashionItem item) {
        return repository.save(item);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public List<FashionItem> searchByTitle(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return findAll();
        }
        return repository.findByTitleContainingIgnoreCaseOrderByCreateTimeDesc(keyword.trim());
    }
}
