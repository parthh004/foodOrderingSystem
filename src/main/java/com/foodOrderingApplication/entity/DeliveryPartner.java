package com.foodOrderingApplication.entity;

import com.foodOrderingApplication.entity.enums.AgentRegistrationStatus;
import com.foodOrderingApplication.entity.enums.DeliveryAgentStatus;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DeliveryPartner extends User{
    private AgentRegistrationStatus agentRegistrationStatus;
    private DeliveryAgentStatus deliveryAgentStatus;
    private final List<Long> deliveryIds;

    public DeliveryPartner(Builder builder) {
        super(builder);
        this.agentRegistrationStatus = builder.getAgentRegistrationStatus();
        this.deliveryAgentStatus = builder.getDeliveryAgentStatus();
        this.deliveryIds = builder.getDeliveryHistory();
    }

    public AgentRegistrationStatus getRegistrationStatus() {
        return agentRegistrationStatus;
    }

    public static class Builder extends User.Builder<DeliveryPartner, DeliveryPartner.Builder> {
        private AgentRegistrationStatus agentRegistrationStatus;
        private DeliveryAgentStatus deliveryAgentStatus;
        private List<Long> deliveryHistory;

        public Builder setAgentRegistrationStatus() {
            this.agentRegistrationStatus = AgentRegistrationStatus.PENDING;
            return this;
        }

        public Builder setDeliveryAgentStatus() {
            this.deliveryAgentStatus = DeliveryAgentStatus.OFFLINE;
            return this;
        }

        public Builder setDeliveryHistory() {
            this.deliveryHistory = new ArrayList<>();
            return this;
        }


        public AgentRegistrationStatus getAgentRegistrationStatus() {
            return agentRegistrationStatus;
        }

        public DeliveryAgentStatus getDeliveryAgentStatus() {
            return deliveryAgentStatus;
        }

        public List<Long> getDeliveryHistory() {
            return deliveryHistory;
        }

        @Override
        protected DeliveryPartner.Builder self() {
            return this;
        }

        @Override
        public DeliveryPartner build() {
            return new DeliveryPartner(this);
        }
    }

    public AgentRegistrationStatus getAgentRegistrationStatus() {
        return agentRegistrationStatus;
    }

    public DeliveryAgentStatus getDeliveryAgentStatus() {
        return deliveryAgentStatus;
    }

    public List<Long> getDeliveryIds() {
        return deliveryIds;
    }

    public void setDeliveryAgentStatus(DeliveryAgentStatus deliveryAgentStatus) {
        this.deliveryAgentStatus = deliveryAgentStatus;
    }

    public void setAgentRegistrationStatus(AgentRegistrationStatus agentRegistrationStatus) {
        this.agentRegistrationStatus = agentRegistrationStatus;
    }
}
