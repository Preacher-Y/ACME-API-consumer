package com.acme.service;

import com.acme.dto.ParcelShopsResponse;
import com.acme.model.ParcelShop;
import com.acme.repository.ParcelShopRepository;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ParcelShopService {
    private final ParcelShopRepository repo;
    private final RestClient restClient;

    public ParcelShopsResponse getAllParcelShops(HttpServletRequest req, String carrier, String country, Integer limit){
        var url = "parcel-shops/parcel-shops?carrier="+carrier.toUpperCase()+
                "&country="+country+
                "limit="+limit;
        var parcelShops = restClient.get()
                .uri(url)
                .header("Authorization", req.getHeader("Authorization"))
                .retrieve()
                .body(new ParameterizedTypeReference<List<ParcelShop>>() {});

        assert parcelShops != null;

        var res = repo.saveAll(parcelShops);

        return ParcelShopsResponse.builder()
                .parcelShops(res).build();

    }
}
