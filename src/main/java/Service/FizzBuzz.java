package service;

public final class FizzBuzz {
    private FizzBuzz() {}

    public static String of(int n) {
        boolean f3 = n % 3 == 0;
        boolean f5 = n % 5 == 0;
        if (f3 && f5) return "FizzBuzz";
        if (f3) return "Fizz";
        if (f5) return "Buzz";
        return String.valueOf(n);
    }
}