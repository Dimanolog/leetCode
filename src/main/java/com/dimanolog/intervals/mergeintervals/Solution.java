package com.dimanolog.intervals.mergeintervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Solution {


    public int[][] merge(int[][] intervals) {
        // Если интервалов нет или всего один, объединять нечего
        if (intervals.length <= 1) {
            return intervals;
        }

        // 1. Сортируем интервалы по их началу (индекс 0)
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        List<int[]> merged = new ArrayList<>();

        // Берем самый первый интервал за основу
        int[] currentInterval = intervals[0];
        merged.add(currentInterval);

        // 2. Идем по всем остальным интервалам
        for (int[] interval : intervals) {
            int currentEnd = currentInterval[1];
            int nextStart = interval[0];
            int nextEnd = interval[1];

            // Если следующий интервал начинается до того, как закончился текущий -> пересечение!
            if (nextStart <= currentEnd) {
                // Расширяем конец текущего интервала, если следующий заканчивается позже
                currentInterval[1] = Math.max(currentEnd, nextEnd);
            } else {
                // Пересечения нет, переключаемся на новый интервал и добавляем его в список
                currentInterval = interval;
                merged.add(currentInterval);
            }
        }

        // Преобразуем список обратно в двумерный массив
        return merged.toArray(new int[merged.size()][]);
    }

}


