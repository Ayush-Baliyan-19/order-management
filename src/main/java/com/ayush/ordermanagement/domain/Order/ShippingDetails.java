package com.ayush.ordermanagement.domain.Order;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShippingDetails {

    private String recipientName;
    private String phone;
    private String addressLine;
    private String city;
    private String postalCode;
}