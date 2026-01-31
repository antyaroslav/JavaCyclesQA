
package ru.netology.services;

public class VacationCalculator {
    public int calculate(int income, int expenses, int threshold) {
        int money = 0;
        int vacationMonths = 0;

        for (int month = 0; month < 12; month++) {
            if (money >= threshold) {
                vacationMonths++;
                money -= expenses;
                money /= 3;
            } else {
                money += income - expenses;
            }
        }

        return vacationMonths;
    }
}