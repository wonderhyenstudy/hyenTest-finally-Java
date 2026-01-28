package _6_Split;

import java.util.Scanner;

public class Split {
    public static void main(String[] args) {
        // [문제6] Scanner를 이용하여 한 라인을 읽고,
        // ,(콤마)로 분리된 어절이 몇 개인지 출력을 반복하는 프로그램을 작성하시오. “exit”이 입력되면 종료한다.

        Scanner sc = new Scanner(System.in);


        while (true) {
            System.out.println("내용을 입력하세요 : ");
            String word = sc.nextLine();

            String[] words = word.split(" "); // 공백을 기준으로 자름

            System.out.println("어절 개수는" + word.length());

            if (word.equals("exit")) {
                System.out.println("종료합니다...");
                sc.close();
                return;
            }

        }

    }
}
