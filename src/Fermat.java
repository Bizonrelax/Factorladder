import java.math.BigInteger;
public final class Fermat {
    private Fermat() {}
    public static BigInteger find(BigInteger n, long maxSteps) {
        if (n.signum() <= 0) return null;
        if (!n.testBit(0)) return n.equals(BigInteger.TWO) ? null : BigInteger.TWO;
        BigInteger a = Num.isqrt(n);
        if (a.multiply(a).compareTo(n) < 0) a = a.add(BigInteger.ONE);
        for (long k = 0; k < maxSteps; k++) {
            BigInteger b2 = a.multiply(a).subtract(n);
            BigInteger b = Num.isqrt(b2);
            if (b.multiply(b).equals(b2)) {
                BigInteger f = a.subtract(b);
                return (f.compareTo(BigInteger.ONE) > 0 && f.compareTo(n) < 0) ? f : null;
            }
            a = a.add(BigInteger.ONE);
        }
        return null;
    }
}
