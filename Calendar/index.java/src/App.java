import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        // Input
        System.out.print("Month : ");
        int month = input.nextInt();

        System.out.print("Date  : ");
        int day = input.nextInt();

        System.out.print("Year  : ");
        int year = input.nextInt();

        String Month;
        String holiday = "No holiday"; // Default in case no match is found

        // Convert month number to name
        switch (month) {
            case 1: Month = "January"; break;
            case 2: Month = "February"; break;
            case 3: Month = "March"; break;
            case 4: Month = "April"; break;
            case 5: Month = "May"; break;
            case 6: Month = "June"; break;
            case 7: Month = "July"; break;
            case 8: Month = "August"; break;
            case 9: Month = "September"; break;
            case 10: Month = "October"; break;
            case 11: Month = "November"; break;
            case 12: Month = "December"; break;
            default:
                System.out.println("Invalid Month or Day");
                input.close();
                return;
        }

        // Check for specific holidays
        switch (month) {
            case 1:
                if (day == 1) 
                holiday = "New Year's Day";
                break;
            case 2:
                if (day == 10)
                holiday = "Chinese New Year";
                break;
            case 3:
                if (day == 28)
                holiday = "Maundy Thursday";
                if (day == 29)
                holiday = "Good Friday";
                if (day == 30)
                holiday = "Black Saturday";
            case 4:
                if (day == 9)  holiday = "Day of Valor";
                if (day == 10) holiday = "Eidul Fitr";
                break;
            case 5:
                if (day == 1) holiday = "Labor Day";
                break;
            case 6:
                if (day == 12) holiday = "Independence Day";
                if (day == 16) holiday = "Eidul Adha";
                break;
            case 8:
                if (day == 21) holiday = "Ninoy Aquino Day";
                if (day == 26) holiday = "National Heroes Day";
                break;
            case 11:
                if (day == 1) holiday = "All Saints' Day";
                if (day == 2) holiday = "All Souls' Day";
                if (day == 30) holiday = "Bonifacio Day";
                break;
            case 12:
                if (day == 8)  holiday = "Immaculate Conception";
                if (day == 24) holiday = "Christmas Holiday";
                if (day == 25) holiday = "Christmas Day";
                if (day == 30) holiday = "Rizal Day";
                if (day == 31) holiday = "New Year's Eve";
                break;
        }
                if (day >= 1 && day <= 31) {
                System.out.println(Month + " " + day + ", " + year + "   " + holiday);
                } else {
                System.out.println("Invalid Month or Day");
                }
                

        input.close();
    }
}