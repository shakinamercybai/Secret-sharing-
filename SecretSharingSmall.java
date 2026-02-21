import java.math.BigInteger;

public class SecretSharingSmall {

    public static void main(String[] args) {
        int[] x = {1, 2, 3};
        BigInteger[] y = new BigInteger[3];
        y[0] = new BigInteger("4", 10);
        y[1] = new BigInteger("111", 2);    
        y[2] = new BigInteger("12", 10);

        BigInteger secret = BigInteger.ZERO;
        for (int i = 0; i < 3; i++) {

            BigInteger numerator = BigInteger.ONE;
            BigInteger denominator = BigInteger.ONE;

            for (int j = 0; j < 3; j++) {
                if (i != j) {
                    numerator = numerator.multiply(BigInteger.valueOf(-x[j]));
                    denominator = denominator.multiply(
                            BigInteger.valueOf(x[i] - x[j]));
                }
            }

            BigInteger term = y[i].multiply(numerator).divide(denominator);
            secret = secret.add(term);
        }

        System.out.println("Secret (f(0)) = " + secret);
    }
}