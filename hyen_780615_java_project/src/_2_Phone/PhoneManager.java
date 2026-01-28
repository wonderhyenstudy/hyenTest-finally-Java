package _2_Phone;

import java.util.HashMap;
import java.util.Scanner;

public class PhoneManager {
    public static void main(String[] args) {
        // [문제2] 작성할 클래스명: Phone 클래스, PhoneManager 클래스
        // 이름(name)과 전화번호(tel) 필드, 주소(address), 생성자 및 필요한 메소드를 가진 Phone 클래스를 작성하고,
        // 다음 실행 사례와 같이 작동하도록 main()을 가진 PhoneManager 클래스를 작성하세요.
        // 한 사람의 전화번호는 하나의 Phone 객체로 다룹니다.

        Scanner sc = new Scanner(System.in);
        HashMap<String, Phone> phoneBook = new HashMap<>();

        System.out.print("인원수 >> ");
        int count = sc.nextInt();

        for (int i = 0; i < count; i++) {
            System.out.println("이름과 전화번호(번호는 연속적으로 입력), 주소 >> ");
            String name = sc.next();
            String tel = sc.next();
            String address = sc.next();

            phoneBook.put(tel, new Phone(name, tel, address));
        }
        System.out.println("저장되었습니다...");

        while (true) {
            System.out.println("검색할 이름 >> ");
            String searchName = sc.next();

            if (searchName.equals("exit")) {
                System.out.println("프로그램을 종료합니다...");
                break;
            }

            Phone target = null;
            for (Phone p : phoneBook.values()) {
                if (p.getName().equals(searchName)) {
                    target = p;
                    break;
                }
            }

            if (target != null) {
                target.showInfo();
            } else {
                System.out.println(searchName + " 은(는) 없습니다.");
            }
        }

        sc.close();
    }

}
