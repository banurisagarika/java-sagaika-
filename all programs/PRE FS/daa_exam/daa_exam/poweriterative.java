class poweriterative {
    // Naive iterative solution to calculate `pow(x, n)`
    public static long power(int x, int n) {
        // initialize result by 1
        long pow = 1L;
        // multiply `x` exactly `n` times
        for (int i = 0; i < n; i++) {
            pow = pow * x;
        }
        return pow;
    }

    public static void main(String[] args) {
        int x = 5;
        int n = 2;
        System.out.println("pow(" + x + ", " + n + ") = " + power(x, n));
    }
}
