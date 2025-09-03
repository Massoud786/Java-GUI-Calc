package operators;

import evaluator.Operand;

import java.util.HashMap;
import java.util.Map;

public abstract class Operator {


    public abstract int priority();

    public abstract Operand execute(Operand operandOne, Operand operandTwo);

    private static final Map<String, Operator> operators = new HashMap<>();

    // Static block to initialize the operator map with predefined operator instances
    static {
        operators.put("+", new AddOperator());
        operators.put("/", new DivideOperator());
        operators.put("*", new MultiplyOperator());
        operators.put("^", new PowerOperator());
        operators.put("-", new SubtractOperator());
        operators.put("(", new LeftParenthesisOperator());

    }
    public static Operator getOperator(String token) {
        return operators.get(token);
    }
    public static boolean check(String token){
        return operators.containsKey(token);
    }

}
