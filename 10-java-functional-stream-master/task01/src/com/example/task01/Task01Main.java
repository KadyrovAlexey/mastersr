package com.example.task01;

import java.io.IOException;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;

public class Task01Main {
    public static void main(String[] args) throws IOException {

        // TODO С корректно реализованным методом ternaryOperator должен компилироваться и успешно работать следующий код:


        Predicate<Object> condition = Objects::isNull; //condition пустой
        Function<Object, Integer> ifTrue = obj -> 0; //Если правдо то заменяем на 0
        Function<CharSequence, Integer> ifFalse = CharSequence::length; // если нет то считаем количество елементов
        Function<String, Integer> safeStringLength = ternaryOperator(condition, ifTrue, ifFalse);


    }

    public static <T, U> Function<T, U> ternaryOperator(
            Predicate<? super T> condition,
            Function<? super T, ? extends U> ifTrue,
            Function<? super T, ? extends U> ifFalse) {

        return x -> {
            if(condition.test(x)){ //если у нас condition пустой
                return ifTrue.apply(x); // возращаме тру то есть 0
            } else {
                return ifFalse.apply(x); // иначе будем счиать количество строк
            }
        };

    }
}
