package com.dimanolog.arrayandstring.insertdelgetrand;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class RandomizedSet {
    private List<Integer> elementList;
    private Map<Integer, Integer> elementToIndexMap;

    public RandomizedSet() {
        this.elementList = new ArrayList<>();
        this.elementToIndexMap = new HashMap<>();
    }

    public boolean insert(int val) {
        if (elementToIndexMap.containsKey(val)) {
            return false;
        }

        elementToIndexMap.put(val, elementList.size());
        elementList.add(val);

        return true;
    }

    public boolean remove(int val) {
        Integer index = elementToIndexMap.get(val);
        if (index == null) {
            return false;
        }

        int lastElementIndex = elementList.size() - 1;
        Integer lastVal = elementList.get(lastElementIndex);

        if (index != lastElementIndex) {
            elementToIndexMap.put(lastVal, index);
            elementList.set(index, lastVal);
        }
        elementToIndexMap.remove(val);
        elementList.remove(lastElementIndex);

        return true;
    }

    public int getRandom() {
        return elementList.get(ThreadLocalRandom.current().nextInt(elementList.size()));
    }
}