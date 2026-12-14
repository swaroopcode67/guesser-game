import java.util.*;
import java.math.*;
public class guesser {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int fix= 41;
        System.out.println("welcome to the number guesser");
        System.out.println("you have 5 tries to guess the 2 digit number");
        int counter=5;
        int choice =0;

        while(counter>0 ){

            System.out.println("please guess the number");
             int guess= sc.nextInt();
            if(guess>fix){
                System.out.println("guess is higher than number, pick something lower");
            }
            else if(guess<fix){
                System.out.println("guess is lower than number, pick something higher");
            }
            else{
                System.out.println("you guessed the number");
                break;
            }

            counter--;
            if(counter<1){
                System.out.println("out of tries");
                break;
            }
        }


        }
    }

