import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        double kmBasi=2.20 , acilisUcreti=10.0 , tutar ,km;

        Scanner input = new Scanner(System.in);
        System.out.print("Mesafeyi giriniz(km cinsinden):");
        km=input.nextDouble();

        tutar = km*kmBasi;
        tutar += acilisUcreti;

        if(tutar<20){
            System.out.println("Ucretiniz: 20TL");
        }else{
            System.out.println("Ucretiniz:" +tutar+"TL");
        }

    }
}