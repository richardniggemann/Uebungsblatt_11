package h2;

public class H2_main {

    public static final int F_DEFAULT = 1;

    public static final int[] fibonacciCache = new int[1001];

    public static void main(String[] args) {
        benchmark(10);
    }

    public static void benchmark(int n) {
        long currentTime = System.nanoTime();
        int result = fibonacci(n);
        long timeElapsed = (System.nanoTime() - currentTime);
        System.out.println(result);
        System.out.println("Elapsed nanoseconds (fibonacci): " + timeElapsed);

        java.util.Arrays.fill(fibonacciCache, 0);
        currentTime = System.nanoTime();
        result = fibonacciCached(n);
        timeElapsed = (System.nanoTime() - currentTime);
        System.out.println(result);
        System.out.println("Elapsed nanoseconds (fibonacciCached): " + timeElapsed);

        currentTime = System.nanoTime();
        result = fibonacciIterative(n);
        timeElapsed = (System.nanoTime() - currentTime);
        System.out.println(result);
        System.out.println("Elapsed nanoseconds (fibonacciIterative): " + timeElapsed);
    }

    public static int fibonacci(int n) {
        if (n == 1 || n == 2) return F_DEFAULT;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static int fibonacciCached(int n) {
        if (n == 1 || n == 2) return F_DEFAULT;
        if (n < fibonacciCache.length) {
            int cachedValue = fibonacciCache[n];
            if (cachedValue != 0) {
                return cachedValue;
            }
        }
        int first = fibonacciCached(n - 1);
        int second = fibonacciCached(n - 2);
        int current = first + second;

        if (n < fibonacciCache.length) {
            fibonacciCache[n] = current;
        }
        return current;
    }

    public static int fibonacciIterative(int n) {
        if (n == 1 || n == 2) return F_DEFAULT;
        int value = 0;
        int previous1 = F_DEFAULT;
        int previous2 = F_DEFAULT;

        for (int i = 3; i <= n; i++) {
            value = previous1 + previous2;
            previous1 = previous2;
            previous2 = value;
        }
        return value;
    }
}
