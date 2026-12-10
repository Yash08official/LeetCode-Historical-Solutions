
import java.util.*;

class Solution {

    public List<String> basicCalculatorIV(
        String expression,
        String[] evalvars,
        int[] evalints
    ) {
        Map<String, Integer> values = new HashMap<>();

        for (int i = 0; i < evalvars.length; i++) {
            values.put(evalvars[i], evalints[i]);
        }

        List<String> tokens = tokenize(expression);

        int[] index = {0};

        Map<String, Integer> result =
            parseExpression(tokens, index, values);

        List<String> answer = new ArrayList<>();

        List<String> terms = new ArrayList<>(result.keySet());

        terms.sort((a, b) -> {
            int countA = a.isEmpty() ? 0 : a.split("\\*").length;
            int countB = b.isEmpty() ? 0 : b.split("\\*").length;

            if (countA != countB) {
                return countB - countA;
            }

            return a.compareTo(b);
        });

        for (String term : terms) {
            int coefficient = result.get(term);

            if (coefficient == 0) continue;

            answer.add(
                coefficient + (term.isEmpty() ? "" : "*" + term)
            );
        }

        return answer;
    }

    private List<String> tokenize(String expression) {
        List<String> tokens = new ArrayList<>();

        int i = 0;

        while (i < expression.length()) {
            char ch = expression.charAt(i);

            if (ch == ' ') {
                i++;
            } else if (Character.isDigit(ch)) {
                int j = i;

                while (j < expression.length() &&
                       Character.isDigit(expression.charAt(j))) {
                    j++;
                }

                tokens.add(expression.substring(i, j));
                i = j;

            } else if (Character.isLetter(ch)) {
                int j = i;

                while (j < expression.length() &&
                       Character.isLetter(expression.charAt(j))) {
                    j++;
                }

                tokens.add(expression.substring(i, j));
                i = j;

            } else {
                tokens.add(String.valueOf(ch));
                i++;
            }
        }

        return tokens;
    }

    private Map<String, Integer> parseExpression(
        List<String> tokens,
        int[] index,
        Map<String, Integer> values
    ) {
        Map<String, Integer> result =
            parseTerm(tokens, index, values);

        while (index[0] < tokens.size()) {
            String operator = tokens.get(index[0]);

            if (operator.equals(")")) break;

            index[0]++;

            Map<String, Integer> next =
                parseTerm(tokens, index, values);

            result = add(result, next,
                         operator.equals("+") ? 1 : -1);
        }

        return result;
    }

    private Map<String, Integer> parseTerm(
        List<String> tokens,
        int[] index,
        Map<String, Integer> values
    ) {
        Map<String, Integer> result =
            parseFactor(tokens, index, values);

        while (index[0] < tokens.size() &&
               tokens.get(index[0]).equals("*")) {

            index[0]++;

            Map<String, Integer> next =
                parseFactor(tokens, index, values);

            result = multiply(result, next);
        }

        return result;
    }

    private Map<String, Integer> parseFactor(
        List<String> tokens,
        int[] index,
        Map<String, Integer> values
    ) {
        String token = tokens.get(index[0]++);

        if (token.equals("(")) {
            Map<String, Integer> result =
                parseExpression(tokens, index, values);

            index[0]++; // Skip closing parenthesis

            return result;
        }

        if (Character.isDigit(token.charAt(0))) {
            return constant(Integer.parseInt(token));
        }

        if (values.containsKey(token)) {
            return constant(values.get(token));
        }

        Map<String, Integer> result = new HashMap<>();
        result.put(token, 1);

        return result;
    }

    private Map<String, Integer> constant(int value) {
        Map<String, Integer> result = new HashMap<>();
        result.put("", value);
        return result;
    }

    private Map<String, Integer> add(
        Map<String, Integer> a,
        Map<String, Integer> b,
        int sign
    ) {
        Map<String, Integer> result = new HashMap<>(a);

        for (String key : b.keySet()) {
            result.put(
                key,
                result.getOrDefault(key, 0) +
                sign * b.get(key)
            );
        }

        return result;
    }

    private Map<String, Integer> multiply(
        Map<String, Integer> a,
        Map<String, Integer> b
    ) {
        Map<String, Integer> result = new HashMap<>();

        for (String termA : a.keySet()) {
            for (String termB : b.keySet()) {

                List<String> variables = new ArrayList<>();

                if (!termA.isEmpty()) {
                    variables.addAll(Arrays.asList(termA.split("\\*")));
                }

                if (!termB.isEmpty()) {
                    variables.addAll(Arrays.asList(termB.split("\\*")));
                }

                Collections.sort(variables);

                String term = String.join("*", variables);

                int coefficient =
                    a.get(termA) * b.get(termB);

                result.put(
                    term,
                    result.getOrDefault(term, 0) + coefficient
                );
            }
        }

        return result;
    }
}
