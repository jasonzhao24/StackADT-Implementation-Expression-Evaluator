public class InfixConverter{
    private final StackADT operatorStack;

    public InfixConverter(StackADT stack){
        this.operatorStack = stack;

    }

    public String toPostfix(String infix){
        String postfix = "";
        String currentToken = "";
        for(int i = 0; i < infix.length(); i++){
            String current = infix.substring(i, i+1);
            if(current.equals(" ")){
                if(!currentToken.equals("")){
                    postfix = processToken(currentToken, postfix);
                    currentToken = "";
                }
            }
            else{
                currentToken+= current;
            }
        }
        if(!currentToken.equals("")){
            postfix = processToken(currentToken, postfix);
        }
        while(!operatorStack.isEmpty()){
            postfix+= operatorStack.pop() + " ";
        }
        return postfix.trim();
    }
    private String processToken(String token, String postfix){
        if(isNumber(token)){
            return postfix + token + " ";

        }
        else if(token.equals("(")){
            operatorStack.push(token);
        }
        else if(token.equals(")")){
            while(!operatorStack.peek().equals("(")){
                postfix+= operatorStack.pop() + " ";
            }
            operatorStack.pop();
        }
        else if(isOperator(token)){
            while(!operatorStack.isEmpty() && !operatorStack.peek().equals("(") && getPrecedence(operatorStack.peek()) >= getPrecedence(token)) {
                postfix+=operatorStack.pop() + " ";
            }
            operatorStack.push(token);
        }
        return postfix;
    }
    private boolean isNumber(String token){
        String digits = "0123456789";
        boolean isNum = true;
        for(int i = 0; i < token.length(); i++){
            String current = token.substring(i,i+1);
            if(digits.indexOf(current) == -1){
                isNum = false;
                break;
            }
        }
        return isNum;
    }
    private boolean isOperator(String token){
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }
    private int getPrecedence(String operator){
        if(operator.equals("*") || operator.equals("/")){
            return 2;
        }
        else if(operator.equals("+") || operator.equals("-")){
            return 1;
        }
        return 0;
    }
}