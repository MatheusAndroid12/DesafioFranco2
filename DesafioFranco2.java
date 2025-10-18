import java.util.Scanner;

public class DesafioFr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        long SomaTotal= (long) n * (n + 1) / 2; 
        long SomaDada = 0;
        
        for (int i = 0; i < n - 1; i++) {
            SomaDada += sc.nextInt();
        }
        
        System.out.println(SomaTotal - SomaDada); 
        sc.close();
    }
}