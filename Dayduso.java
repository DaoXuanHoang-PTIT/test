import java.util.*;

public class Dayduso {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = Integer.parseInt(sc.nextLine());

        while (T-- > 0) {
            long N = sc.nextLong();

            if (N == 0) {
                System.out.println("Impossible");
                continue;
            }

            boolean[] seen = new boolean[10];
            int count = 0;
            long K = 0;

            for (long i = 1; i <= 10000000; i++) {
                K = i * N;
                long tmp = K;

                while (tmp > 0) {
                    int d = (int)(tmp % 10);
                    if (!seen[d]) {
                        seen[d] = true;
                        count++;
                    }
                    tmp /= 10;
                }

                if (count == 10) break;
            }

            if (count == 10)
                System.out.println(K);
            else
                System.out.println("Impossible");
        }
    }
}
