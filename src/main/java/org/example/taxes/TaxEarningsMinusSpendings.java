package org.example.taxes;

// УСН доходы минус расходы — налог 15% от разницы доходов и расходов

public class TaxEarningsMinusSpendings extends TaxSystem {

    @Override
    public int calculateTaxFor(int debit, int credit) {
        int base = debit - credit;
        int tax = base * 15 / 100;
        return Math.max(tax, 0);
    }
}