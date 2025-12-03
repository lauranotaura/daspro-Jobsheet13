import java.util.Scanner;

public class Tugas3 {

   

    static int hitungTotalRekursif(int[] data, int index) {
       
        if (index < 0) { 
            return 0;
        } else {
           
            return data[index] + hitungTotalRekursif(data, index - 1);
        }
    }

    
    static int hitungTotalIteratif(int[] data) {
        int total = 0;
        
        
        for (int i = 0; i < data.length; i++) {
            total += data[i];
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah angka yang ingin dihitung (N): ");
        int N = sc.nextInt();

       
        int[] dataAngka = new int[N];
        
       
        for (int i = N; i >= 1; i--) {
            System.out.print("Masukkan angka ke-" + i + ": ");
            
            dataAngka[i - 1] = sc.nextInt();
        }
        
        System.out.println("------------------------------------------------");

        
        int totalRekursif = hitungTotalRekursif(dataAngka, N - 1); 
        System.out.println("Total (Rekursif) dari " + N + " angka yang dimasukkan adalah: " + totalRekursif);

       
        int totalIteratif = hitungTotalIteratif(dataAngka);
        System.out.println("Total (Iteratif) dari " + N + " angka yang dimasukkan adalah: " + totalIteratif);

        sc.close();
    }
} 