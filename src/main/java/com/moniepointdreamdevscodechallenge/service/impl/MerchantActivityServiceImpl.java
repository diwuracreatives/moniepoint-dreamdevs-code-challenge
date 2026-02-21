package com.moniepointdreamdevscodechallenge.service.impl;

import com.moniepointdreamdevscodechallenge.dto.response.ProductFailureRate;
import com.moniepointdreamdevscodechallenge.dto.response.TotalAmountMerchant;
import com.moniepointdreamdevscodechallenge.repository.MerchantActivityRepository;
import com.moniepointdreamdevscodechallenge.service.MerchantActivityService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class MerchantActivityServiceImpl implements MerchantActivityService {
    private final MerchantActivityRepository merchantActivityRepository;

    @Override
    public TotalAmountMerchant getMerchantWithHighestSuccessfulTransactions(){
        return merchantActivityRepository.findMerchantWithHighestSuccessfulTransactions();
    }

    @Override
    public Map<String, Long> getUniqueMerchantsInAMonth() {
        return merchantActivityRepository.countUniqueMerchantsPerMonth()
                .stream()
                .collect(Collectors.toMap(
                        row -> row[0].toString(),
                        row -> ((Number) row[1]).longValue(),
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }

    @Override
    public Map<String, Long> getUniqueMerchantsPerProduct() {
        return merchantActivityRepository.countUniqueMerchantsPerProduct()
                .stream()
                .collect(Collectors.toMap(
                        row -> (String) row[0],
                        row -> ((Number) row[1]).longValue(),
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }


    @Override
    public Map<String, Long> getKycConversionFunnel() {
        List<Object[]> results = merchantActivityRepository.getKycConversionFunnel();

        if (results == null || results.isEmpty()) {
            return new LinkedHashMap<>();
        }

        Object[] result = results.get(0);

        Map<String, Long> funnel = new LinkedHashMap<>();
        funnel.put("documents_submitted", Long.parseLong(result[0].toString()));
        funnel.put("verifications_completed", Long.parseLong(result[1].toString()));
        funnel.put("tier_upgrades", Long.parseLong(result[2].toString()));
        return funnel;
    }


    @Override
    public List<ProductFailureRate> getFailureRatePerProduct() {
        return merchantActivityRepository.getFailureRatePerProduct();
    }

}
