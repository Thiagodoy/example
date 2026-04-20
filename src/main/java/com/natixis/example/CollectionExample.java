package com.natixis.example;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.IntStream;

public class CollectionExample {
    public static void main(String[] args) {

        List<Long> arrayList = new ArrayList<>(50_000_000);
        List<Long> linkedList = new LinkedList<>();

        IntStream.iterate(1, i -> i + 1)
                .limit(50_000_000)
                .forEach((i) -> {
                    arrayList.add((long) i);
                    linkedList.add((long) i);
                });

        Instant start = Instant.now();
        
        arrayList.get(arrayList.size() - 1);// Which Big O notation is represented here?
        Instant end = Instant.now();
        Duration between = Duration.between(start, end);

        Instant start1 = Instant.now();
        linkedList.get(linkedList.size() - 1); // Which Big O notation is represented here?
        Instant end1 = Instant.now();
        Duration between1 = Duration.between(start1, end1);

        System.out.println(" ArrayList Milesecond: " + between.toMillis());
        System.out.println(" LinkedList Milesecond: " + between1.toMillis());

    }
}
