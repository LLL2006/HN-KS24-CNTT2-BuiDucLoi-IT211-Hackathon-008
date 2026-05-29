package com.re.it211hackathon.model.dto;

import com.re.it211hackathon.model.entity.ItemStatus;
import lombok.Data;

@Data
public class MenuItemResponse {
    private Long id;
    private String name;
    private String category;
    private Double price;
    private ItemStatus status;
}
