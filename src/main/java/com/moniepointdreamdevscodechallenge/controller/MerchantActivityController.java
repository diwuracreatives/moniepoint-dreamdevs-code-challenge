package com.moniepointdreamdevscodechallenge.controller;

import com.moniepointdreamdevscodechallenge.dto.response.ProductFailureRate;
import com.moniepointdreamdevscodechallenge.dto.response.TotalAmountMerchant;
import com.moniepointdreamdevscodechallenge.service.MerchantActivityService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RequestMapping("/analytics/")
@RestController
@RequiredArgsConstructor
@Tag(name = "Merchant Activity Analytics", description = "Endpoints for Merchant Activity Analytics")
public class MerchantActivityController {
     private final MerchantActivityService merchantActivityService;

     @GetMapping("top-merchant")
     @ResponseStatus(HttpStatus.OK)
     @Operation(
             summary = "Get top merchant",
             description = "Returns the merchant with the highest total successful transaction amount across all products"
     )
     public TotalAmountMerchant getTopMerchantWithHighestSuccessfulTransactions() {
         return merchantActivityService.getMerchantWithHighestSuccessfulTransactions();
     }

     @GetMapping("monthly-active-merchants")
     @ResponseStatus(HttpStatus.OK)
     @Operation(
             summary = "Get monthly active merchants",
             description = "Returns count of unique merchants with at least one successful event per month"
     )
     public ResponseEntity<Map<String, Long>> getUniqueMerchantsInAMonth() {
          Map<String, Long> result = merchantActivityService.getUniqueMerchantsInAMonth();
          return ResponseEntity.ok(result);
     }

     @GetMapping("product-adoption")
     @ResponseStatus(HttpStatus.OK)
     @Operation(
             summary = "Get product adoption",
             description = "Returns unique merchant count per product, sorted by count highest first"
     )
     public ResponseEntity<Map<String, Long>>getUniqueMerchantsPerProduct() {
          Map<String, Long> result = merchantActivityService.getUniqueMerchantsPerProduct();
          return ResponseEntity.ok(result);
     }

     @GetMapping("/kyc-funnel")
     @ResponseStatus(HttpStatus.OK)
     @Operation(
             summary = "Get KYC conversion funnel",
             description = "Returns unique merchants at each KYC stage for successful events only"
     )
     public ResponseEntity<Map<String, Long>> getKycConversionFunnel() {
          return ResponseEntity.ok(merchantActivityService.getKycConversionFunnel());
     }

     @GetMapping("/failure-rate-per-product")
     @Operation(
             summary = "Get failure rates per product",
             description = "Returns failure rate per product: (FAILED / (SUCCESS + FAILED)) x 100, excluding PENDING, sorted by rate descending"
     )
     public ResponseEntity<List<ProductFailureRate>> getFailureRatePerProduct() {
          return ResponseEntity.ok(merchantActivityService.getFailureRatePerProduct());
     }
}