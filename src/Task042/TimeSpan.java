package Task042;

public class TimeSpan {
    private int hours;
    private  int minutes;
    private int seconds;

    public TimeSpan(int hours, int minutes, int seconds){
        this.hours = hours;
        this.minutes = minutes;
        this.seconds = seconds;
        fixTime();
    }
    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    // Методы для минут
    public int getMinutes() {
        return minutes;
    }

    public void setMinutes(int minutes) {
        this.minutes = minutes;
        fixTime();
    }

    // Методы для секунд
    public int getSeconds() {
        return seconds;
    }

    public void setSeconds(int seconds) {
        this.seconds = seconds;
        fixTime();
    }

    // Метод который исправляет время (100 минут в 1 час 40 минут)
    private void fixTime() {
        // Исправляем секунды
        if (seconds >= 60) {
            minutes = minutes + seconds / 60;
            seconds = seconds % 60;
        }

        // Исправляем минуты
        if (minutes >= 60) {
            hours = hours + minutes / 60;
            minutes = minutes % 60;
        }
    }

    // Метод для сложения времени
    public void add(TimeSpan time) {
        this.hours = this.hours + time.hours;
        this.minutes = this.minutes + time.minutes;
        this.seconds = this.seconds + time.seconds;
        fixTime();
    }

    // Метод для вычитания времени
    public void subtract(TimeSpan time) {
        // Переводим всё в секунды чтобы было проще считать
        int totalSeconds1 = this.hours * 3600 + this.minutes * 60 + this.seconds;
        int totalSeconds2 = time.hours * 3600 + time.minutes * 60 + time.seconds;

        int resultSeconds = totalSeconds1 - totalSeconds2;

        if (resultSeconds < 0) {
            resultSeconds = 0; // Если получилось отрицательное время, ставим 0
        }

        // Переводим обратно в часы, минуты, секунды
        this.hours = resultSeconds / 3600;
        resultSeconds = resultSeconds % 3600;
        this.minutes = resultSeconds / 60;
        this.seconds = resultSeconds % 60;
    }

    // Метод для вывода времени
    public String toString() {
        return hours + "h " + minutes + "m " + seconds + "s";
    }
}
