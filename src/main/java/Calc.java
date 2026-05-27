import java.util.ArrayList;

public class Calc {
    public static ArrayList<Integer> getAbsolute(ArrayList<Integer> numbers) {

        ArrayList<Integer> result = new ArrayList<>();

        for (int num : numbers) {
            result.add(Math.abs(num));
        }

        return result;
    }
}

