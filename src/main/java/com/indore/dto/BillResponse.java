package com.indore.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BillResponse {

    private double subTotal;//original
    private double tax;//GST
    private double discount;//Discount
    private double grandTotal;//final


}
