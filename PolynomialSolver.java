import org.json.JSONObject;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class PolynomialSolver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the filename: ");
        String filename = sc.nextLine();
        try {
            // Load and parse JSON file
            String content = new String(Files.readAllBytes(Paths.get(filename)));
            JSONObject jsonObject = new JSONObject(content);

            JSONObject keys = jsonObject.getJSONObject("keys");
            int k = keys.getInt("k");

            List<BigInteger> xList = new ArrayList<>();
            List<BigInteger> yList = new ArrayList<>();

            // Get all keys except "keys" and sort them numerically
            List<String> sortedKeys = new ArrayList<>();
            for (String key : jsonObject.keySet()) {
                if (!key.equals("keys")) {
                    sortedKeys.add(key);
                }
            }
            // Sort keys numerically (as integers)
            Collections.sort(sortedKeys, (a, b) -> Integer.compare(Integer.parseInt(a), Integer.parseInt(b)));

            for (String key : sortedKeys) {
                int x = Integer.parseInt(key);
                JSONObject val = jsonObject.getJSONObject(key);
                int base = Integer.parseInt(val.getString("base"));
                String encoded = val.getString("value");
                BigInteger y = new BigInteger(encoded, base);

                xList.add(BigInteger.valueOf(x));
                yList.add(y);

                if (xList.size() == k) break;
            }

            BigInteger secret = lagrangeInterpolationAtZero(xList, yList);
            System.out.println("The secret (c) is: " + secret);
        } catch (IOException e) {
            System.err.println("Error reading JSON file: " + e.getMessage());
        }
    }

    public static BigInteger lagrangeInterpolationAtZero(List<BigInteger> x, List<BigInteger> y) {
        BigInteger result = BigInteger.ZERO;
        int k = x.size();

        for (int i = 0; i < k; i++) {
            BigInteger xi = x.get(i);
            BigInteger yi = y.get(i);

            BigInteger numerator = BigInteger.ONE;
            BigInteger denominator = BigInteger.ONE;

            for (int j = 0; j < k; j++) {
                if (i == j) continue;
                BigInteger xj = x.get(j);
                numerator = numerator.multiply(xj.negate());
                denominator = denominator.multiply(xi.subtract(xj));
            }

            BigInteger term = yi.multiply(numerator).divide(denominator);
            result = result.add(term);
        }

        return result;
    }
}
