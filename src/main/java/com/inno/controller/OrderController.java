package com.inno.controller;

import com.inno.service.dto.OrderDtoRequest;
import com.inno.service.dto.OrderDtoResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

public interface OrderController extends BaseController<OrderDtoRequest, OrderDtoResponse, Long> {

    ResponseEntity<Page<OrderDtoResponse>> findAll(String status, LocalDateTime createdFrom, LocalDateTime createdTo, Pageable pageable);

}
