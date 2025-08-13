public class DoOp {
    public static String operate(String[] args) {
        // if args.length == 4{
            // 
        // }
        if (args.length != 3){
            return "Error";
        }

        try{
            int a = Integer.parseInt(args[0]);
            int b = Integer.parseInt(args[2]);
            if (args[1] == "+"){
                return Integer.toString(a + b);
            }else if (args[1] == "-"){
                return Integer.toString(a - b);
            }else if (args[1] == "*"){
                return Integer.toString(a * b);
            }else if (args[1] == "/"){
                return Integer.toString(a / b);
            }else if (args[1] == "%"){
                return Integer.toString(a % b);
            }else {
                return "Error";
            }
        }catch(NumberFormatException e){
            return "Error";
        }catch(ArithmeticException e){
            return "Error";
        }

    }

    // static boolean isOp(String op){
    //     String[] operators = { "+", "-", "*", "/", "%" };
    //     for (String o : operators){
    //         if (o == op){
    //             return true;
    //         }
    //     }
    //     return false;
    // }
}
