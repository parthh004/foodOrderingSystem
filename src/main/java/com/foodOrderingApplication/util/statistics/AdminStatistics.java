package com.foodOrderingApplication.util.statistics;

public class AdminStatistics {
    private final long totalOrders;
    private final long deliveredOrders;
    private final long cancelledOrders;
    private final double totalRevenue;
    private final int totalCustomers;
    private final int totalPartners;

    public AdminStatistics(long totalOrders, long deliveredOrders, long cancelledOrders,
                           double totalRevenue, int totalCustomers, int totalPartners) {
        this.totalOrders = totalOrders;
        this.deliveredOrders = deliveredOrders;
        this.cancelledOrders = cancelledOrders;
        this.totalRevenue = totalRevenue;
        this.totalCustomers = totalCustomers;
        this.totalPartners = totalPartners;
    }

    public long getTotalOrders() { return totalOrders; }
    public long getDeliveredOrders() { return deliveredOrders; }
    public long getCancelledOrders() { return cancelledOrders; }
    public double getTotalRevenue() { return totalRevenue; }
    public int getTotalCustomers() { return totalCustomers; }
    public int getTotalPartners() { return totalPartners; }
}