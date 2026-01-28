package _5_CircleArray;

import java.util.Scanner;

public class CircleArray {
    public static void main(String[] args) {

        // [문제5] 원을 표현하는 다음 Circle 클래스를 활용하여,
        // Circle 객체 배열을 생성하고,
        // 사용자로부터 4개의 반지름을 입력받아 배열에 저장한 뒤,
        // 배열을 검색하여
        // 원 면적의 합을 출력하는
        // main() 메소드를 가진 CircleArray 클래스를 작성하시오.
        Scanner sc = new Scanner(System.in);
        Circle[] circles = new Circle[4];
        double sum = 0;

        for (int i = 0; i < circles.length ; i++) {
            System.out.println("반지름 >> ");
            int radius = sc.nextInt();
            circles[i] = new Circle(radius);
            System.out.println("저장하였습니다.");
        }

        for (Circle cicle : circles) {
            sum += cicle.getArea();
        }

        System.out.println("원의 면적 전체 합은" + sum);
    }
}
