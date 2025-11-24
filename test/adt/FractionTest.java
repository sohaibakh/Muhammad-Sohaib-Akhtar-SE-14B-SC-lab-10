package adt;

import static org.junit.Assert.*;
import org.junit.Test;

public class FractionTest {

    // ---- Creator Tests ----

    @Test
    public void testSimpleCreation() {
        Fraction f = new Fraction(3, 4);
        assertEquals(3, f.getNumerator());
        assertEquals(4, f.getDenominator());
    }

    @Test
    public void testReduction() {
        Fraction f = new Fraction(6, 8);
        assertEquals(3, f.getNumerator());
        assertEquals(4, f.getDenominator());
    }

    @Test
    public void testNegativeDenominatorNormalized() {
        Fraction f = new Fraction(3, -4);
        assertEquals(-3, f.getNumerator());
        assertEquals(4, f.getDenominator());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testZeroDenominator() {
        new Fraction(1, 0);
    }

    @Test
    public void testZeroNumerator() {
        Fraction f = new Fraction(0, 5);
        assertEquals(0, f.getNumerator());
        assertEquals(1, f.getDenominator()); // normalized
    }

    

    @Test
    public void testAddSimple() {
        Fraction a = new Fraction(1, 4);
        Fraction b = new Fraction(1, 4);
        Fraction sum = a.add(b);
        assertEquals(1, sum.getNumerator());
        assertEquals(2, sum.getDenominator());
    }

    @Test
    public void testAddNegative() {
        Fraction a = new Fraction(3, 4);
        Fraction b = new Fraction(-1, 4);
        Fraction sum = a.add(b);
        assertEquals(1, sum.getNumerator());  // (3/4) + (-1/4) = 2/4 → 1/2
        assertEquals(2, sum.getDenominator());
    }

    // ---- Multiply Tests ----

    @Test
    public void testMultiplySimple() {
        Fraction a = new Fraction(2, 3);
        Fraction b = new Fraction(3, 5);
        Fraction prod = a.multiply(b);
        assertEquals(2, prod.getNumerator());
        assertEquals(5, prod.getDenominator());
    }

    @Test
    public void testMultiplyZero() {
        Fraction a = new Fraction(0, 3);
        Fraction b = new Fraction(5, 7);
        Fraction prod = a.multiply(b);
        assertEquals(0, prod.getNumerator());
        assertEquals(1, prod.getDenominator()); // reduced
    }

    // ---- Observer Tests ----

    @Test
    public void testToDouble() {
        Fraction f = new Fraction(1, 2);
        assertEquals(0.5, f.toDouble(), 0.0001);
    }
}
