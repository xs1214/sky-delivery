package com.sky.controller.user;

import com.sky.dto.ShoppingCartDTO;
import com.sky.entity.Category;
import com.sky.entity.ShoppingCart;
import com.sky.result.Result;
import com.sky.service.ShoppCartService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/shoppingCart")
@Slf4j
public class ShoppingCartController {

    @Autowired
    private ShoppCartService shoppCartService;

    /**
     * 添加购物车
     *
     * @param shoppingDTO
     * @return
     */
    @PostMapping("/add")
    public Result add(@RequestBody ShoppingCartDTO shoppingDTO) {
        log.info("添加购物车,商品信息为：{}", shoppingDTO);

        shoppCartService.addShoppingCart(shoppingDTO);

        return Result.success();
    }


    /**
     * 查看购物车
     *
     * @return
     */

    @GetMapping("/list")
    public Result<List<ShoppingCart>> list() {
        List<ShoppingCart> list = shoppCartService.showShoppingCart();
        return Result.success(list);
    }

    /**
     * 清空购物车
     */
    @DeleteMapping("/clean")
    public Result clear() {
        shoppCartService.clearShoppingCart();
        return Result.success();
    }

    /**
     * 删除购物车中的一个商品
     */
    @PostMapping("/sub")
    public Result sub(@RequestBody ShoppingCartDTO shoppingDTO) {
        log.info("删除购物车中的一个商品,商品信息为：{}", shoppingDTO);
        shoppCartService.subShoppingCart(shoppingDTO);
        return Result.success();
    }
}
