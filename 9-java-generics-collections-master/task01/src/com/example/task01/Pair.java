package com.example.task01;
import java.util.Objects;
import  java.util.function.BiConsumer;


public class Pair <T, U>{
    final private T first;
    final  private U second;

   private Pair(T first, U second){
       this.first = first;
       this.second = second;
   }
    public T getFirst() {
        return first;
    }

    public U getSecond(){
       return second;
    }

    public static <T, U> Pair<T, U> of(T first, U second){
        return  new Pair(first, second);
    }

    public void ifPresent(BiConsumer<? super T, ? super U> consumer){
        if (first != null && second != null){
            consumer.accept(first, second);
        }
    }

    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if (obj == null) return false;
        Pair<?, ?> other = (Pair<?, ?>) obj;
        return  Objects.equals(first, other.first) && Objects.equals(second, other.second);
    }

    @Override
    public int hashCode(){
       return Objects.hash(first, second);
    }

}
