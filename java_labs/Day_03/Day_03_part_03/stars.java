   class TrianglePrinter {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("please enter a valid number");
            System.out.println("Example: java TrianglePrinter 4");
            return;
        }

        int length = 0;
        try {
            length = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("You must enter a valid number ");
            return;
        }

        for (int i = 0; i < length; i++) {
            int totalCols = length + i + length; 

            for (int j = 0; j < totalCols; j++) {

                // first triangle
                if (j < length) {
                    if (j < i + 1) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                       System.out.print("   "); 
                // second triangle
                } else {
                    int col = j - length; 
                    if (col < length - i - 1) {
                        System.out.print(" "); 
                    } else if ((col - (length - i - 1)) % 2 == 0) {
                        System.out.print("*"); 
                    } else {
                        System.out.print(" "); 
                           }
          }
        }
            System.out.println();
        }
      }
      }
