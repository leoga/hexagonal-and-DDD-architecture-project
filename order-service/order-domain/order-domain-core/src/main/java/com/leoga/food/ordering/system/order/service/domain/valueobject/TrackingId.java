package com.leoga.food.ordering.system.order.service.domain.valueobject;

import com.leoga.food.ordering.system.domain.valueobject.BaseId;

import java.util.UUID;

public class TrackingId extends BaseId<UUID> {
    public TrackingId(UUID value) {
        super(value);
    }
}
