package com.acme.dto;

import com.acme.model.ParcelShop;
import lombok.Builder;

import java.util.List;

@Builder
public record ParcelShopsResponse(List<ParcelShop> parcelShops) {
}
