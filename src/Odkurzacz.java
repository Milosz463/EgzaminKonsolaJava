public class Odkurzacz {
   private boolean stanOdkurzacza=false;
   public void On(){
       stanOdkurzacza=true;
       Baza baza = new Baza();
       baza.Komunikat("Odkurzacz włączono");

   }
   public void Off(){
       stanOdkurzacza=false;
       Baza baza = new Baza();
       baza.Komunikat("Odkurzacz wyłączono");
   }
}
