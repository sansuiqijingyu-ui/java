package com.campus.fashionswap.repository;

import com.campus.fashionswap.entity.FashionItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FashionItemRepository extends JpaRepository<FashionItem, Long> {

    /**
     * 组合条件查询：关键字（标题模糊）+ 分类 + 状态，任意条件为空则忽略。
     * 用一条 JPQL 覆盖列表页的所有筛选组合，避免大量重复方法。
     */
    @Query("""
            select i from FashionItem i
            where (:keyword is null or lower(i.title) like lower(concat('%', :keyword, '%')))
              and (:category is null or i.category = :category)
              and (:status is null or i.status = :status)
            order by i.createTime desc
            """)
    List<FashionItem> search(@Param("keyword") String keyword,
                             @Param("category") String category,
                             @Param("status") String status);

    long countByStatus(String status);
}
