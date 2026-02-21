package com.moniepointdreamdevscodechallenge.service;

import com.moniepointdreamdevscodechallenge.dto.response.ProductFailureRate;
import com.moniepointdreamdevscodechallenge.dto.response.TotalAmountMerchant;

import java.util.List;
import java.util.Map;

public interface MerchantActivityService {
    TotalAmountMerchant getMerchantWithHighestSuccessfulTransactions();
    Map<String, Long> getUniqueMerchantsInAMonth();
    Map<String, Long> getUniqueMerchantsPerProduct();
    Map<String, Long> getKycConversionFunnel();
    List<ProductFailureRate> getFailureRatePerProduct();
}
