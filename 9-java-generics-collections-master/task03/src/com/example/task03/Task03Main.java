package com.example.task03;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.*;
import java.io.InputStreamReader;
import  java.io.BufferedReader;
import java.io.IOException;
import java.util.*;

public class Task03Main {

    public static void main(String[] args) throws IOException {

        List<Set<String>> anagrams = findAnagrams(new FileInputStream("task03/resources/singular.txt"), Charset.forName("windows-1251"));
        for (Set<String> anagram : anagrams) {
            System.out.println(anagram);
        }

    }

    public static List<Set<String>> findAnagrams(InputStream inputStream, Charset charset) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream, charset));
        String line;
        Set<String> uniqueWords = new HashSet<>();
        while ((line = reader.readLine()) != null) {
            if (line.length() >= 3 && line.matches("[а-яё]+")){
                uniqueWords.add(line);
            }

        }
        Map<String, Set<String>> anagramMap = new TreeMap<>();
        for (String word : uniqueWords) {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            anagramMap.computeIfAbsent(key, k -> new TreeSet<>()).add(word);
        }

        // Дальше нужно отфильтровать и отсортировать результат
        List<Set<String>> result = new ArrayList<>();
        for (Set<String> group : anagramMap.values()) {
            if (group.size() >= 2) {
                result.add(group);
            }
        }

        return result;
    }
}
