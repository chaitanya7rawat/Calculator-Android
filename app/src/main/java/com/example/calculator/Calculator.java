package com.example.calculator;

import java.util.ArrayList;
import java.util.List;

public class Calculator {
    private List<String> valuesList;
    private List<String> historyList;
    private boolean isAdvanceMode;

    public Calculator() {
        valuesList = new ArrayList<>();
        historyList = new ArrayList<>();
        isAdvanceMode = false;
    }

    public void push(String value) {
        valuesList.add(value);
    }


    public int calculate() {
        if (valuesList.isEmpty()) {
            return 0;
        }

        int result = Integer.parseInt(valuesList.get(0));

        for (int i = 1; i < valuesList.size(); i += 2) {
            if (i + 1 < valuesList.size()) {
                String operator = valuesList.get(i);
                int operand = Integer.parseInt(valuesList.get(i + 1));

                switch (operator) {
                    case "+":
                        result += operand;
                        break;
                    case "-":
                        result -= operand;
                        break;
                    case "*":
                        result *= operand;
                        break;
                    case "/":
                        if (operand != 0) {
                            result /= operand;
                        }
                        break;
                }
            }
        }

        return result;
    }

    public void clear() {
        valuesList.clear();
    }

    public void toggleMode() {
        isAdvanceMode = !isAdvanceMode;
    }

    public boolean isAdvanceMode() {
        return isAdvanceMode;
    }

    public void addToHistory(String operation) {
        historyList.add(operation);
    }

    public String getHistoryText() {
        StringBuilder sb = new StringBuilder();
        for (String item : historyList) {
            sb.append(item).append("\n");
        }
        return sb.toString();
    }

    public void clearHistory() {
        historyList.clear();
    }

    public String getCurrentExpression() {
        StringBuilder sb = new StringBuilder();
        for (String value : valuesList) {
            sb.append(value).append(" ");
        }
        return sb.toString().trim();
    }
}