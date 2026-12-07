class Solution {
  public boolean reorderedPowerOf2(int n) {
    char[] number = sortedDigits(n);

    // Check all powers of two up to 2^30, which is the largest power of 2 
    // that fits in a 32-bit signed integer with 10 digits.
    for (int i = 0; i < 30; ++i) {
        char[] powerOfTwo = sortedDigits(1 << i);
        if (Arrays.equals(number, powerOfTwo))
            return true;
    }
    return false;
}

private char[] sortedDigits(int n) {
    char[] digits = String.valueOf(n).toCharArray();
    Arrays.sort(digits);
    return digits;
}
}