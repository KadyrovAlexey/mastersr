package com.example.task02;

import java.util.stream.IntStream;

public class Task02Main {

    public static void main(String[] args) {


        cycleGrayCode(2)
                .limit(10)
                .forEach(System.out::println);


    }

    public static IntStream cycleGrayCode(int n) {
        // для провреки условия
        if (n < 1 || n> 16){
            throw new IllegalArgumentException("n должен быть в пределе [1 ; 16]");

        }

        int toCodes = 1 << n; // побитовый сдвиг в лево
        return IntStream.iterate(0, i -> (i+1) % toCodes) // для бесконечного цикла
                .map( i -> i ^(i >> 1));
    }

}
