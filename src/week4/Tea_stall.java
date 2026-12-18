package week4;
class branch1 {
    String name;
    int pricepercup;
    int cupsold;
    int employee;

    public branch1(String name, int pricepercup, int cupsold, int employee) {
        this.name = name;
        this.pricepercup = pricepercup;
        this.cupsold = cupsold;
        this.employee = employee;
    }
}

public class Tea_stall {
    public static void main(String[] args) {
        branch1 obj = new branch1("ligampally", 101, 50, 1);
        System.out.println(obj.name);
        System.out.println(obj.pricepercup);
        System.out.println(obj.cupsold);
        System.out.println(obj.employee);
    }
}


//public class Tea_stall {
//
//    static void main() {
//        String branchName = "Begumpet";
//        int PricePerCup = 10;
//        int CupsSold = 20;
//        int Employees = 2;
//
//        System.out.println("Branch Name:"+branchName);
//        System.out.println("Price Per Cup:"+PricePerCup);
//        System.out.println("Cups Sold:"+CupsSold);
//        System.out.println("NO.of Employees:"+Employees);
//        System.out.println("---------------------------------------");
//
//
//        String branchName2 = "Lingampally";
//        int PricePerCup2 = 15;
//        int CupsSold2 = 40;
//        int Employees2 = 5;
//
//        System.out.println("Branch Name:"+branchName2);
//        System.out.println("Price Per Cup:"+PricePerCup2);
//        System.out.println("Cups Sold:"+CupsSold2);
//        System.out.println("NO.of Employees:"+Employees2);
//        System.out.println("---------------------------------------");
//
//
//
//        String branchName3 = "Maisammaguda";
//        int PricePerCup3 = 20;
//        int CupsSold3 = 70;
//        int Employees3 = 10;
//
//        System.out.println("Branch Name:"+branchName3);
//        System.out.println("Price Per Cup:"+PricePerCup3);
//        System.out.println("Cups Sold:"+CupsSold3);
//        System.out.println("NO.of Employees:"+Employees3);
//        System.out.println("---------------------------------------");
//
//
//        String branchName4 = "kukatpally";
//        int PricePerCup4 = 50;
//        int CupsSold4 = 140;
//        int Employees4 = 20;
//
//        System.out.println("Branch Name:"+branchName4);
//        System.out.println("Price Per Cup:"+PricePerCup4);
//        System.out.println("Cups Sold:"+CupsSold4);
//        System.out.println("NO.of Employees:"+Employees4);
//        System.out.println("---------------------------------------");
//
//
//    }
//}
