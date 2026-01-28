package _8_Drink;

import java.util.HashMap;
import java.util.Scanner;

public class Drink {
    public static void main(String[] args) {
        //문제8] HashMap<String, Integer> 컬렉션을 생성하고
        // “밀키스”는 700, “코카콜라”는 800, “펩시”는 1000, “칠성사이다”는 1200을 저장하시오.
        // 그리고 다음과 같이 음료수 이름을 입력받으면 HashMap에서 검색하여 가격을 출력하시오.

        HashMap<String, Integer> drink = new HashMap<>();

        drink.put("밀키스", 700);
        drink.put("코카콜라", 800);
        drink.put("펩시", 1000);
        drink.put("칠성사이다", 1200);

        Scanner sc = new Scanner(System.in);
        System.out.println("밀키스, 코카콜라, 펩시, 칠성사이다 있습니다.");

        while (true) {
            System.out.println("선택 >>");
            String inputDrink = sc.nextLine();

            if (inputDrink.equals("그만")){
                System.out.println("종료합니다...");
                sc.close();
                break;
            }
            if(drink.containsKey(inputDrink)){
                System.out.println(inputDrink + "는" + drink.get(inputDrink) + "원 입니다.");
            } else {
                System.out.println("음료가 없어요. 다시 선택해주세요.");
            }

        }

    }
}
