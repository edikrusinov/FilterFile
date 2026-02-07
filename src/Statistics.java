import java.util.ArrayList;
import java.util.List;

public class Statistics {
    ArrayList<String> strings;
    ArrayList<Integer> integers;
    ArrayList<Double> doubles;
    String summaryStatistics;
    String fullStatistics;
    int count = 0;
    int max;
    int min;
    double minD;
    double maxD;


    public Statistics(ArrayList<String> strings,
                      ArrayList<Integer> integers,
                      ArrayList<Double> doubles,
                      String summaryStatistics,
                      String fullStatistics) {
        this.strings = strings;
        this.integers = integers;
        this.doubles = doubles;
        this.summaryStatistics = summaryStatistics;
        this.fullStatistics = fullStatistics;
    }

    public List<String> getOutStatistics() {
        List<String> result = new ArrayList<>();
        stringStats(result);
        integerStats(result);
        doubleStats(result);
        return result;
    }

    private void stringStats(List<String> result) {
        boolean isFull = "-f".equals(fullStatistics);
        boolean isSummary  = "-s".equals(summaryStatistics);

        if (!strings.isEmpty()) {
            min = strings.get(0).length();
            max = strings.get(0).length();
            for (int i = 0; i < strings.size(); i++) {
                if (isFull) {
                    count++;
                    if (max < strings.get(i).length()) {max = strings.get(i).length();}
                    if (min > strings.get(i).length()) {min = strings.get(i).length();}
                } else if (isSummary) {count++;}
            }
            if (isFull) {
                result.add("Количество элементов файла String: " + count);
                result.add("Самая короткая строка: " + min);
                result.add("Самая длинная строка: " + max);
            } else if (isSummary) {
                result.add("Количество элементов файла String: " + count);

            }
        }
    }


        private void integerStats(List<String> result) {
            boolean isFull = "-f".equals(fullStatistics);
            boolean isSummary  = "-s".equals(summaryStatistics);
            if (!integers.isEmpty()) {
                max = integers.get(0);
                min = integers.get(0);
                count = 0;
                int sum = 0;
                int arithmeticMean = 0;
                for (int i = 0; i < integers.size(); i++) {
                    if (isFull) {
                        if (min > integers.get(i)) {min = integers.get(i);}
                        if (max < integers.get(i)) {max = integers.get(i);}
                        count++;
                        sum += integers.get(i);
                        arithmeticMean = sum / count;
                    } else if (isSummary) {count++;}

                }
                if (isFull) {
                    result.add("Количество элементов файла Integer: " + count);
                    result.add("Самое маленькое число: " + min);
                    result.add("Самое большое число: " + max);
                    result.add("Сумма всех чисел: " + sum);
                    result.add("Средне арифметическое значение всех чисел: " + arithmeticMean);
                } else if (isSummary) {
                    result.add("Количество элементов файла Integer: " + count);

                }
            }
        }

    private void doubleStats(List<String> result) {
        boolean isFull = "-f".equals(fullStatistics);
        boolean isSummary  = "-s".equals(summaryStatistics);
        if (!doubles.isEmpty()){
            maxD = doubles.get(0);
            minD = doubles.get(0);
            count = 0;
            double sum = 0;
            double arithmeticMean = 0;
            for (int i = 0; i < doubles.size(); i++) {
                if (isFull) {
                    if (minD > doubles.get(i)){minD = doubles.get(i);}
                    if (maxD < doubles.get(i)){maxD = doubles.get(i);}
                    count++;
                    sum += doubles.get(i);
                    arithmeticMean = sum / count;
                } else if (isSummary) {count++;}

            }
            if (isFull){
                result.add("Количество элементов файла Double: " + count);
                result.add("Самое маленькое число: " + minD);
                result.add("Самое большое число: " + maxD);
                result.add("Сумма всех чисел: " + sum);
                result.add("Средне арифметическое значение всех чисел: " + arithmeticMean);
            } else if (isSummary) {
                result.add("Количество элементов файла Double: " + count);

            }
        }

    }


}