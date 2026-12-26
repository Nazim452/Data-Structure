package PYQ.InfoSys;
// Question 1 — Odometer Rollover
// 1. Understanding the problem from the basics
// Imagine a delivery van whose odometer displays numbers:
// 0, 1, 2, 3, 4, 5, ... , N

// For every displayed number, we calculate the sum of its digits.
// For example:
// 19 → 1 + 9 = 10
// 25 → 2 + 5 = 7
// 108 → 1 + 0 + 8 = 9

// A reading is called lucky if its digit sum is exactly S.
// So if:
// N = 20
// S = 10

// we check:
// 0  → 0
// 1  → 1
// 2  → 2
// ...
// 18 → 9
// 19 → 10  ← lucky
// 20 → 2

// Therefore, only 19 is lucky.
// So:
// Longest lucky streak = 1
// Starting reading = 19

// The problem asks for:
// 1. Length of the longest consecutive sequence of lucky readings
// 2. Starting reading of the earliest longest streak
// If there is no lucky reading, the starting reading should be -1.
// 2. Important observation
// We simply need to scan:
// 0 → N

// For every number:
// digitSum(number) == S ?

// If yes:
// currentStreak++

// Otherwise:
// currentStreak = 0

// Whenever currentStreak becomes greater than our previous maximum, update:
// maxLength
// start

// Example
// Suppose the lucky/non-lucky pattern is:
// Number:       0 1 2 3 4 5 6 7 8 9 10 11 12
// Lucky?:       N N Y Y Y N N Y Y Y  N  N  Y

// The streaks are:
// 2,3,4       → length 3
// 7,8,9       → length 3

// The longest length is 3.
// Since the first such streak starts at 2, answer is:
// 3
// 2

// 3. But there is an important constraint
// The image shows:
// 1 <= N <= 10^9
// 1 <= S <= 81

// Since N can be as large as 1 billion, scanning every number from 0 to N is potentially too slow.
// We therefore need to think about the structure of digit sums.
// For a number up to 10^9, there are only about 10 digits, and the digit sum is at most 81.
// The key property is:
// We need consecutive numbers whose digit sums are exactly S.

// When incrementing a number, the digit sum normally increases by 1, but trailing 9s cause a large decrease.
// For example:
// 18 → digit sum = 9
// 19 → digit sum = 10
// 20 → digit sum = 2

// Therefore, a long consecutive lucky streak is highly constrained.
// However, given the coding-round setting, there is an even simpler observation:
// Consecutive numbers with the same digit sum are rare.
// For two consecutive numbers:
// x
// x + 1

// their digit sums are generally different.
// For example:
// 21 → 3
// 22 → 4
// 23 → 5

// The only way to have the same digit sum for consecutive numbers is impossible, because adding 1 changes the digit sum by an odd/nonzero amount depending on trailing 9s.
// In fact:
// Two consecutive non-negative integers can never have the same digit sum.

// Therefore, a lucky streak can never have length greater than 1.
// So the entire problem simplifies dramatically.
// We only need to find the smallest number from 0 to N whose digit sum is S.
// If it exists:
// answer:
// 1
// number

// Otherwise:
// 0
// -1

// This matches the examples shown in the images.
// 4. How do we find the smallest number?
// We can simply iterate from 0 to N and stop at the first number whose digit sum is S.
// But again, N can be 10^9.
// We can construct the smallest number with digit sum S.
// For example:
// S = 10

// Smallest non-negative number whose digit sum is 10:
// 19

// For:
// S = 5

// smallest number is:
// 5

// For:
// S = 18

// smallest number is:
// 99

// For:
// S = 81

// smallest number is:
// 999999999

// because nine 9s give:
// 9 × 9 = 81

// Then we check whether that number is <= N.
// 5. Constructing the smallest number
// To make a number as small as possible while having digit sum S, we want the fewest digits possible.
// Each digit can contribute at most 9.
// Therefore:
// number of digits = ceil(S / 9)

// Then put the remaining sum into the digits from right to left.
// Example S = 10
// We need two digits because:
// ceil(10 / 9) = 2

// Put 9 in the rightmost position:
// _9

// Remaining sum:
// 10 - 9 = 1

// So:
// 19

// S = 20
// Three digits:
// ceil(20 / 9) = 3

// Construct:
// 299

// because:
// 2 + 9 + 9 = 20
public class Odometer {
    static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    static long smallestNumber(int sum, int n){
        int digits = (int)Math.ceil((double)(sum))/9;
        int[] arr = new int[digits];
        int rem = sum;

        for(int i = arr.length-1; i>=0; i--){
            int value= Math.min(9,rem);
            arr[i] = value;
            rem-=value;


        }
        int ans = 0;
        for (int digit:arr){
            ans+=ans*10+digit;
        }
        return ans;

    }




  
    public static void main(String[] args) {
        int sum = 10;
        int n = 20;
        System.out.println(smallestNumber(sum, n));


        
    }
}
