package com.kh.homework0901.order;

import com.kh.homework0901.member.MemberEntity;
import com.kh.homework0901.member.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.Member;
import java.util.List;


@Service
@Transactional
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final MemberRepository memberRepository;

    public Long insert(OrderDto dto) {
        MemberEntity memberEntity = memberRepository.findByNo(dto.getBuyerId());
        OrderEntity orderEntity = OrderEntity.from(dto, memberEntity);
        orderRepository.insert(orderEntity);

        return orderEntity.getNo();
    }

    public OrderDto findOrderByNo(Long no) {
        OrderEntity entity = orderRepository.findOrderByNo(no);

        return OrderDto.from(entity);
    }

    public List<OrderDto> findOrderAll() {
        List<OrderEntity> entityList = orderRepository.findOrderAll();

        return entityList.stream().map(OrderDto::from).toList();
    }

    public void delete(Long no, Long loginMemberNo) {
        OrderEntity entity = orderRepository.findOrderByNo(no);
        if(entity.getBuyer().getNo() != loginMemberNo) {
            throw new OrderException("[ORDER-001]");
        }

        entity.delete();
    }

    public void updateOrder(OrderDto dto, Long loginMemberNo) {
        OrderEntity entity = orderRepository.findOrderByNo(dto.getNo());
        if(entity.getBuyer().getNo() != loginMemberNo) {
            throw new OrderException("[ORDER-002]");
        }
        entity.update(dto);
    }
}
