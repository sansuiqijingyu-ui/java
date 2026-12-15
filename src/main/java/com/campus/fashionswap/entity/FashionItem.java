package com.campus.fashionswap.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "fashion_item")
public class FashionItem {

    public static final String STATUS_AVAILABLE = "可交换";
    public static final String STATUS_SWAPPED = "已交换";
    public static final String STATUS_OFF_SHELF = "已下架";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "标题不能为空")
    @Size(max = 100, message = "标题最多100字符")
    private String title;

    @NotBlank(message = "分类不能为空")
    private String category; // 上衣 / 裤子 / 鞋子 / 配饰 / 其他

    private String size;

    @NotBlank(message = "成色不能为空")
    private String conditionLevel; // 全新 / 九成新 / 八成新 / 七成新及以下

    @Size(max = 500)
    private String description;

    @NotBlank(message = "联系方式不能为空")
    private String contact;

    private String status = STATUS_AVAILABLE; // 可交换 / 已交换 / 已下架

    @Column(updatable = false)
    private LocalDateTime createTime;

    private LocalDateTime updateTime;

    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
        updateTime = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updateTime = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getSize() { return size; }
    public void setSize(String size) { this.size = size; }

    public String getConditionLevel() { return conditionLevel; }
    public void setConditionLevel(String conditionLevel) { this.conditionLevel = conditionLevel; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }

    public LocalDateTime getUpdateTime() { return updateTime; }
    public void setUpdateTime(LocalDateTime updateTime) { this.updateTime = updateTime; }
}
