package com.dimanolog.math.reverseinteger;

public class Solution {
    public int reverse(int x) {
        int reversedNum = 0;

        while (x != 0) {
            int pop = x % 10; // Берем последнюю цифру
            x /= 10;

            // ПРОВЕРКА НА ПЕРЕПОЛНЕНИЕ ВВЕРХ
            // Если reversedNum уже больше чем MAX/10, то при умножении на 10 будет переполнение.
            // Если он равен MAX/10, то переполнение будет, только если новая цифра (pop) больше 7.
            if (reversedNum > Integer.MAX_VALUE / 10 || (reversedNum == Integer.MAX_VALUE / 10 && pop > 7)) {
                return 0;
            }

            // ПРОВЕРКА НА ПЕРЕПОЛНЕНИЕ ВНИЗ
            // Аналогично для отрицательных чисел (лимит заканчивается на -8)
            if (reversedNum < Integer.MIN_VALUE / 10 || (reversedNum == Integer.MIN_VALUE / 10 && pop < -8)) {
                return 0;
            }

            reversedNum = reversedNum * 10 + pop;
        }

        return reversedNum;
    }
}
