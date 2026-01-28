package _7_Bank;

import _2_Phone.Phone;

import java.util.HashMap;
import java.util.Scanner;

public class BankMain {
    public static void main(String[] args) {
        //[문제7] 고객의 이름과 통장 잔액을 관리하는 프로그램을 해시맵을 이용하여 작성하시오.
        // 이 프로그램은 고객의 이름과 잔액을 누적하여 관리한다.
        // 한 고객의 입력이 끝나면 현재까지의 모든 고객의 통장 잔액을 출력한다.
        Scanner sc = new Scanner(System.in);

        HashMap<String, Integer> members = new HashMap<>();
        System.out.println("<< 통장 관리 프로그램입니다. >>");

        for (int i = 0; i < 5; i++) {
            System.out.println("이름과 전화번호(번호는 연속적으로 입력), 주소 >> ");
            String name = sc.next();
            int num = Integer.parseInt(sc.next());
            members.put(name, new Bank(name, num));
        }


        while (true){
            System.out.println("이름과 금액 입력>>");
            String name = sc.next();
            int num = Integer.parseInt(sc.next());
        }




        System.out.println("프로그램을 종료합니다...");

    }
}
