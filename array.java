/*public class array{
    public static void main(String[]args){
        String[] playlist={"song1","song2","song3"};
        System.out.println(playlist[0]);
    }
} */
import java.util.Scanner;
public class array{
    public static void main(String[]args){
        int[] score= new int[5];
        Scanner s = new Scanner(System.in);
        //score[0]=98;
        //score[1]=97;
        //score[2]=95;
        //score[3]=35;
        //score[4]=100;
        score[0]=s.nextInt();
        score[1]=s.nextInt();
        score[2]=s.nextInt();
        score[3]=s.nextInt();
        score[4]=s.nextInt();
        System.out.println(score[0]+score[1]+score[2]+score[3]+score[3]+score[4]);
    }
}
