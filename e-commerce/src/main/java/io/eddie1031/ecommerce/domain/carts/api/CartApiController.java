package io.dnlwjtud.ecommerce.domain.carts.api;

import io.dnlwjtud.base.model.web.BaseResponse;
import io.dnlwjtud.ecommerce.domain.carts.mapper.CartMapper;
import io.dnlwjtud.ecommerce.domain.carts.model.dto.CartDescription;
import io.dnlwjtud.ecommerce.domain.carts.model.dto.CartItemDescription;
import io.dnlwjtud.ecommerce.domain.carts.model.entity.Cart;
import io.dnlwjtud.ecommerce.domain.carts.model.entity.CartItem;
import io.dnlwjtud.ecommerce.domain.carts.model.vo.CreateCartItemRequest;
import io.dnlwjtud.ecommerce.domain.carts.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/carts")
public class CartApiController {

    private final CartService cartService;

    @GetMapping
    public BaseResponse<CartDescription> getDescription(
            @RequestHeader("X-CODE") String accountCode
    ) {
        Cart cart = cartService.getByAccountCode(accountCode);
        return new BaseResponse<>(
                CartMapper.toCartDescription(cart),
                "장바구니를 성공적으로 조회하였습니다"
        );
    }

    @PostMapping("/items")
    @ResponseStatus(HttpStatus.CREATED)
    public BaseResponse<CartItemDescription> appendItem(
            @RequestHeader("X-CODE") String accountCode,
            @RequestBody @Valid CreateCartItemRequest request
    ) {
        CartItem cartItem = cartService.appendItem(accountCode, request);
        return new BaseResponse<>(
                CartMapper.toCartItemDescription(cartItem),
                "장바구니에 항목이 성공적으로 추가되었습니다."
        );
    }

    @DeleteMapping("/items/{itemCode}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public BaseResponse<Void> deleteItem(
            @RequestHeader("X-CODE") String accountCode,
            @PathVariable String itemCode
    ) {
        cartService.deleteItem(accountCode, itemCode);
        return new BaseResponse<>(
                null,
                "장바구니에 항목이 성공적으로 삭제되었습니다."
        );
    }

    @PatchMapping("/items/{itemCode}/increase")
    public BaseResponse<CartItemDescription> increaseQuantity(
            @RequestHeader("X-CODE") String accountCode,
            @PathVariable String itemCode
    ) {
        CartItem cartItem = cartService.increaseQuantity(accountCode, itemCode);
        return new BaseResponse<>(
                CartMapper.toCartItemDescription(cartItem),
                "장바구니 항목 갯수가 성공적으로 증가하였습니다."
        );
    }

    @PatchMapping("/items/{itemCode}/decrease")
    public BaseResponse<CartItemDescription> decreaseQuantity(
            @RequestHeader("X-CODE") String accountCode,
            @PathVariable String itemCode
    ) {
        CartItem cartItem = cartService.decreaseQuantity(accountCode, itemCode);
        return new BaseResponse<>(
                CartMapper.toCartItemDescription(cartItem),
                "장바구니 항목 갯수가 성공적으로 감소되었습니다."
        );
    }




}
