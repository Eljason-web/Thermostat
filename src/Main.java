public class Main {
    public static void main(String[] args) {
        int[] q = {1,3,5,7,9,11,13,15,17,19,21};

        double [] x = {-2.73,5.56,8.91,10.45,-1.28,0.56,3.22,6.78,-3.22,-6.78,-3.95,7.34,9.67,-0.82,4.12,2.45,-4.00,1.39,3.89};
        double [][] z = new double[11][19];


        for (int i = 0; i < q.length; i++) {
            for (int j = 0; j < x.length; j++) {
                if (q[i] == 17) {
                    z[i][j] = Math.PI * Math.pow(Math.tan(x[j] / 2) + 2, 3);
                } else if (q[i] == 3 || q[i] == 5 || q[i] == 7 || q[i] == 11 || q[i] == 19) {
                    z[i][j] = Math.cbrt(Math.sin(Math.pow(Math.PI * (x[j] - 0.25), 3)));
                } else {
                    z[i][j] = Math.atan(1.0 / Math.exp(Math.abs(x[j])));
                }

            }

        }

        for (int i = 0; i < 11; i++) {
            for (int j = 0; j < 19; j++) {
                System.out.printf("%.3f", z[i][j]);
                System.out.print("   ");
            }
            System.out.println();
        }

    }
}
