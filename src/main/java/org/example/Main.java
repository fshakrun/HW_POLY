package org.example;

import org.example.taxes.*;

public class Main {
    public static void main(String[] args) {

        Company noTitleCompany = new Company("No Title", new TaxEarnings());

        // Пример рассчета налогов по УСН доходы — налог 6% от доходов

        // Доход
        noTitleCompany.shiftMoney(50000);
        // Расход
        noTitleCompany.shiftMoney(-25000);
        noTitleCompany.payTaxes();

    }
}
