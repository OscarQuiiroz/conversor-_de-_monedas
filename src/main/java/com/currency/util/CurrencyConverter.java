
package com.currency.util;

import com.currency.model.ExchangeResponse;

public class CurrencyConverter {

    public static double convert(ExchangeResponse response, String target, double amount) {

        Double rate = response.getConversion_rates().get(target);

        if (rate == null) {
            throw new RuntimeException("Moneda no encontrada");
        }

        return amount * rate;
    }

}
