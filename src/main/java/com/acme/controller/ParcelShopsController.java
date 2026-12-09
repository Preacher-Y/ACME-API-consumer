package com.acme.controller;

import com.acme.dto.ParcelShopsResponse;
import com.acme.service.ParcelShopService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("parcel-shops")
public class ParcelShopsController {
    private final ParcelShopService parcelShopService;

    @GetMapping("get-all")
    public ResponseEntity<ParcelShopsResponse> getAndSaveAllParcelShops(
            HttpServletRequest req,
            @RequestParam String carrier,
            @RequestParam String country,
            @RequestParam(required = false) Integer limit){
        return ResponseEntity.ok(parcelShopService.getAllParcelShops(req, carrier, country, limit));
    }

}
