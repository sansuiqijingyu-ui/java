package com.campus.fashionswap.exception;

/** 物品不存在时抛出，由 GlobalExceptionHandler 统一转为 404 页面 */
public class ItemNotFoundException extends RuntimeException {

    public ItemNotFoundException(Long id) {
        super("物品不存在: id=" + id);
    }
}
