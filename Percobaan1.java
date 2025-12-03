
public class Percobaan1 {

    static int faktorialRekursif(int n) {
        int faktor= 1;
        for (int i=n; i >= 1; i--){
            faktor= faktor*i;
        }
      return faktor; 
}
    static int faktorialIteratif(int n){
        int faktor= 1;
    for(int i= n; i >= 1; i--) {
        faktor= faktor*i;
    }
    return faktor;
    }
public static void main(String[] args) {
    System.out.println(faktorialRekursif(5));
    System.out.println(faktorialIteratif(5));
}
}