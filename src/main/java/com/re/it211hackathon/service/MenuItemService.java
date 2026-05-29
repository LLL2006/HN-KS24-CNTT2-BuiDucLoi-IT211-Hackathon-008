package com.re.it211hackathon.service;

import com.re.it211hackathon.model.dto.MenuItemRequest;
import com.re.it211hackathon.model.dto.MenuItemResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MenuItemService {

    MenuItemResponse create(MenuItemRequest request);

    Page<MenuItemResponse> getAll(String keyword, Pageable pageable);

    MenuItemResponse updatePut(Long id, MenuItemRequest request);

    MenuItemResponse updatePatch(Long id, MenuItemRequest request);

    void delete(Long id);

}
