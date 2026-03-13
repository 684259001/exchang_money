import com.npru.se.Hello;
import java.util.Scanner;

public class Cal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double num1, num2;
        int choice;

        System.out.print("กรอกตัวเลขที่ 1: ");
        num1 = sc.nextDouble();

        System.out.print("กรอกตัวเลขที่ 2: ");
        num2 = sc.nextDouble();

        System.out.println("กรุณาเลือกการคำนวณ");
        System.out.println("1 = บวก");
        System.out.println("2 = ลบ");
        System.out.println("3 = คูณ");
        System.out.println("4 = หาร");

        System.out.print("เลือกเมนู: ");
        choice = sc.nextInt();

        switch(choice) {
            case 1:
                System.out.println("ผลลัพธ์ = " + (num1 + num2));
                break;
            case 2:
                System.out.println("ผลลัพธ์ = " + (num1 - num2));
                break;
            case 3:
                System.out.println("ผลลัพธ์ = " + (num1 * num2));
                break;
            case 4:
                if(num2 != 0){
                    System.out.println("ผลลัพธ์ = " + (num1 / num2));
                }else{
                    System.out.println("ไม่สามารถหาร 0 ได้");
                }
                break;
            default:
                System.out.println("เลือกการคำนวณไม่ถูกต้อง");
        }

        sc.close();

        Hello greet = new Hello();
        greet.greeting();
        greet.greetingVietnam();
        String resultJapan = greet.greetingJapan();
        System.out.println(resultJapan);

    }
}