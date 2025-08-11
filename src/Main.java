import java.util.Scanner;
public class Main {
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int[][] deliveries = {{128,135,139},{155,129,175},{129,130,185}};
        String[] years = {"Deliveries 2018","Deliveries 2019","Deliveries 2020"};
        String[] months = {"JAN", "FEB", "MAR"};
        int total=0;
        int max=0;
        int min=deliveries[0][0];

        System.out.println("----------------------------------------------------------------------");
        System.out.println("DELIVERIES REPORT");
        System.out.println("----------------------------------------------------------------------");
        System.out.print("\t\t\t\t\t\t\t");
        for (int i=0; i < months.length; i++)
        {
            System.out.print(months[i] + "\t\t\t\t");
        }
        System.out.println();
        for (int j=0; j < years.length; j++)
        {
            System.out.print(years[j]);
            for (int k=0; k < deliveries.length; k++)
            {
                System.out.print("\t\t\t\t"+deliveries[j][k]);
            }
            System.out.println();
        }

        for (int l = 0; l < deliveries.length; l++)
        {
            for (int m = 0; m < deliveries.length; m++)
            {
                int value = deliveries[l][m];
                total = total + value;
                if (value > max)
                {
                    max = value;
                }
                if (value < min)
                {
                    min = value;
                }
            }
        }

        System.out.println("----------------------------------------------------------------------");
        System.out.println("DELIVERIES STATISTICS");
        System.out.println("----------------------------------------------------------------------");
        System.out.println("Total Deliveries:     " + total);
        System.out.println("Maximum Deliveries:   " + max);
        System.out.println("Minimum Deliveries:   " + min);

    }
}