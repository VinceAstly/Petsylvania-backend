package com.appdevg5.petel.petsylvania.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PriceSummary {
    private float roomPrice;
    private float servicesPrice;
    private int days;
    private float totalPrice;
}