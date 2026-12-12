package com.campus.fashionswap.repository;

import com.campus.fashionswap.entity.FashionItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FashionItemRepository extends JpaRepository<FashionItem, Long> {

    List<FashionItem> findByStatusOrderByCreateTimeDesc(String status);

    List<FashionItem> findByCategoryOrderByCreateTimeDesc(String category);

    List<FashionItem> findByTitleContainingIgnoreCaseOrderByCreateTimeDesc(String title);
}
