package com.acme.model;

import com.acme.dto.OpeningTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "parcelShops")
public class ParcelShop {
    @Id
    private String id;
    private String name;
    private String type;
    private Double latitude;
    private Double longitude;
    private String carrier;
    private String addressLine1;
    private String postCode;
    private String city;
    private String country;
    private List<OpeningTime> openingTimes = new ArrayList<>();
    private String carrierData;
}
