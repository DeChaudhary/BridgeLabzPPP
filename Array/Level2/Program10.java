import java.util.Scanner;
public class Program10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String numStr = sc.next();
        int[] freq = new int[10];

        for(int i=0;i<numStr.length();i++){
            int digit = numStr.charAt(i)-'0';
            freq[digit]++;
        }

        for(int i=0;i<10;i++){
            if(freq[i]>0)
                System.out.println("Digit " + i + " occurs " + freq[i] + " times");
        }
        sc.close();
    }
}