//public class SalaryCalculation {
//    public static void main(String[] args) {
//
//        long pf = 0;
//        int completedYears = 0;
//
//        for (int i = 1; i <= years * 12; i++) {
//
//            int currentMonth = ((joinMonth - 1 + i - 1) % 12) + 1;
//
//
//            if (currentMonth == joinMonth) {
//
//                completedYears++;
//
//                double rate = 12;
//
//                if (completedYears == 4)
//                    rate = 20;
//                else if (completedYears == 8)
//                    rate = 15;
//
//                salary += (long) Math.ceil(salary * rate / 100.0);
//            }
//
//
//            if (currentMonth == 4 && completedYears >= 1) {
//
//                double fyRate;
//
//                if (completedYears < 4)
//                    fyRate = 11;
//                else if (completedYears < 8)
//                    fyRate = 9;
//                else
//                    fyRate = 6;
//
//                salary += (long) Math.ceil(salary * fyRate / 100.0);
//            }
//
//
//            pf += (long) Math.ceil(salary * 0.12);
//
//
//            pf += (long) Math.ceil(pf * 0.01);
//        }
//
//        System.out.println("Final Salary = " + salary);
//        System.out.println("Final Accumulated PF = " + pf);
//    }
//}
