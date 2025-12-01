package org.example.taxes;

// УСН доходы — налог 6% от доходов
public class TaxEarnings extends TaxSystem {

    @Override
    public int calculateTaxFor(int debit, int credit) {
        int tax = debit * 6 / 100;
        return Math.max(tax, 0);
    }
}
