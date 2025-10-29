package lotto.parser;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NumbersParser {

    public static List<Integer> parse(String numbersInput) {
        List<String> split = splitByComma(numbersInput);
        return convertToNumbers(split);
    }

    public static List<String> splitByComma(String input) {
        return Arrays.asList(input.split(","));
    }

    public static List<Integer> convertToNumbers(List<String> tokens) {
        List<Integer> numbers = new ArrayList<>();

        for(String token : tokens) {
            numbers.add(Integer.parseInt(token));
        }

        return numbers;
    }
}
