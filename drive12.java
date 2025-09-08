import java.math.BigInteger;
import java.util.*;
import java.util.regex.*;
import java.nio.file.*;  // for reading JSON files

public class drive12 {

    // Lagrange interpolation to compute constant term (at x=0)
    public static BigInteger lagrangeConstant(List<BigInteger> x, List<BigInteger> y) {
        BigInteger result = BigInteger.ZERO;

        for (int i = 0; i < x.size(); i++) {
            BigInteger term = y.get(i);
            for (int j = 0; j < x.size(); j++) {
                if (i != j) {
                    // (0 - xj) / (xi - xj)
                    term = term.multiply(x.get(j).negate())
                               .divide(x.get(i).subtract(x.get(j)));
                }
            }
            result = result.add(term);
        }
        return result;
    }

    // Function to parse JSON string and compute C
    public static void solve(String jsonData) {
        // Extract n and k
        Matcher mN = Pattern.compile("\"n\"\\s*:\\s*(\\d+)").matcher(jsonData);
        Matcher mK = Pattern.compile("\"k\"\\s*:\\s*(\\d+)").matcher(jsonData);
        int n = mN.find() ? Integer.parseInt(mN.group(1)) : 0;
        int k = mK.find() ? Integer.parseInt(mK.group(1)) : 0;

        List<BigInteger> xVals = new ArrayList<>();
        List<BigInteger> yVals = new ArrayList<>();

        // Regex to capture "index": { "base": "...", "value": "..." }
        Matcher m = Pattern.compile("\"(\\d+)\"\\s*:\\s*\\{[^}]*\"base\"\\s*:\\s*\"(\\d+)\"[^}]*\"value\"\\s*:\\s*\"([^\"]+)\"[^}]*\\}")
                           .matcher(jsonData);

        while (m.find() && xVals.size() < k) {
            int idx = Integer.parseInt(m.group(1));
            int base = Integer.parseInt(m.group(2));
            String value = m.group(3);

            BigInteger decimalValue = new BigInteger(value, base);

            xVals.add(BigInteger.valueOf(idx));
            yVals.add(decimalValue);
        }

        BigInteger C = lagrangeConstant(xVals, yVals);
        System.out.println("Constant term (C) = " + C);
    }

    public static void main(String[] args) throws Exception {
        // 🔹 Call first JSON file (data1.json)
        String json1 = new String(Files.readAllBytes(Paths.get("testcase1.json")));
        System.out.println("=== Testcase 1 ===");
        solve(json1);

        // 🔹 Call second JSON file (data2.json)
        String json2 = new String(Files.readAllBytes(Paths.get("testcase2.json")));
        System.out.println("=== Testcase 2 ===");
        solve(json2);
    }
}

