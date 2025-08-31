package com.kh.homework0901.order;

import com.kh.homework0901.member.MemberDto;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.lang.reflect.Member;
import java.util.List;

@RestController
@RequestMapping("api/order")
@RequiredArgsConstructor
public class OrderApiController {

    private final OrderService service;

    @PostMapping
    public Long insert(@RequestBody OrderDto dto, HttpSession session) {
        MemberDto loginMemberDto = (MemberDto) session.getAttribute("loginMemberDto");
        dto.setBuyerId(loginMemberDto.getNo());

        return service.insert(dto);
    }

    @GetMapping("{no}")
    public OrderDto findOrderByNo(@PathVariable Long no) {
        return service.findOrderByNo(no);
    }

    @GetMapping
    public List<OrderDto> findOrderAll() {
        return service.findOrderAll();
    }

    @DeleteMapping("{no}")
    public void deleteOrderByNo(@PathVariable Long no, HttpSession session) {
        MemberDto loginMemberDto = (MemberDto) session.getAttribute("loginMemberDto");
        Long buyerNo = loginMemberDto.getNo();
        service.delete(no, buyerNo);
    }

    @PutMapping
    public void updateOrder(@RequestBody OrderDto dto, HttpSession session) {
        MemberDto loginMemberDto = (MemberDto) session.getAttribute("loginMemberDto");
        Long buyerNo = loginMemberDto.getNo();
        service.updateOrder(dto, buyerNo);
    }


}
