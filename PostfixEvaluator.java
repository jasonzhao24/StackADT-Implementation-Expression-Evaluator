public class PostfixEvaluator{
    private final StackADT operandStack;
    public PostfixEvaluator(StackADT stack){
        this.operandStack = stack;
    }

    public int evaluate(String postfix){
        String currentToken = "";
        for(int i = 0; i < postfix.length(); i++){
            String current = postfix.substring(i,i+1);
            if(current.equals(" ")){
                if(!currentToken.equals("")){
                    processToken(currentToken);
                    currentToken = "";
                }
            }
            else{
                currentToken+= current;

            }
        }
        if(!currentToken.equals("")){
            processToken(currentToken);
        }
        return Integer.parseInt(operandStack.pop());

    }
    private void processToken(String token){
        if(isNumber(token)){
            operandStack.push(token);
        }
        else{
            int operand2 = Integer.parseInt(operandStack.pop());
            int operand1 = Integer.parseInt(operandStack.pop());
            int result = performOperation(operand1, operand2, token);
            operandStack.push(String.valueOf(result));
        }
    }
    private boolean isNumber(String token){
        String digits = "0123456789";
        for(int i = 0; i < token.length(); i++){
            String current = token.substring(i,i+1);
            if(digits.indexOf(current) == -1){
                return false;
            }
        }
        return true;
    }
    private int performOperation(int a, int b, String operator){
        if(operator.equals("+")){
            return a + b;
        }
        else if(operator.equals("-")){
            return a - b;
        }
        else if(operator.equals("*")){
            return a * b;
        }
        else if(operator.equals("/")){
            return a / b;
        }
        throw new IllegalArgumentException("Invalid Operator: " + operator);
    }
}