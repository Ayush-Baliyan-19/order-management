package com.ayush.ordermanagement.dto.OrderItem.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductSnapshotResponse {

    private String name;
    private String description;
    private Integer unitPrice;
    private List<AddonSnapshotResponse> addons;
}