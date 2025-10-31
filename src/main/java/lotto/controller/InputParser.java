package lotto.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InputParser {

    public int parsePurchaseAmount(String purChaseAmount) {
        int ParsedAmount;

        try {
            ParsedAmount = Integer.parseInt(purChaseAmount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자가 아닌 값을 입력했습니다.");
        }

        return ParsedAmount;
    }

    public List<Integer> parseWinnerNumber(String winnerNumber) {
        List<Integer> parsedWinnerNumber = new ArrayList<>();
        List<String> temporaryParsedToString;

        temporaryParsedToString = Arrays.asList(winnerNumber.split(","));

        for (String s : temporaryParsedToString) {
            try {
                parsedWinnerNumber.add(Integer.parseInt(s));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("[ERROR] 숫자가 아닌 값을 넣었습니다");
            }
        }

        return parsedWinnerNumber;
    }

    public Integer parseBonusNumber(String bonusNumber) {
        Integer parsedBonusNumber;

        try {
            parsedBonusNumber = Integer.parseInt(bonusNumber);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자가 아닌 값을 입력했습니다");
        }

        return parsedBonusNumber;
    }
}
