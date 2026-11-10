package com.ayush.ordermanagement.dto.Order.request;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShippingDetailsRequest {

    private String recipientName;
    private String phone;
    private String addressLine;
    private String city;
    private String postalCode;
}