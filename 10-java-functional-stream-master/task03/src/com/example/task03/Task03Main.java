package com.example.task03;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Task03Main {

    public static void main(String[] args) {

        findMinMax(
                Stream.of(2, 9, 5, 4, 8, 1, 3),
                Integer::compareTo, //берём прям по чоредеи как писали
                (min, max) ->
                        System.out.println("min: " + min + " / max: " + max)
        );

    }

    public static <T> void findMinMax(
            Stream<? extends T> stream,
            Comparator<? super T> order,
            BiConsumer<? super T, ? super T> minMaxConsumer) {

        List<T> list = stream.collect(Collectors.toList());// превращаем стрим в список для работы

        Optional<T> OptMin = list.stream().min(order); //нахождение минимального, min относится к Optional
        Optional<T> OptMax = list.stream().max(order);//нахождение ммаксимального, max относится к Optional

        if(OptMin.isPresent() && OptMin.isPresent()){ // елси есть и мин и макс
            minMaxConsumer.accept(OptMin.get(), OptMax.get());// возрощаем их
        } else {
            minMaxConsumer.accept(null,null);// иначе возразаем нул
        }
    }
}
