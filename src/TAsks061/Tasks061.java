package TAsks061;

public class Tasks061 {
    public static void main(String[] args) {
        //здесь вы можете вручную протестировать ваше решение, вызывая реализуемый метод и смотря результат
        // например вот так:

        codeWithNPE();

    }

    static void codeWithNPE() {
        String str = null;
        str.length();
    }
}
