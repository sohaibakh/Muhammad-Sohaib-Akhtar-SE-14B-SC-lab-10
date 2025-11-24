package adt;

/**
 * An immutable Fraction ADT representing a rational number p/q.
 *
 * Abstraction Function:
 *   AF(numerator, denominator) = numerator / denominator, reduced form,
 *   denominator > 0.
 *
 * Representation Invariant:
 *   - denominator != 0
 *   - gcd(|numerator|, denominator) = 1 (always reduced)
 *   - denominator > 0
 *
 * No representation exposure: all fields are private final and no mutators exist.
 */
public final class Fraction {

    private final int numerator;
    private final int denominator;

    // ---- Creator ----
    public Fraction(int num, int den) {
        if (den == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }

        // Normalize sign: denominator always positive
        if (den < 0) {
            num = -num;
            den = -den;
        }

        int g = gcd(Math.abs(num), den);
        this.numerator = num / g;
        this.denominator = den / g;

        checkRep();
    }

    // ---- Producers ----

    /** Returns a new Fraction that is this + other */
    public Fraction add(Fraction other) {
        int n = this.numerator * other.denominator + other.numerator * this.denominator;
        int d = this.denominator * other.denominator;
        return new Fraction(n, d);
    }

    /** Returns a new Fraction that is this * other */
    public Fraction multiply(Fraction other) {
        return new Fraction(
                this.numerator * other.numerator,
                this.denominator * other.denominator
        );
    }

    // ---- Observers ----

    public int getNumerator() {
        return numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    /** Returns the double value of this fraction */
    public double toDouble() {
        return (double) numerator / denominator;
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Fraction)) return false;
        Fraction f = (Fraction) o;
        return numerator == f.numerator && denominator == f.denominator;
    }

    @Override
    public int hashCode() {
        return 31 * numerator + denominator;
    }

    // ---- Helpers ----

    private static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    /** Ensures representation invariant holds */
    private void checkRep() {
        assert denominator != 0 : "Denominator must not be zero";
        assert denominator > 0 : "Denominator must be positive";
    }
}
