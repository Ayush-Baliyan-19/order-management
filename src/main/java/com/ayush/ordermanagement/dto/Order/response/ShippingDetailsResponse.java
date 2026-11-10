package com.ayush.ordermanagement.dto.Order.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShippingDetailsResponse {

    private String recipientName;
    private String phone;
    private String addressLine;
    private String city;
    private String postalCode;
}