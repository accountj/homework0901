package com.kh.homework0901.order;

import com.kh.homework0901.member.MemberEntity;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Entity
@Table(name = "PURCHASE_ORDER")
@Getter
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long no;
    private Long totalPrice;
    private String address;
    private String paymentMethod;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "buyerNo", nullable = false)
    private MemberEntity buyer;

    private String delYn;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public OrderEntity() {
        delYn = "N";
        createdAt = LocalDateTime.now();
    }

    public static OrderEntity from(OrderDto dto, MemberEntity buyer) {
        OrderEntity entity = new OrderEntity();
        entity.totalPrice = dto.getTotalPrice();
        entity.address = dto.getAddress();
        entity.paymentMethod = dto.getPaymentMethod();
        entity.buyer = buyer;

        return entity;
    }

    public void delete() {
        this.delYn = "Y";
        this.updatedAt = LocalDateTime.now();
    }

    public void update(OrderDto dto) {
        this.totalPrice = dto.getTotalPrice();
        this.address = dto.getAddress();
        this.paymentMethod = dto.getPaymentMethod();
        this.updatedAt = LocalDateTime.now();
    }
}
