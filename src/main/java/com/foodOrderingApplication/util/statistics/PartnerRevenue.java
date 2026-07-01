package com.foodOrderingApplication.util.statistics;

public class PartnerRevenue {
    private final String partnerName;
    private final double revenue;

    public PartnerRevenue(String partnerName, double revenue) {
        this.partnerName = partnerName;
        this.revenue = revenue;
    }

    public String getPartnerName() { return partnerName; }
    public double getRevenue() { return revenue; }
}