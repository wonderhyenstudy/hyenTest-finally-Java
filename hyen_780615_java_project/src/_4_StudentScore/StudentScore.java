package _4_StudentScore;

public class StudentScore {

    public static void main(String[] args) {
        int[][] scores = {
                            {80, 60, 70},
                            {90, 95, 80},
                            {75, 80, 100},
                            {80, 70, 95},
                            {100, 65, 80}
                         };



        System.out.println("학생번호   국어   영어   수학    총점    평균");
        System.out.println("=============================================");

        for(int[] row : scores) {
            int sum = 0;
            double avg = 0 ;
            int count = 1;

            System.out.print(count +  "번 학생 :  ");

            for (int val :row){
                System.out.print(val + "    ");
                sum += val;
            }
            count++;
            avg = sum / row.length;
            System.out.print(sum + "    ");
            System.out.print(avg);
            System.out.println();
        }

    }
}
