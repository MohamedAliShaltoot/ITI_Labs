
  class Main{

  public static void main(String [] args ){
	
/*
args[0]
args[1]
args[2]
*/

  if (args.length!= 3) {
            System.out.println("You should enter 3 inputs [ operand1 ,operator,operand2] ");
            return;
            }

  String operand1 =args[0];
  String operator =args[1];
  String operand2 =args[2];
  int  num1;
  int  num2;
 //try {
            num1 = Integer.parseInt(operand1);
            num2 = Integer.parseInt(operand2);
     //}
	// catch (NumberFormatException e) {
		 
            System.out.println(" Two numbers must be(integers)");
           // return;
                                     // }
									 
  if (operator.length()!= 1 || "+-x/%".indexOf(operator) == -1) {
            System.out.println("operator is not valid use from these operators ----> + - x / %");
            return;
   }
 char ch = operator.charAt(0);

 switch(ch){
	
	 case '+' : System.out.println(num1 + " + " + num2 + " = " + (num1 + num2));
	 break;
	 
	 case '-' :  System.out.println(num1 + " - " + num2 + " = " + (num1 - num2));
	 break;
	 
	 case '/' : if (num2 == 0) {
                    System.out.println(" Can't divide on zero ");
     } else {
                    System.out.println(num1 + " / " + num2 + " = " + (num1 / num2));
       }
	 break;
	 
	 case 'x' :  System.out.println(num1 + " x " + num2 + " = " + (num1 * num2));
	 break;
	 
	 case '%' :  System.out.println(num1 + " % " + num2 + " = " + (num1 % num2));
	 break;
	 
	
	 
     }



     }

      }
