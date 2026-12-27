import java.math.BigInteger;
public final class Num {
    private Num() {}
    private static final long[] SMALL = {2,3,5,7,11,13,17,19,23,29,31,37};
    private static final BigInteger U64 = BigInteger.ONE.shiftLeft(64);
    public static BigInteger isqrt(BigInteger n) {
        if (n.signum() < 0) throw new IllegalArgumentException("n < 0");
        if (n.signum() == 0) return BigInteger.ZERO;
        BigInteger x = BigInteger.ONE.shiftLeft((n.bitLength() + 1) / 2);
        while (true) {
            BigInteger y = x.add(n.divide(x)).shiftRight(1);
            if (y.compareTo(x) >= 0) return x;
            x = y;
        }
    }
    public static boolean isPrime(BigInteger n) {
        if (n.compareTo(BigInteger.TWO) < 0) return false;
        for (long p : SMALL) {
            BigInteger bp = BigInteger.valueOf(p);
            if (n.equals(bp)) return true;
            if (n.mod(bp).signum() == 0) return false;
        }
        if (n.compareTo(U64) < 0) {
            for (long a : SMALL) if (!mr(n, BigInteger.valueOf(a))) return false;
            return true;
        }
        return n.isProbablePrime(40);
    }
    private static boolean mr(BigInteger n, BigInteger a) {
        BigInteger nm1 = n.subtract(BigInteger.ONE);
        int s = nm1.getLowestSetBit();
        BigInteger d = nm1.shiftRight(s);
        BigInteger x = a.modPow(d, n);
        if (x.equals(BigInteger.ONE) || x.equals(nm1)) return true;
        for (int i = 1; i < s; i++) {
            x = x.multiply(x).mod(n);
            if (x.equals(nm1)) return true;
            if (x.equals(BigInteger.ONE)) return false;
        }
        return false;
    }
}
