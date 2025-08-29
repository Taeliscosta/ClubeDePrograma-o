package codigo;

import java.util.Scanner;
import java.util.Arrays;

public class Uri1361 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        while (n-- > 0) {
            int x = scanner.nextInt();
            int az[] = new int[x];
            int ver[] = new int[x];
            int azSize = 0, verSize = 0;
            
            for (int i = 0; i < x; i++) {
                int a = scanner.nextInt();
                if (a > 0)
                    ver[verSize++] = a;
                else
                    az[azSize++] = -a;
            }
            
            if (verSize == 0 || azSize == 0) {
                System.out.println("1");
            } else {
                Arrays.sort(ver, 0, verSize);
                Arrays.sort(az, 0, azSize);
                
                int i = 0, j = 0, ans = 0, current = 0;
                while (true) {
                    while (i < azSize && az[i] <= current)
                        i++;
                    
                    if (i == azSize)
                        break;
                    current = az[i];
                    ans++;
                    while (j < verSize && ver[j] <= current)
                        j++;
                    
                    if (j == verSize)
                        break;
                    current = ver[j];
                    ans++;
                }
                i = 0;
                j = 0;
                current = 0;
                int an2 = 0;
                while (true) {
                    while (i < verSize && ver[i] <= current)
                        i++;
                    
                    if (i == verSize)
                        break;
                    current = ver[i];
                    an2++;
                    while (j < azSize && az[j] <= current)
                        j++;
                    
                    if (j == azSize)
                        break;
                    current = az[j];
                    an2++;
                }
                System.out.println(Math.max(ans, an2));
            }
        }
        scanner.close();
    }
}
