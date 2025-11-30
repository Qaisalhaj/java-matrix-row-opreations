package javaapplication55;
import java.util.Scanner;
public class JavaApplication55 {
static Scanner s=new Scanner(System.in);

 public static void main(String[] args) {
     
     System.out.println("Enter the size of The matrix >>");
        int[][]x=new int[s.nextInt()][s.nextInt()];
        insert(x);
        for(;;){
            System.out.println("Choose operation:\n 1.Swap 2 rows\n 2.Multiply by a nonZero constant\n 3.Multiply a row by a nonZero Constant and add to to another row");
            int y=s.nextInt();
            switch(y){
                case 1:
                    System.out.println("Enter 2 rows");
                    swap(s.nextInt(),s.nextInt(),x);
                    break;

                case 2:
                    System.out.println("Enter a constant and a row");
                    mult(s.nextInt(),s.nextInt(),x);
                    break;

                case 3:
                    System.out.println("Enter a constant and 2 rows");
                    multSum(s.nextInt(),s.nextInt(),s.nextInt(),x);
                    break;

                default:
                    System.out.println("Choose from operations 1-3");

            }
        }





    }

    private static void insert(int[][] x) {
        System.out.println("Insert matrix elements");
        for (int i = 0; i < x.length; i++) {
            for (int j = 0; j < x[0].length; j++) {
                x[i][j] = s.nextInt();
            }}
        System.out.println("The matrix you entered is: ");
        print(x);

    }


    private static void print(int[][] x) {
        for (int i = 0; i < x.length; i++) {
            for (int j = 0; j < x[0].length; j++) {
                System.out.print(x[i][j]+" ");
            }
            System.out.println();
        }
    }

    private static void mult(int constant,int row, int[][] x) {
        System.out.println("Operation performed: "+constant+"R"+row);
        row--;
        for (int i = 0; i < x[0].length; i++) {
            x[row][i]*=constant;
        }
        print(x);

    }

    private static void multSum(int constant, int rowx, int rowy, int[][] x) {
        System.out.println("Operation performed: "+constant+"R"+rowx+"+R"+rowy+"->"+rowy);
        rowx--;
        rowy--;
        for(int i=0;i<x[0].length;i++){
            x[rowy][i]=x[rowy][i]+constant*x[rowx][i];

        }
        print(x);
    }


    private static void swap(int rowx, int rowy, int[][] x) {
        System.out.println("Operation performed: R"+rowx+"<->R"+rowy);
        rowx--;
        rowy--;
        int temp;
        for (int i = 0; i < x[0].length; i++) {
            temp = x[rowx][i];
            x[rowx][i] = x[rowy][i];
            x[rowy][i] = temp;
        }
        print(x);
    }

 }

