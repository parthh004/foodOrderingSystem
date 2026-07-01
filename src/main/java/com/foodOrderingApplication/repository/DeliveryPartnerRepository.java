package com.foodOrderingApplication.repository;

import com.foodOrderingApplication.entity.DeliveryPartner;
import com.foodOrderingApplication.entity.enums.AgentRegistrationStatus;
import com.foodOrderingApplication.entity.enums.DeliveryAgentStatus;

import java.util.List;
import java.util.Optional;

public class DeliveryPartnerRepository extends BaseRepository<DeliveryPartner> {
    private static final String FILE_PATH = "data/deliveryPartner.dat";

    public DeliveryPartnerRepository() {
        super(FILE_PATH);
    }

    public Optional<DeliveryPartner> findByEmail(String email) {
        return data.stream().filter(a -> a.getEmail().equals(email)).findFirst();
    }

    @Override
    public Optional<DeliveryPartner> findById(Long id) {
        return data.stream().filter(a -> a.getId() == id).findFirst();
    }

    public List<DeliveryPartner> findPending() {
        return data.stream().filter(deliveryPartner ->
                        deliveryPartner.getAgentRegistrationStatus() == AgentRegistrationStatus.PENDING)
                .toList();
    }

    public List<DeliveryPartner> findApproved() {
        return data.stream().filter(deliveryPartner ->
                        deliveryPartner.getAgentRegistrationStatus() == AgentRegistrationStatus.APPROVED)
                .toList();
    }

    public List<DeliveryPartner> findAvailable() {
        return data.stream().filter(deliveryPartner ->
                        deliveryPartner.getAgentRegistrationStatus() == AgentRegistrationStatus.APPROVED
                            && deliveryPartner.getDeliveryAgentStatus() == DeliveryAgentStatus.AVAILABLE)
                .toList();
    }
}
