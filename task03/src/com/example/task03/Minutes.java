package com.example.task03;
/**
public class Minutes implements TimeUnit {

    public Minutes(long amount) {
        // TODO: реализовать
        throw new UnsupportedOperationException();
    }

    @Override
    public long toMillis() {
        // TODO: реализовать
        throw new UnsupportedOperationException();
    }

    @Override
    public long toSeconds() {
        // TODO: реализовать
        throw new UnsupportedOperationException();
    }

    @Override
    public long toMinutes() {
        // TODO: реализовать
        throw new UnsupportedOperationException();
    }

    @Override
    public long toHours(){
        // TODO: реализовать
        throw new UnsupportedOperationException();
    }
}
*/
public class Minutes implements TimeUnit {
    private final long amount;

    public Minutes(long amount) {
        this.amount = amount;
    }

    @Override
    public long toMillis() {
        return amount * 60 * 1000;
    }

    @Override
    public long toSeconds() {
        return amount * 60;
    }

    @Override
    public long toMinutes() {
        return amount;
    }

    @Override
    public long toHours() {
        return Math.round(amount / 60.0);
    }
}
