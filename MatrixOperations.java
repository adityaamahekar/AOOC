import java.util.Scanner;

class MatrixOperations 
{
    public static void main(String args[]) 
{

        Scanner sc = new Scanner(System.in);

        int a[][] = new int[2][2];
        int b[][] = new int[2][2];
        int result[][] = new int[2][2];

        System.out.println("Enter elements of first 2x2 matrix:");
        for(int i = 0; i < 2; i++)
            for(int j = 0; j < 2; j++)
                a[i][j] = sc.nextInt();

        System.out.println("Enter elements of second 2x2 matrix:");
        for(int i = 0; i < 2; i++)
            for(int j = 0; j < 2; j++)
                b[i][j] = sc.nextInt();

        System.out.println("Choose Operation:");
        System.out.println("1. Addition");
        System.out.println("2. Multiplication");
        System.out.println("3. Transpose (First Matrix)");

        int choice = sc.nextInt();

        switch(choice) 
      {

            case 1:
                for(int i = 0; i < 2; i++)
                    for(int j = 0; j < 2; j++)
                        result[i][j] = a[i][j] + b[i][j];

                System.out.println("Addition Result:");
                for(int i = 0; i < 2; i++) 
		{
                    for(int j = 0; j < 2; j++)
                        System.out.print(result[i][j] + " ");
                    System.out.println();
                }
                break;

            case 2:
                for(int i = 0; i < 2; i++)
                    for(int j = 0; j < 2; j++) 
		   {
                        result[i][j] = 0;
                        for(int k = 0; k < 2; k++)
                            result[i][j] += a[i][k] * b[k][j];
                    }

                System.out.println("Multiplication Result:");
                for(int i = 0; i < 2; i++) 
		{
                    for(int j = 0; j < 2; j++)
                        System.out.print(result[i][j] + " ");
                    System.out.println();
                }
                break;

            case 3:
                System.out.println("Transpose of First Matrix:");
                for(int i = 0; i < 2; i++) 
		{
                    for(int j = 0; j < 2; j++)
                        System.out.print(a[j][i] + " ");
                    System.out.println();
                }
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}