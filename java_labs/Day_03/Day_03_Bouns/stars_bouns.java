

 class TrianglePrinterBouns {
    public static void main(String[] args) {
        
        if (args.length != 1) {
            System.out.println("please enter a valid number");
            System.out.println("Example: java TrianglePrinterBouns 4");
            return;
        }
        int length = 0;
       
        try {
             length = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("You must enter a valid number ");
            return;
        }

      for (int i = 1; i <= length; i++) {
            String leftStars   = "*".repeat(i);                
            String leftSpaces  = " ".repeat(length - i);
            String between     = "           ";
            String rightSpaces = " ".repeat(length - i);        
            String rightStars  = "*".repeat(2 * i - 1);

            System.out.println(leftStars + leftSpaces + between + rightSpaces + rightStars);
                         }
		
      
         }
    }
       

