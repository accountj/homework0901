package com.kh.homework0901.order;


public class OrderException extends  RuntimeException {

    public OrderException() {

    }

    public OrderException(String message) {
        super(message);
    }
}
