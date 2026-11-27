package com.dimanolog.sort.mergesort;

public class Solution {

    public static void mergeSort(int[] arr) {
        // Базовый случай: если массив пуст или содержит 1 элемент, он уже отсортирован
        if (arr == null || arr.length <= 1) {
            return;
        }

        // Запускаем рекурсивную сортировку для всего массива
        sort(arr, 0, arr.length - 1);
    }

    private static void sort(int[] arr, int left, int right) {
        // Если левый индекс меньше правого, значит, в подмассиве есть как минимум 2 элемента
        if (left < right) {
            // Находим середину, избегая переполнения целых чисел
            int mid = left + (right - left) / 2;

            // Рекурсивно делим и сортируем левую половину
            sort(arr, left, mid);
            // Рекурсивно делим и сортируем правую половину
            sort(arr, mid + 1, right);

            // Сливаем две отсортированные половины вместе
            merge(arr, left, mid, right);
        }

    }

    private static void merge(int[] arr, int left, int mid, int right) {
        // Вычисляем размеры двух подмассивов для слияния
        int lengthLeft = mid - left + 1;
        int lengthRight = right - mid;

        // Создаем временные массивы (буферы)
        int[] leftArray = new int[lengthLeft];
        int[] rightArray = new int[lengthRight];

        // Копируем данные во временные массивы
        System.arraycopy(arr, left, leftArray, 0, lengthLeft);
        System.arraycopy(arr, mid + 1, rightArray, 0, lengthRight);

        // Начальные индексы для обхода временных массивов и исходного массива
        int i = 0, j = 0;
        int k = left;

        // Сравниваем элементы и переносим меньший обратно в исходный массив
        while (i < lengthLeft && j < lengthRight) {
            // Используем '<=', чтобы алгоритм оставался устойчивым (stable)
            if (leftArray[i] <= rightArray[j]) {
                arr[k] = leftArray[i];
                i++;
            } else {
                arr[k] = rightArray[j];
                j++;
            }
            k++;
        }

        // Если в левом массиве остались элементы, копируем их
        while (i < lengthLeft) {
            arr[k] = leftArray[i];
            i++;
            k++;
        }

        // Если в правом массиве остались элементы, копируем их
        while (j < lengthRight) {
            arr[k] = rightArray[j];
            j++;
            k++;
        }
    }
}
