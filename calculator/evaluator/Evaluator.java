package evaluator;

import operators.Operator;

import java.util.Stack;
import java.util.StringTokenizer;

public class Evaluator {

    private final Stack<Operand> operandStack;
    private final Stack<Operator> operatorStack;

    public Evaluator() {
        operandStack = new Stack<>();
        operatorStack = new Stack<>();
    }

    public int evaluateExpression(String expression) throws InvalidTokenException {
        String expressionToken;
        StringTokenizer expressionTokenizer;
        String delimiters = " +/*-^()";

        // 3 arguments tells the tokenizer to return delimiters as tokens
        expressionTokenizer = new StringTokenizer(expression, delimiters, true);

        while (expressionTokenizer.hasMoreTokens()) {
            // filter out spaces
            if (!(expressionToken = expressionTokenizer.nextToken()).equals(" ")) {
                // check if token is an operand
                if (Operand.check(expressionToken)) {
                    operandStack.push(new Operand(expressionToken));
                } else {
                    if (!Operator.check(expressionToken) && !expressionToken.equals(")")) {
                        throw new InvalidTokenException(expressionToken);
                    }

                    // Attempt to retrieve an operator object from the current token
                    Operator newOperator = Operator.getOperator(expressionToken);

                    // If the token is a left parenthesis, push it to the operator stack
                    if (newOperator instanceof LeftParenthesisOperator) {
                        operatorStack.push(newOperator);

                        // If the token is a right parenthesis, process operators until matching '(' is found
                    } else if (expressionToken.equals(")")) {
                        while (!operatorStack.isEmpty() && !(operatorStack.peek() instanceof LeftParenthesisOperator)) {
                            Operator operatorFromStack = operatorStack.pop();
                            Operand operandTwo = operandStack.pop();
                            Operand operandOne = operandStack.pop();
                            Operand result = operatorFromStack.execute(operandOne, operandTwo);
                            operandStack.push(result);
                        }

                        // Discard the matching '(' if found, else throw error for mismatched parentheses
                        if (!operatorStack.isEmpty() && operatorStack.peek() instanceof LeftParenthesisOperator) {
                            operatorStack.pop();
                        } else {
                            throw new InvalidTokenException("Mismatched parentheses");
                        }

                        // For regular operators process based on precedence
                    } else {
                        while (!operatorStack.isEmpty()
                                && !(operatorStack.peek() instanceof LeftParenthesisOperator)
                                && operatorStack.peek().priority() >= newOperator.priority()) {
                            Operator operatorFromStack = operatorStack.pop();
                            Operand operandTwo = operandStack.pop();
                            Operand operandOne = operandStack.pop();
                            Operand result = operatorFromStack.execute(operandOne, operandTwo);
                            operandStack.push(result);
                        }

                        // push the current operator onto the operator stack
                        operatorStack.push(newOperator);
                    }
                }
            }
        }

        // After processing all token, apply remaining operators in the stack
        while (!operatorStack.isEmpty()) {
            Operator operatorFromStack = operatorStack.pop();
            Operand operandTwo = operandStack.pop();
            Operand operandOne = operandStack.pop();
            Operand result = operatorFromStack.execute(operandOne, operandTwo);
            operandStack.push(result);

        }
        /*
         * once no more tokens need to be scanned from StringTokenizer,
         * we need to evaluate the remaining sub-expressions.
         */
        return operandStack.pop().getValue();
    }

    public static void main(String[] args) throws InvalidTokenException {

        if (args.length == 1) {
            Evaluator e = new Evaluator();
            System.out.println(e.evaluateExpression(args[0]));

        } else {
            System.out.println("Invalid arguments or No expression given");
        }
    }
}
