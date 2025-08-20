package playgame;
import java.util.Scanner;
public class guess {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //random number
        int num = (int)(Math.random()*10+1);
        int guess;
        int numGuesses =3;
        while(numGuesses>0)
        {
            System.out.println("Guess a number between 1 and 10:");
            guess=sc.nextInt();
            if(guess==num){
                System.out.println("Congragulations!You got the number");
            }
            else if(guess<num){
                System.out.println("Too Low");
            }
            else{
                System.out.println("Too High");
            }
            numGuesses--;
            if(numGuesses==0)
            {
                System.out.println("Opps ran out of Guesses!!");
            }
        }
    }
    
}
