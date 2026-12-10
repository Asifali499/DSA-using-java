public class BitwiseOperations {

    public static void main(String[] args) {

        int a = 12; // Binary: 1100
        int b = 10; // Binary: 1010

        // Basic Bitwise Operators
        bitwiseAND(a, b);
        bitwiseOR(a, b);
        bitwiseXOR(a, b);
        bitwiseNOT(a);

        // Shift Operators
        leftShift(a);
        rightShift(a);
        unsignedRightShift();

        // Assignment Operators
        assignmentOperators();

        // Important DSA Applications
        checkEvenOdd(7);
        checkBit(10, 1);
        setBit(10, 2);
        clearBit(10, 1);
        toggleBit(10, 1);
    }

    // ==================================================
    // 1. BITWISE AND (&)
    // ==================================================

    static void bitwiseAND(int a, int b) {

        // AND returns 1 only when BOTH bits are 1.
        //
        // a = 12 -> 1100
        // b = 10 -> 1010
        //           ----
        // a & b  -> 1000 = 8
        //
        // Rules:
        // 0 & 0 = 0
        // 0 & 1 = 0
        // 1 & 0 = 0
        // 1 & 1 = 1

        System.out.println("AND: " + (a & b));

        // Output: 8
    }

    // ==================================================
    // 2. BITWISE OR (|)
    // ==================================================

    static void bitwiseOR(int a, int b) {

        // OR returns 1 when AT LEAST ONE bit is 1.
        //
        // a = 12 -> 1100
        // b = 10 -> 1010
        //           ----
        // a | b  -> 1110 = 14
        //
        // Rules:
        // 0 | 0 = 0
        // 0 | 1 = 1
        // 1 | 0 = 1
        // 1 | 1 = 1

        System.out.println("OR: " + (a | b));

        // Output: 14
    }

    // ==================================================
    // 3. BITWISE XOR (^)
    // ==================================================

    static void bitwiseXOR(int a, int b) {

        // XOR returns 1 when two bits are DIFFERENT.
        //
        // a = 12 -> 1100
        // b = 10 -> 1010
        //           ----
        // a ^ b  -> 0110 = 6
        //
        // Rules:
        // 0 ^ 0 = 0
        // 0 ^ 1 = 1
        // 1 ^ 0 = 1
        // 1 ^ 1 = 0
        //
        // Important DSA Properties:
        // x ^ x = 0
        // x ^ 0 = x

        System.out.println("XOR: " + (a ^ b));

        // Output: 6
    }

    // ==================================================
    // 4. BITWISE NOT (~)
    // ==================================================

    static void bitwiseNOT(int a) {

        // NOT reverses every bit.
        //
        // 0 becomes 1
        // 1 becomes 0
        //
        // Java int uses 32 bits.
        //
        // Example:
        // a = 12
        //
        // 00000000 00000000 00000000 00001100
        //
        // After NOT:
        //
        // 11111111 11111111 11111111 11110011
        //
        // Result = -13
        //
        // Formula:
        // ~n = -(n + 1)

        System.out.println("NOT: " + (~a));

        // Output: -13
    }

    // ==================================================
    // 5. LEFT SHIFT (<<)
    // ==================================================

    static void leftShift(int a) {

        // Moves bits towards LEFT.
        //
        // a = 12 -> 00001100
        //
        // a << 1:
        //           00011000 = 24
        //
        // a << 2:
        //           00110000 = 48
        //
        // For values without overflow:
        // a << n = a * (2^n)
        //
        // Left shift by 1 -> multiply by 2

        System.out.println("Left Shift 1: " + (a << 1));

        System.out.println("Left Shift 2: " + (a << 2));

        // Output:
        // 24
        // 48
    }

    // ==================================================
    // 6. RIGHT SHIFT (>>)
    // ==================================================

    static void rightShift(int a) {

        // Moves bits towards RIGHT.
        //
        // a = 12 -> 00001100
        //
        // a >> 1:
        //           00000110 = 6
        //
        // a >> 2:
        //           00000011 = 3
        //
        // For positive integers:
        // a >> n = a / (2^n)
        //
        // Signed right shift preserves the sign
        // of negative numbers.

        System.out.println("Right Shift 1: " + (a >> 1));

        System.out.println("Right Shift 2: " + (a >> 2));

        // Output:
        // 6
        // 3
    }

    // ==================================================
    // 7. UNSIGNED RIGHT SHIFT (>>>)
    // ==================================================

    static void unsignedRightShift() {

        int a = -12;

        // >>> shifts bits towards RIGHT.
        //
        // Unlike >>, it fills the leftmost
        // positions with 0.
        //
        // For positive numbers:
        // >> and >>> produce the same result.
        //
        // For negative numbers:
        // >> preserves the sign.
        // >>> fills 0 from the left.
        //
        // Therefore, results can be different.

        System.out.println("Signed Shift: " + (a >> 2));

        System.out.println("Unsigned Shift: " + (a >>> 2));

        // Output:
        // Signed Shift: -3
        // Unsigned Shift: 1073741821
    }

    // ==================================================
    // 8. BITWISE ASSIGNMENT OPERATORS
    // ==================================================

    static void assignmentOperators() {

        int a = 12;
        int b = 10;

        // &= means a = a & b

        a &= b;
        System.out.println("AND Assignment: " + a);
        // Output: 8

        a = 12;

        // |= means a = a | b

        a |= b;
        System.out.println("OR Assignment: " + a);
        // Output: 14

        a = 12;

        // ^= means a = a ^ b

        a ^= b;
        System.out.println("XOR Assignment: " + a);
        // Output: 6

        a = 12;

        // <<= means a = a << 1

        a <<= 1;
        System.out.println("Left Shift Assignment: " + a);
        // Output: 24

        a = 12;

        // >>= means a = a >> 1

        a >>= 1;
        System.out.println("Right Shift Assignment: " + a);
        // Output: 6

        a = -12;

        // >>>= means a = a >>> 2

        a >>>= 2;
        System.out.println("Unsigned Assignment: " + a);
        // Output: 1073741821
    }

    // ==================================================
    // 9. DSA: CHECK EVEN OR ODD
    // ==================================================

    static void checkEvenOdd(int n) {

        // Last bit of an even number is always 0.
        // Last bit of an odd number is always 1.
        //
        // Example:
        // 6 = 0110
        // 7 = 0111
        //
        // n & 1 checks the last bit.
        //
        // If result = 0 -> Even
        // If result = 1 -> Odd

        if ((n & 1) == 0) {
            System.out.println(n + " is Even");
        } else {
            System.out.println(n + " is Odd");
        }
    }

    // ==================================================
    // 10. DSA: CHECK WHETHER A BIT IS SET
    // ==================================================

    static void checkBit(int n, int position) {

        // Bit positions start from 0, from the right.
        //
        // n = 10 -> 1010
        //
        // Position:
        // 3 2 1 0
        //
        // To check bit at position 1:
        //
        // 1 << 1 = 0010
        //
        // 1010 & 0010 = 0010
        //
        // Non-zero result means bit is SET.

        if ((n & (1 << position)) != 0) {
            System.out.println("Bit is SET");
        } else {
            System.out.println("Bit is NOT SET");
        }
    }

    // ==================================================
    // 11. DSA: SET A BIT
    // ==================================================

    static void setBit(int n, int position) {

        // Set means changing a particular bit to 1.
        //
        // n = 10 -> 1010
        //
        // Set bit at position 2.
        //
        // 1 << 2 = 0100
        //
        // 1010 | 0100 = 1110
        //
        // Result = 14

        int result = n | (1 << position);

        System.out.println("After Set Bit: " + result);
    }

    // ==================================================
    // 12. DSA: CLEAR A BIT
    // ==================================================

    static void clearBit(int n, int position) {

        // Clear means changing a particular bit to 0.
        //
        // n = 10 -> 1010
        //
        // Clear bit at position 1.
        //
        // 1 << 1 = 0010
        //
        // ~(0010) creates a mask where bit 1 is 0
        // and every other bit is 1.
        //
        // 1010 & 1101 = 1000
        //
        // Result = 8

        int result = n & ~(1 << position);

        System.out.println("After Clear Bit: " + result);
    }

    // ==================================================
    // 13. DSA: TOGGLE A BIT
    // ==================================================

    static void toggleBit(int n, int position) {

        // Toggle means:
        // 0 becomes 1
        // 1 becomes 0
        //
        // XOR is used for toggling.
        //
        // n = 10 -> 1010
        //
        // Toggle bit at position 1.
        //
        // 1 << 1 = 0010
        //
        // 1010 ^ 0010 = 1000
        //
        // Result = 8

        int result = n ^ (1 << position);

        System.out.println("After Toggle Bit: " + result);
    }
}