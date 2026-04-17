package OVchipkaart;

import java.util.Scanner;

public class MainOV {

    public static void main(String[] args) {


        anoniemeChipkaart kaart = new anoniemeChipkaart();
        kaart.setSaldo(20);
        kaartlezer lezer = new kaartlezer();

        lezer.inchecken(kaart);
        System.out.println("Je saldo is " + kaart.getSaldo() + " je bent " + kaart.getstatus());
       
        lezer.uitchecken(kaart);
        System.out.println("Je saldo is " + kaart.getSaldo() + " je bent " + kaart.getstatus());
        
        Scanner input = new Scanner(System.in);

        System.out.print("Hoeveel wil je opwaarderen? ");
        int bedrag = input.nextInt();

        kaart.opwaarderen(bedrag);

        System.out.println("Je saldo was: " + kaart.opwaarderen(bedrag) + ", je hebt " + bedrag + " opgewaardeerd" + ", je nieuwe saldo is: " + kaart.getSaldo());


    }
}

