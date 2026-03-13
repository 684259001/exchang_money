import java.util.Scanner;

public class money_exchange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double money1;
        int choice;
        System.out.print("กรอกค่าเงิน : ");
        money1 = sc.nextDouble();

        System.out.println("กรุณาเลือกค่าเงิน");
        System.out.println("1 = Japan ญี่ปุ่น");
        System.out.println("2 = Vietnam เวียดนาม");

        System.out.print("เลือกเมนู: ");
        choice = sc.nextInt();

        switch(choice) {
            case 1:
                System.out.println("ค่าเงินไทย-ญี่ปุ่น = " + (money1 * 0.20));
                break;
                case 2:
                System.out.println("ค่าเงินไทย-เวียดนาม = " + (money1 * 0.0012));
                break;
            default:
                System.out.println("เลือกการคำนวณไม่ถูกต้อง");
        }

        final double RATE_JPAN = 0.20;
        final double RATE_VIETNAM = 0.0012;

        sc.close();
    }
}