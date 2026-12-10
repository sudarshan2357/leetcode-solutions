class Solution {
    private int gcd(int x, int y){
        return y == 0 ? x : gcd(y, x % y); 
    }
    public int gcdOfOddEvenSums(int n) {
        return gcd(n * n, n * (n + 1));
    }
}


// Approach
// 1. Calculate the sum of the first n odd numbers: \(n^2\).
// 2. Calculate the sum of the first n even numbers: \(n(n+1)\).
// 3. Find the GCD of both sums using Euclidean Algorithm:
//    - If y == 0, return x.
//    - Otherwise, recursively call gcd(y, x % y).
// Complexity Analysis
// - Time Complexity: \(O(\log n)\) — Euclidean algorithm.
// - Space Complexity: \(O(\log n)\) — recursion stack.
// Key concept: Mathematical formula + Euclidean Algorithm.