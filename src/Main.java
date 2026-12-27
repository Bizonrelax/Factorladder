import java.math.BigInteger;
public final class Main {
    public static void main(String[] args) {
        if (args.length == 0) { usage(); System.exit(2); }
        switch (args[0]) {
            case "selftest" -> System.exit(SelfTest.run());
            case "factor" -> {
                if (args.length < 2) { usage(); System.exit(2); }
                System.out.println(line(new BigInteger(args[1])));
            }
            default -> { usage(); System.exit(2); }
        }
    }
    private static void usage() { System.out.println("Команды: selftest | factor <n>"); }
    private static String line(BigInteger n) {
        if (Num.isPrime(n)) return n + " — простое";
        BigInteger d = Trial.find(n, 1000000L);
        if (d == null) d = Fermat.find(n, 1000000L);
        if (d == null) return n + " — делитель не найден за лимит";
        return n + " = " + d + " × " + n.divide(d);
    }
}
