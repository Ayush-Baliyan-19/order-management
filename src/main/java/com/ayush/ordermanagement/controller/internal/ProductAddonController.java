package com.ayush.ordermanagement.controller.internal;

import com.ayush.ordermanagement.dto.ProductAddon.request.CreateProductAddonRequest;
import com.ayush.ordermanagement.dto.ProductAddon.response.CreateProductAddonResponse;
import com.ayush.ordermanagement.dto.ProductAddon.response.ProductAddonResponse;
import com.ayush.ordermanagement.service.ProductAddonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/internal/product-addon")
@RequiredArgsConstructor
public class ProductAddonController {

 private final ProductAddonService productAddonService;

 @PostMapping
 public CreateProductAddonResponse createProductAddon(
         @RequestBody CreateProductAddonRequest request) {
  return productAddonService.createProductAddon(request);
 }

 @GetMapping("/{addonId}")
 public ProductAddonResponse getProductAddon(
         @PathVariable Integer addonId) {
  return productAddonService.getProductAddon(addonId);
 }
}