package com.moniepointdreamdevscodechallenge.enums;

public enum EventType {
    CARD_TRANSACTION(Product.POS),
    CASH_WITHDRAWAL(Product.POS),
    TRANSFER(Product.POS),

    AIRTIME_PURCHASE(Product.AIRTIME),
    DATA_PURCHASE(Product.AIRTIME),

    ELECTRICITY(Product.BILLS),
    CABLE_TV(Product.BILLS),
    INTERNET(Product.BILLS),
    WATER(Product.BILLS),
    BETTING(Product.BILLS),

    SUPPLIER_PAYMENT(Product.CARD_PAYMENT),
    INVOICE_PAYMENT(Product.CARD_PAYMENT),

    DEPOSIT(Product.SAVINGS),
    WITHDRAWAL(Product.SAVINGS),
    INTEREST_CREDIT(Product.SAVINGS),
    AUTO_SAVE(Product.SAVINGS),

    SALE_RECORDED(Product.MONIEBOOK),
    INVENTORY_UPDATE(Product.MONIEBOOK),
    EXPENSE_LOGGED(Product.MONIEBOOK),

    DOCUMENT_SUBMITTED(Product.KYC),
    VERIFICATION_COMPLETED(Product.KYC),
    TIER_UPGRADE(Product.KYC);

    private final Product product;
    EventType(Product product) {
        this.product = product;
    }

    public Product getProduct() {
        return product;
    }
}
