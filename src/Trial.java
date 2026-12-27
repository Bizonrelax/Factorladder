import java.math.BigInteger;
public final class Trial {
    private Trial() {}
    public static BigInteger find(BigInteger n, long limit) {
        if (n.compareTo(BigInteger.ONE) <= 0) return null;
        for (long p : new long[]{2,3,5}) {
            BigInteger bp = BigInteger.valueOf(p);
            if (n.mod(bp).signum() == 0) return n.equals(bp) ? null : bp;
        }
        long[] step = {4,2,4,2,4,6,2,6};
        long d = 7; int i = 0;
        BigInteger root = Num.isqrt(n);
        while (d <= limit && BigInteger.valueOf(d).compareTo(root) <= 0) {
            BigInteger bd = BigInteger.valueOf(d);
            if (n.mod(bd).signum() == 0) return n.equals(bd) ? null : bd;
            d += step[i]; i = (i + 1) & 7;
        }
        return null;
    }
}
