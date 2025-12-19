package dbuu;

public class task_time {
    public static void main(String[] args) {
        String date = "06/09/24";
        int days = 141;
        getDate(date, days);
    }

    public static void getDate(String date, int days){
        int day=0, month=0, year=0, currYear =0;
        for(int i=0; i<2; i++){
            day = date.charAt(i) - '0';
        }
        for(int i=3; i<5; i++){
            month = date.charAt(i) - '0';
        }
        for(int i=6; i<8; i++){
            year = date.charAt(i) - '0';
            currYear = currYear * 10 + year;
            // System.out.println(currYear);
        }

        int nextDay = (day + days) % 31;
        int nextMonth = (days + day)/31;
        int nextYear = (month + nextMonth);
        System.out.println(month + nextMonth);

        if(nextYear >= 12){
            int c = nextYear/12;
            nextYear = currYear + c;
            System.out.println(nextYear);
        }

        System.out.println("day:- " + nextDay + " month :- " + nextMonth + " year :- " + nextYear);
    }
}
