package com.moniepointdreamdevscodechallenge.repository;

import com.moniepointdreamdevscodechallenge.dto.response.ProductFailureRate;
import com.moniepointdreamdevscodechallenge.dto.response.TotalAmountMerchant;
import com.moniepointdreamdevscodechallenge.entity.MerchantActivity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MerchantActivityRepository extends JpaRepository<MerchantActivity,Long > {

    @Query(value = """
    SELECT merchant_id, SUM(amount) AS total_volume
    FROM merchant_activities
    WHERE status = 'SUCCESS'
    GROUP BY merchant_id
    ORDER BY total_volume DESC
    LIMIT 1
    """, nativeQuery = true)
    TotalAmountMerchant findMerchantWithHighestSuccessfulTransactions();

    @Query(value = """
    SELECT TO_CHAR(DATE_TRUNC('month', event_timestamp), 'YYYY-MM') AS month,
           COUNT(DISTINCT merchant_id) AS unique_merchants
    FROM merchant_activities
    WHERE status = 'SUCCESS'
    AND event_timestamp IS NOT NULL
    GROUP BY DATE_TRUNC('month', event_timestamp)
    ORDER BY month
    """, nativeQuery = true)
    List<Object[]> countUniqueMerchantsPerMonth();

    @Query(value = """
    SELECT 
        product,
        COUNT(DISTINCT merchant_id) AS unique_merchants
    FROM merchant_activities
    WHERE status = 'SUCCESS'
    GROUP BY product
    ORDER BY unique_merchants DESC
    """, nativeQuery = true)
    List<Object[]> countUniqueMerchantsPerProduct();

    @Query(value = """
    SELECT
        COUNT(DISTINCT CASE WHEN event_type = 'DOCUMENTS_SUBMITTED' THEN merchant_id END) AS documents_submitted,
        COUNT(DISTINCT CASE WHEN event_type = 'VERIFICATION_COMPLETED' THEN merchant_id END) AS verifications_completed,
        COUNT(DISTINCT CASE WHEN event_type = 'TIER_UPGRADE' THEN merchant_id END) AS tier_upgrades
    FROM merchant_activities
    WHERE status = 'SUCCESS'
    AND product = 'KYC'
    """, nativeQuery = true)
    List<Object[]> getKycConversionFunnel();

    @Query(value = """
    SELECT 
        product,
        ROUND(
            COUNT(CASE WHEN status = 'FAILED' THEN 1 END) * 100.0 /
            NULLIF(COUNT(CASE WHEN status IN ('SUCCESS', 'FAILED') THEN 1 END), 0)
        , 2) AS failure_rate
    FROM merchant_activities
    WHERE status != 'PENDING'
    GROUP BY product
    ORDER BY failure_rate DESC
    """, nativeQuery = true)
    List<ProductFailureRate> getFailureRatePerProduct();
}
