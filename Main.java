import java.math.BigInteger;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Main {
    public static void main(String[] args) throws Exception {
        String json = new String(Files.readAllBytes(Paths.get("testcase1.json")));
        int n = extractInt(json, "\"n\"\\s*:\\s*(\\d+)");
        int k = extractInt(json, "\"k\"\\s*:\\s*(\\d+)");
        Pattern pattern = Pattern.compile("\\{\\s*\"base\"\\s*:\\s*\"(\\d+)\",\\s*\"value\"\\s*:\\s*\"([^\"]+)\"\\s*\\}");
        Matcher matcher = pattern.matcher(json);
        List<BigInteger> roots = new ArrayList<>();

        while (matcher.find()) {
            int base = Integer.parseInt(matcher.group(1));
            String valueStr = matcher.group(2);
            BigInteger root = new BigInteger(valueStr, base);
            roots.add(root);
        }

        List<BigInteger> selectedRoots = roots.subList(0, k);
        BigInteger product = BigInteger.ONE;
        for (BigInteger r : selectedRoots) {
            product = product.multiply(r);
        }
        if (k % 2 == 1) {
            product = product.negate();
        }

        System.out.println(product+" ");
    }

    private static int extractInt(String text, String regex) {
        Matcher m = Pattern.compile(regex).matcher(text);
        if (m.find()) {
            return Integer.parseInt(m.group(1));
        }
        return 0;
    }
}
