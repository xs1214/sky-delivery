package com.sky.service;

import com.sky.dto.ShoppingCartDTO;
import com.sky.entity.ShoppingCart;

import java.util.List;

public interface ShoppCartService {





    /**
     * 添加购物车
     * @param shoppingDTO
     */
    void addShoppingCart(ShoppingCartDTO shoppingDTO);


    /**
     * 查看购物车
     * @return
     */
    List<ShoppingCart> showShoppingCart();


    /**
     * 清空购物车
     */
    void clearShoppingCart();

    /**
     * 删除购物车中的一个商品
     * @param shoppingDTO
     */
    void subShoppingCart(ShoppingCartDTO shoppingDTO);
}
