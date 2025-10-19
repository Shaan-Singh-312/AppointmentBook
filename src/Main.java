import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) throws FileNotFoundException{
        /*boolean[][] schedule = new boolean[8][60];
        AppointmentBook a = new AppointmentBook(schedule);
        for(int i = 10; i<15; i++)schedule[1][i] = true;
        a.printPeriod(2);
        for(int i = 30; i<45; i++)schedule[1][i] = true;
        for(int i = 50; i<60; i++)schedule[1][i] = true;
        System.out.println(a.findFreeBlock(2,15));
        System.out.println(a.findFreeBlock(2,9));
        System.out.println(a.findFreeBlock(2,20));


        // Define new schedule and appointment book to match task
        schedule = new boolean[8][60];
        for(int i = 25; i<30; i++)schedule[1][i] = true;
        for(int i = 0; i<15; i++)schedule[2][i] = true;
        for(int i = 41; i<60; i++)schedule[2][i] = true;
        for(int i = 5; i<30; i++)schedule[3][i] = true;
        for(int i = 44; i<60; i++)schedule[3][i] = true;

        AppointmentBook b = new AppointmentBook(schedule);

        //Check schedule
        int period = 2;
        while(period < 5){
            System.out.println("Period: " + period);
            b.printPeriod(period);
            period++;
        }

        //Test makeAppointment with test cases from task
        System.out.println(b.makeAppointment(2,4,22));
        System.out.println(b.makeAppointment(3,4,3));
        System.out.println(b.makeAppointment(2,4,30));

        period = 2;
        while(period < 5){
            System.out.println("Period: " + period);
            b.printPeriod(period);
            period++;
        }*/
        System.out.println(read());
    }
    public static int read() throws FileNotFoundException{
        int total = 0;
        File f = new File("Schedules.txt");
        Scanner s = new Scanner(f);


        for(int i = 0; i < 1000; i++){
            boolean[][] schedule = new boolean[8][60];
            for (int j = 0; j < 8; j++){
                for (int k = 0; k< 60; k++){
                    schedule[j][k] = s.nextBoolean();
                    System.out.print(schedule[j][k] + " (" + (j+1) + "," + (k+1) + ") ");
                }
                System.out.println();
            }

            AppointmentBook book = new AppointmentBook(schedule);
            if (book.makeAppointment(s.nextInt(), s.nextInt(), s.nextInt())) total++;
            System.out.println();
        }


        return total;
    }
}