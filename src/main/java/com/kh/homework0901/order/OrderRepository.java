package com.kh.homework0901.order;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
@RequiredArgsConstructor
public class OrderRepository {

    private final EntityManager em;

    public void insert(OrderEntity entity) {
        em.persist(entity);
    }

    public OrderEntity findOrderByNo(Long no) {
        return em.find(OrderEntity.class, no);

    }

    public List<OrderEntity> findOrderAll() {
        String jpql = "select o from OrderEntity o where o.delYn = 'N' order by o.no desc";

        return em.createQuery(jpql, OrderEntity.class).getResultList();
    }
}
