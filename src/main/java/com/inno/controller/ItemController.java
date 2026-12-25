package com.inno.controller;

import com.inno.service.dto.ItemDtoRequest;
import com.inno.service.dto.ItemDtoResponse;
import com.inno.service.dto.OrderDtoResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

public interface ItemController extends BaseController<ItemDtoRequest, ItemDtoResponse, Long> {
    ResponseEntity<Page<ItemDtoResponse>> findAll(String search, Pageable pageable);

}
