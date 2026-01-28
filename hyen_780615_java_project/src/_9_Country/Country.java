package _9_Country;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Country {
    public static void main(String[] args) {

        // [문제9] 5개의 나라 이름과 인구를 입력받아 해시맵에 저장하고,
        // 가장 인구가 적은 나라를 검색하여 출력하는 프로그램을 작성하시오.
        // 이때 다음 해시맵을 이용하시오.
        // HashMap<String, Integer> nations = new HashMap<String, Integer>();

        HashMap<String, Integer> nations = new HashMap<String, Integer>();

        int minPopulation = Integer.MAX_VALUE;
        String minNationName = "";

        Scanner sc = new Scanner(System.in);
        System.out.println("나라 이름과 인구를 5개 입력하세요. (예: Korea 5000)");

        for (int i = 0; i < 5; i++) {
            System.out.println("나라 이름, 인구 >>");
            String name = sc.next();
            int population = sc.nextInt();

            nations.put(name, population);
        }

        for(Map.Entry<String, Integer> entry : nations.entrySet()){
            int currentPop = entry.getValue();
            if(currentPop < minPopulation ) {
                minPopulation = currentPop;
                minNationName = entry.getKey();
            }
        }

        System.out.println("제일 인구가 적은 나라는 (" + minNationName + ", " + minPopulation + ")");


        sc.close();


    }
}
