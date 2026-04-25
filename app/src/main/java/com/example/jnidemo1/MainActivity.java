package com.example.jnidemo1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    // Declare native methods
    public native String helloFromJNI();
    public native int factorial(int n);
    public native String reverseString(String s);
    public native int sumArray(int[] values);
    public native int fibonacciNative(int n);

    // Load the native library
    static {
        System.loadLibrary("jnidemo1");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvHello = findViewById(R.id.tvHello);
        TextView tvFact = findViewById(R.id.tvFact);
        TextView tvReverse = findViewById(R.id.tvReverse);
        TextView tvArray = findViewById(R.id.tvArray);
        TextView tvBenchmark = findViewById(R.id.tvBenchmark);

        // ========== Demo 1: Hello JNI ==========
        tvHello.setText(helloFromJNI());

        // ========== Demo 2: Factorial ==========
        int fact10 = factorial(10);
        if (fact10 >= 0) {
            tvFact.setText("Factoriel de 10 = " + fact10);
        } else {
            tvFact.setText("Erreur factoriel, code = " + fact10);
        }

        // ========== Demo 3: Reverse String ==========
        String reversed = reverseString("JNI is powerful!");
        tvReverse.setText("Texte inverse : " + reversed);

        // ========== Demo 4: Array Sum ==========
        int[] numbers = {10, 20, 30, 40, 50};
        int sum = sumArray(numbers);
        tvArray.setText("Somme du tableau = " + sum);

        // ========== Extension C: Benchmark Java vs C++ ==========
        int fibNumber = 30;  // Calculate Fibonacci(30)

        // Benchmark Java implementation
        long startJava = System.nanoTime();
        int fibJava = fibonacciJava(fibNumber);
        long endJava = System.nanoTime();
        long durationJava = (endJava - startJava) / 1_000_000;  // Convert to ms

        // Benchmark C++ implementation
        long startNative = System.nanoTime();
        int fibNative = fibonacciNative(fibNumber);
        long endNative = System.nanoTime();
        long durationNative = (endNative - startNative) / 1_000_000;  // Convert to ms

        // Calculate speedup
        double speedup = (double) durationJava / durationNative;

        // Display results
        String benchmarkResult = "Java vs C++ Benchmark\n" +
                "Fibonacci(" + fibNumber + ")\n\n" +
                "Java Result: " + fibJava + "\n" +
                "Java Time: " + durationJava + " ms\n\n" +
                "C++ Result: " + fibNative + "\n" +
                "C++ Time: " + durationNative + " ms\n\n" +
                "Speedup: " + String.format("%.1f", speedup) + "x faster!";

        tvBenchmark.setText(benchmarkResult);
    }

    // Java implementation of Fibonacci (for comparison)
    private int fibonacciJava(int n) {
        if (n <= 1) return n;
        long a = 0, b = 1;
        for (int i = 2; i <= n; i++) {
            long temp = a + b;
            a = b;
            b = temp;
        }
        return (int) b;
    }
}