import java.util.Scanner;
public class Program8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        int[] phy = new int[n], chem = new int[n], math = new int[n];
        double[] perc = new double[n];
        char[] grade = new char[n];

        for(int i=0;i<n;i++){
            System.out.print("Enter Physics marks: ");
            phy[i] = sc.nextInt();
            System.out.print("Enter Chemistry marks: ");
            chem[i] = sc.nextInt();
            System.out.print("Enter Math marks: ");
            math[i] = sc.nextInt();
            int total = phy[i] + chem[i] + math[i];
            perc[i] = total/3.0;
            if(perc[i]>=90) grade[i] = 'A';
            else if(perc[i]>=75) grade[i] = 'B';
            else if(perc[i]>=50) grade[i] = 'C';
            else grade[i] = 'D';
        }

        for(int i=0;i<n;i++){
            System.out.println("Student " + (i+1) + " - Phy: " + phy[i] + " Chem: " + chem[i] + " Math: " + math[i] + " %: " + perc[i] + " Grade: " + grade[i]);
        }
        sc.close();
    }
}