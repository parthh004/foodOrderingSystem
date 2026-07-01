package com.foodOrderingApplication.service;

import com.foodOrderingApplication.entity.DeliveryPartner;
import com.foodOrderingApplication.entity.enums.AgentRegistrationStatus;
import com.foodOrderingApplication.entity.enums.DeliveryAgentStatus;
import com.foodOrderingApplication.exception.userException.EmailAlreadyExistsException;
import com.foodOrderingApplication.exception.validationException.InvalidInputException;
import com.foodOrderingApplication.repository.DeliveryPartnerRepository;

import java.util.List;
import java.util.Optional;

public class DeliveryPartnerService {
    private final DeliveryPartnerRepository deliveryPartnerRepository;

    public DeliveryPartnerService(DeliveryPartnerRepository deliveryPartnerRepository) {
        this.deliveryPartnerRepository = deliveryPartnerRepository;
    }

    public DeliveryPartner registerPartner(String name, String email, String password, String phone) {
        if (deliveryPartnerRepository.findByEmail(email).isPresent()) {
            throw new EmailAlreadyExistsException("Email already registered.");
        }
        DeliveryPartner partner = new DeliveryPartner.Builder()
                .setName(name)
                .setEmail(email)
                .setPassword(password)
                .setPhoneNumber(phone)
                .setDeliveryHistory()
                .setAgentRegistrationStatus()
                .setDeliveryAgentStatus()
                .build();
        deliveryPartnerRepository.add(partner);
        return partner;
    }

//    public void approvePartner(long partnerId) {
//        Optional<DeliveryPartner> partner = deliveryPartnerRepository.findById(partnerId);
//        if (partner.isEmpty()) {
//            System.out.println("Partner not found.");
//            return;
//        }
//        partner.get().setAgentRegistrationStatus(AgentRegistrationStatus.APPROVED);
//        partner.get().setDeliveryAgentStatus(DeliveryAgentStatus.AVAILABLE);
//        deliveryPartnerRepository.update();
//        System.out.println("Partner approved: " + partner.get().getName());
//    }
//
//    public void rejectPartner(long partnerId) {
//        Optional<DeliveryPartner> partner = deliveryPartnerRepository.findById(partnerId);
//        if (partner.isEmpty()) {
//            System.out.println("Partner not found.");
//            return;
//        }
//        partner.get().setAgentRegistrationStatus(AgentRegistrationStatus.REJECTED);
//        deliveryPartnerRepository.update();
//        System.out.println("Partner rejected: " + partner.get().getName());
//    }

    public void updateAvailability(DeliveryPartner partner, DeliveryAgentStatus status) {
        if (partner.getDeliveryAgentStatus() == DeliveryAgentStatus.BUSY)
            throw new InvalidInputException("Cannot change availability while on a delivery.");
        partner.setDeliveryAgentStatus(status);
        deliveryPartnerRepository.update();
    }

    public List<DeliveryPartner> getPendingPartners() {
        return deliveryPartnerRepository.findPending();
    }

    public List<DeliveryPartner> getApprovedPartners() {
        return deliveryPartnerRepository.findApproved();
    }

    public List<DeliveryPartner> getAvailablePartners() {
        return deliveryPartnerRepository.findAvailable();
    }

    public DeliveryPartner findByEmail(String email) {

        return deliveryPartnerRepository.findByEmail(email).orElse(null);
    }
}