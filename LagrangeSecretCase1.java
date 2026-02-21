import java.math.BigInteger;

public class LagrangeSecretCase1 {

    public static void main(String[] args) {

        // k = minimum number of shares needed
        int k = 7;

        // x coordinates of the shares (share numbers)
        int[] x = {1,2,3,4,5,6,7};

        // y values as strings in their respective bases
        String[] values = {
            "13444211440455345511", // base 6
            "aed7015a346d635",      // base 15
            "6aeeb69631c227c",      // base 15
            "e1b5e05623d881f",      // base 16
            "316034514573652620673",// base 8
            "2122212201122002221120200210011020220200", // base 3
            "20120221122211000100210021102001201112121" // base 3
        };

        // corresponding bases for each value
        int[] bases = {6,15,15,16,8,3,3};

        // convert values to BigInteger in decimal
        BigInteger[] y = new BigInteger[k];
        for(int i=0;i<k;i++){
            y[i] = new BigInteger(values[i], bases[i]);
        }

        // compute the secret using Lagrange interpolation
        BigInteger secret = lagrangeSecret(x, y);

        System.out.println("Secret (f(0)) = " + secret);
    }

    public static BigInteger lagrangeSecret(int[] x, BigInteger[] y){
        int k = x.length;
        BigInteger secret = BigInteger.ZERO;

        for(int i=0;i<k;i++){
            BigInteger numerator = BigInteger.ONE;
            BigInteger denominator = BigInteger.ONE;

            for(int j=0;j<k;j++){
                if(i!=j){
                    numerator = numerator.multiply(BigInteger.valueOf(-x[j]));
                    denominator = denominator.multiply(BigInteger.valueOf(x[i]-x[j]));
                }
            }

            BigInteger term = y[i].multiply(numerator).divide(denominator);
            secret = secret.add(term);
        }
        return secret;
    }
}