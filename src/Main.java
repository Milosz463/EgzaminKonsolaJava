import java.util.Scanner;
import java.util.SortedMap;

public class Main {
    public static void main(String[] args) {
        Pralka pralka=new Pralka();
        Odkurzacz odkurzacz=new Odkurzacz();
        System.out.println("Podaj numer prania 1..12");
        Scanner scanner=new Scanner(System.in);
        int number=scanner.nextInt();
        pralka.numerProgramu(number);
        if(number<0||number>12){
            System.out.println("Niewlasciwy numer");
        }else{
            System.out.println("Numer ustawiono poprawnie");
        }
        odkurzacz.On();
        odkurzacz.On();
        odkurzacz.On();
        Baza baza=new Baza();
        baza.Komunikat("Odkurzacz wyladowal sie");
        odkurzacz.Off();
    }
}