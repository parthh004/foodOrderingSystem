package com.foodOrderingApplication.controller;

import com.foodOrderingApplication.entity.DeliveryPartner;
import com.foodOrderingApplication.entity.enums.DeliveryAgentStatus;
import com.foodOrderingApplication.service.DeliveryPartnerService;

public class PartnerController {
    private final DeliveryPartnerService partnerService;

    public PartnerController(DeliveryPartnerService partnerService) {
        this.partnerService = partnerService;
    }

    public void updateAvailability(DeliveryPartner partner, DeliveryAgentStatus status) {
        partnerService.updateAvailability(partner, status);
    }
}