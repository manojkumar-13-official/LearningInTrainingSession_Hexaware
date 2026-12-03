package Day_17;

import java.util.function.BiPredicate;

public class ExamAndInterviewMarks {
    public static void main(String[] args) {
        BiPredicate<Integer,Integer> check= (eMark,iMark) -> eMark>=60 && iMark>=50;
        System.out.println(check.test(72,50));
    }
}
