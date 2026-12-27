import java.math.BigInteger;
public final class SelfTest {
    private static int pass = 0, fail = 0;
    private static BigInteger bi(String s) { return new BigInteger(s); }
    private static void check(String name, boolean ok) {
        if (ok) { pass++; System.out.println("PASS " + name); }
        else { fail++; System.out.println("FAIL " + name); }
    }
    private static boolean eq(BigInteger a, String s) { return a != null && a.equals(bi(s)); }
    public static int run() {
        check("561 составное", !Num.isPrime(bi("561")));
        check("1105 составное", !Num.isPrime(bi("1105")));
        check("41041 составное", !Num.isPrime(bi("41041")));
        check("2^61-1 простое", Num.isPrime(bi("2305843009213693951")));
        check("isqrt 15", eq(Num.isqrt(bi("15")), "3"));
        check("isqrt 16", eq(Num.isqrt(bi("16")), "4"));
        check("isqrt 10^40", eq(Num.isqrt(BigInteger.TEN.pow(40)), "1" + "0".repeat(20)));
        check("trial 8051", eq(Trial.find(bi("8051"), 1000), "83"));
        check("trial 2^32+1", eq(Trial.find(bi("4294967297"), 100000), "641"));
        check("trial 97 простое", Trial.find(bi("97"), 1000) == null);
        check("fermat 8051", eq(Fermat.find(bi("8051"), 1000), "83"));
        check("fermat 9409 квадрат", eq(Fermat.find(bi("9409"), 10), "97"));
        check("fermat близкие", eq(Fermat.find(bi("1000036000099"), 1000), "1000003"));
        check("делимость", bi("1000036000099").mod(bi("1000003")).signum() == 0);
        System.out.println("ИТОГ: PASS=" + pass + " FAIL=" + fail);
        return fail == 0 ? 0 : 1;
    }
}
