import java.util.ArrayList;

public class DataSorting {

    public static ResultLists split (ArrayList<String> input) {
        ArrayList<String> strings = new ArrayList<>();
        ArrayList<Integer> integers = new ArrayList<>();
        ArrayList<Double> doubles = new ArrayList<>();

        for (String result : input){
            if (isInteger(result)){
                integers.add(Integer.valueOf(result));
            } else if (isDouble(result)) {
                doubles.add(Double.valueOf(result));
            } else strings.add(result);
        }
        return new ResultLists(strings, integers, doubles);
    }

    private static boolean isInteger(String result) {
        try {
            Integer.parseInt(result);
            return true;
        }
        catch (NumberFormatException e){
            return false;
        }
    }
    private static boolean isDouble(String result) {
            try {
                Double.parseDouble(result);
                if (isInteger(result)) {
                    return false;
                }
                return true;
            }
            catch (NumberFormatException e){
                return false;
            }
        }


}
