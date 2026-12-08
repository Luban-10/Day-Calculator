import java.io.*;

public class dayCalculator
{
    static boolean leapYearChecker(int y){
        return (y%400==0) || ((y%4==0) && (y%100!=0));
    }

    static int daysInFebruary(int y){
        if(leapYearChecker(y)){
            return 29;
        }
        return 28;
    }

    static int dayOfYear(int y,int m,int d){
        int[]daysInMonth={31,daysInFebruary(y),31,30,31,30,31,31,30,31,30,31};
        int total=0;
        for(int i=0;i<m-1;i++){
            total+=daysInMonth[i];
        }
        total=total+d;
        return total;
    }

    static int daysInYear(int y){
        if(leapYearChecker(y)){
            return 366;
        }
        return 365;
    }

    static int daysInMonth(int y,int m){
        int[]days={31,daysInFebruary(y),31,30,31,30,31,31,30,31,30,31};
        return days[m-1];
    }

    static int monthNameToNumber(String m){
        if(m.equalsIgnoreCase("january")){
            return 1;
        }
        if(m.equalsIgnoreCase("february")){
            return 2;
        }
        if(m.equalsIgnoreCase("march")){
            return 3;
        }
        if(m.equalsIgnoreCase("april")){
            return 4;
        }
        if(m.equalsIgnoreCase("may")){
            return 5;
        }
        if(m.equalsIgnoreCase("june")){
            return 6;
        }
        if(m.equalsIgnoreCase("july")){
            return 7;
        }
        if(m.equalsIgnoreCase("august")){
            return 8;
        }
        if(m.equalsIgnoreCase("september")){
            return 9;
        }
        if(m.equalsIgnoreCase("october")){
            return 10;
        }
        if(m.equalsIgnoreCase("november")){
            return 11;
        }
        if(m.equalsIgnoreCase("december")){
            return 12;
        }
        return 0;
    }

    static boolean checkValidYear(int y){
        return y>=1000 && y<=9999;
    }

    static boolean checkValidMonth(int m){
        return m!=0;
    }

    static boolean checkValidDate(int y,int m,int d){
        return d>=1 && d<=daysInMonth(y,m);
    }

    public static void main(String[]args)throws IOException
    {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw=new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        try{

            pw.println("Enter the year you want to count from: ");
            pw.flush();
            int year1=Integer.parseInt(br.readLine().trim());
            if(!checkValidYear(year1)){
                pw.println("Invalid year input! Please try again.");
                pw.flush();
                return;
            }
            pw.println("Enter month you want to count from: ");
            pw.flush();
            int month1=monthNameToNumber(br.readLine().trim());
            if(!checkValidMonth(month1)){
                pw.println("Invalid month input! Please try again.");
                pw.flush();
                return;
            }
            pw.println("Enter the date you want to count from: ");
            pw.flush();
            int date1=Integer.parseInt(br.readLine().trim());
            if(!checkValidDate(year1,month1,date1)){
                pw.println("Invalid date input! Please try again.");
                pw.flush();
                return;
            }

            pw.println("Enter current year: ");
            pw.flush();
            int year2=Integer.parseInt(br.readLine().trim());
            if(!checkValidYear(year2)){
                pw.println("Invalid year input! Please try again.");
                pw.flush();
                return;
            }
            pw.println("Enter current month: ");
            pw.flush();
            int month2=monthNameToNumber(br.readLine().trim());
            if(!checkValidMonth(month2)){
                pw.println("Invalid month input! Please try again.");
                pw.flush();
                return;
            }
            pw.println("Enter current date: ");
            pw.flush();
            int date2=Integer.parseInt(br.readLine().trim());
            if(!checkValidDate(year2,month2,date2)){
                pw.println("Invalid date input! Please try again.");
                pw.flush();
                return;
            }

            // compare the full dates, not just the years
            if(year1*10000+month1*100+date1>year2*10000+month2*100+date2){
                pw.println("This is not a time machine! Please try again with a valid input.");
                pw.flush();
                return;
            }

            long totalDays=0;
            if(year1==year2){
                totalDays=dayOfYear(year2,month2,date2)-dayOfYear(year1,month1,date1);
            }
            else{
                totalDays=daysInYear(year1)-dayOfYear(year1,month1,date1);
                for(int j=year1+1;j<year2;j++){
                    totalDays=totalDays+daysInYear(j);
                }
                totalDays=totalDays+dayOfYear(year2,month2,date2);
            }

            // count total months first, then borrow if the end day is smaller
            int totalMonths=(year2-year1)*12+(month2-month1);
            int days=0;
            if(date2<date1){
                totalMonths--;
                int prevMonth=month2-1;
                int prevYear=year2;
                if(prevMonth<1){
                    prevMonth=12;
                    prevYear--;
                }
                days=date2+daysInMonth(prevYear,prevMonth)-date1;
            }
            else{
                days=date2-date1;
            }
            int years=totalMonths/12;
            int months=totalMonths%12;

            pw.println();
            pw.println(years+" year/s "+months+" month/s "+days+" days");
            pw.println(totalMonths+" months "+days+" days");
            pw.println("Total days: "+totalDays);
            pw.flush();
        }
        catch(NumberFormatException e){
            pw.println("Invalid number input! Please enter digits only.");
            pw.flush();
        }
    }
}
