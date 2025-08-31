package com.kh.homework0901.order;

import com.kh.homework0901.member.MemberEntity;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
public class OrderDto {

    private Long no;
    private Long totalPrice;
    private String address;
    private String paymentMethod;

    private Long buyerId;
    private String buyerNick;

    private String delYn;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static OrderDto from(OrderEntity entity) {
        OrderDto dto = new OrderDto();
        dto.no = entity.getNo();
        dto.totalPrice = entity.getTotalPrice();
        dto.address = entity.getAddress();
        dto.paymentMethod = entity.getPaymentMethod();
        dto.buyerId = entity.getBuyer().getNo();
        dto.buyerNick = entity.getBuyer().getUserNick();
        dto.delYn = entity.getDelYn();
        dto.createdAt = entity.getCreatedAt();
        dto.updatedAt = entity.getUpdatedAt();

        return dto;
    }
}
