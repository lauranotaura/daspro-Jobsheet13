import java.util.Scanner;
public class ModifikasiPercobaan2 {
   
    static int hitungPangkat(int x, int y) {
        if (y == 0) { 
            return (1);
        } else { 
            return (x * hitungPangkat(x, y - 1));
        }
    }

    static int hitungPangkatDanCetak(int x, int y) {
        if (y == 0) {
           
            System.out.print("1");
            return 1;
        } else {
           
            System.out.print(x);

            if (y > 0) {
                System.out.print("x");
            }
            
         
            int hasilRekursi = hitungPangkatDanCetak(x, y - 1);
            
          
            return (x * hasilRekursi);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bilangan;
        int pangkat;

        // Input
        System.out.print("Bilangan yang dihitung: ");
        bilangan = sc.nextInt();
        System.out.print("Pangkat: ");
        pangkat = sc.nextInt();

        System.out.println("\nHasil hitungPangkat(" + bilangan + ", " + pangkat + "): " + hitungPangkat(bilangan, pangkat));

       
        System.out.print("Deret perhitungan: ");
        int hasilDeret = hitungPangkatDanCetak(bilangan, pangkat);
        System.out.println(" = " + hasilDeret);
        
        sc.close();
    }
}

