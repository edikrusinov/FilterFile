import javax.annotation.processing.Processor;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {
    public static void main() throws IOException {

        Scanner scanner = new Scanner(System.in);
        String summaryStatistics = "";
        String fullStatistics = "";
        String prefix = "";
        String path = "";
        String addOrDel = "";
        String input;
        String fileIn;
        ArrayList<String> list = new ArrayList<>();
        System.out.println("Добавьте, через пробел, параметры соответственно инструкции:");

        //Задаем параметры для вывода
        while (true) {
            input = scanner.nextLine();
            String[] array = input.split(" ");
            for (int i = 0; i < array.length; i++) {
                switch (array[i].toString()) {
                    case "-s" -> summaryStatistics = "-s";
                    case "-f" -> fullStatistics = "-f";
                    case "-a" -> addOrDel = "-a";
                    case "-p" -> prefix = array[i + 1].toString();
                    case "-o" -> path = array[i + 1].toString();
                }
            }

            if (!path.isEmpty() && !path.endsWith("\\")) {
                System.out.println("Путь указан не верно, возможно забыли в конце добавить: \\");
            } else break;

            //Проверка существует ли директория, если нет создает новую
            File directory = new File(path);
            if (!directory.exists()){
                directory.mkdirs();
            }

        }

        //Считываем файлы и добавляем их содержимое в список
        System.out.println("Добавьте файлы для сортировки(формат .txt):");
        while (true) {
            fileIn = scanner.nextLine();
            File file = new File(fileIn);

            if (!file.exists()) {
                System.out.println("Файл не существует");
            }
            if (!fileIn.isEmpty() && fileIn.toLowerCase().endsWith(".txt")) {
                try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        list.add(line);
                    }
                } catch (IOException e) {
                    System.out.println("Ошибка чтения файла");
                }
            } else if (!fileIn.toLowerCase().endsWith(".txt") && !fileIn.isEmpty()) {
                System.out.println("Файл должен быть формата .txt");

            } else if (fileIn.isEmpty()) break;


        }

        //Передача полученного списка
        ResultLists result = DataSorting.split(list);

        //Получение разделенных списков
        ArrayList<String> strings = result.strings;
        ArrayList<Integer> integers = result.integers;
        ArrayList<Double> doubles = result.doubles;

        //передача и получение статистики
        Statistics list1 = new Statistics(strings, integers, doubles, summaryStatistics, fullStatistics);
        List<String> stat = list1.getOutStatistics();

        //Проверка файла на наличе данных в нем и проверка добавление или перезапись
        boolean string = strings.isEmpty() ? false : true;
        boolean integer = integers.isEmpty() ? false : true;
        boolean doub = doubles.isEmpty() ? false : true;
        boolean del = addOrDel.equals("-a") ? false : true;


        //вывод
        if (del) {
            if (string) {
                Path pathSave = Paths.get(path + prefix + "string.txt");
                Files.write(pathSave, strings);
            }
            if (integer) {
                List<String> intToString = integers.stream().map(i -> i + "").collect(Collectors.toList());
                Path pathSave = Paths.get(path + prefix + "integer.txt");
                Files.write(pathSave, intToString);
            }
            if (doub) {
                List<String> doubToString = doubles.stream().map(i -> i + "").collect(Collectors.toList());
                Path pathSave = Paths.get(path + prefix + "double.txt");
                Files.write(pathSave, doubToString);
            }
        } else {
            if (string) {
                Path pathSave = Paths.get(path + prefix + "string.txt");
                Files.write(pathSave, strings, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            }
            if (integer) {
                List<String> intToString = integers.stream().map(i -> i + "").collect(Collectors.toList());
                Path pathSave = Paths.get(path + prefix + "integer.txt");
                Files.write(pathSave, intToString, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            }
            if (doub) {
                List<String> doubToString = doubles.stream().map(i -> i + "").collect(Collectors.toList());
                Path pathSave = Paths.get(path + prefix + "double.txt");
                Files.write(pathSave, doubToString, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            }
        }
        if (!stat.isEmpty()) {
            for (String out : stat)
                System.out.println(out);
        }

    }

}
