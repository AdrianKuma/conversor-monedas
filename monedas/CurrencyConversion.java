package com.conversion.monedas;

import com.google.gson.annotations.SerializedName;

public class CurrencyConversion {
    @SerializedName("conversion_result")
    private double conversionResult;

    public double getConversionResult() {
        return conversionResult;
    }

    @Override
    public String toString() {
        return "CurrencyConversion{" +
                "conversionResult=" + conversionResult +
                '}';
    }
}
