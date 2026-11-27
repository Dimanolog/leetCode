package com.dimanolog.intervals.mergeintervals;

import java.util.Arrays;

public class SolutionV2 {
    public int[][] merge(int[][] intervals) {
        if (intervals.length <= 1) {
            return intervals;
        }

        // Без сортировки задача на массивах не решится корректно
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // Указатель на позицию, куда мы записываем объединенные интервалы
        int writeIndex = 0;

        for (int i = 1; i < intervals.length; i++) {
            // Сравниваем интервал на позиции writeIndex с текущим i-м интервалом
            if (intervals[writeIndex][1] >= intervals[i][0]) {
                // Если пересекаются, расширяем правое поле интервала writeIndex
                intervals[writeIndex][1] = Math.max(intervals[writeIndex][1], intervals[i][1]);
            } else {
                // Если не пересекаются, сдвигаем указатель записи вперед
                // и копируем туда текущий интервал
                writeIndex++;
                intervals[writeIndex] = intervals[i];
            }
        }

        // Теперь в исходном массиве от индекса 0 до writeIndex лежат правильные ответы.
        // Обрезаем массив до нужной длины (writeIndex + 1 элементов)
        return Arrays.copyOfRange(intervals, 0, writeIndex + 1);
    }
}
