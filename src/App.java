import java.util.Random;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Random slump_generator = new Random();
        Scanner myObj = new Scanner(System.in);
        int hemligt_tal = slump_generator.nextInt(9) + 1;
        System.out.println("Skriv en siffra mellan 1-9, du har 3 försök");
        
        for (int i = 0; i < 4; i++) {
            int användare_svar = myObj.nextInt();
            int försök_kvar= 3-i;

            if (användare_svar == hemligt_tal) {
                System.out.println("grattis du fick rätt!");
                break;
            } 

            else 
            {
                System.out.println("Fel du har " + försök_kvar + " försök kvar, försök igen!");
                försök_kvar=försök_kvar - i;

            }
            
         
            if (försök_kvar==0) 
            {
                System.out.println("Du har förlorat rätta svaret är " + hemligt_tal);
                break;
            }
            
        }
        myObj.close();
    }
}
