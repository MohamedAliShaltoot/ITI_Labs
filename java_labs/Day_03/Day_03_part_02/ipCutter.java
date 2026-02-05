
import java.util.StringTokenizer;

 class IPCutter {
    public static void main(String[] args) {
        if (args.length!= 1) {
            System.out.println(" Please provide a valid IP address as a single argument.");
            System.out.println("Usage: java IPCutter 163.121.12.30");
            return;
          }

        String ip = args[0];

        System.out.println("Using split():");
        useSplit(ip);

        System.out.println("\nUsing StringTokenizer:");
        useStringTokenizer(ip);

        System.out.println("\nUsing substring() and indexOf():");
        useSubstringAndIndexOf(ip);
     }

    // Method 1: Using split()
    public static void useSplit(String ip) {
        String[] parts = ip.split("\\.");
        for (String part: parts) {
            System.out.println(part);
     }
     }

    // Method 2: Using StringTokenizer
    public static void useStringTokenizer(String ip) {
        StringTokenizer tokenizer = new StringTokenizer(ip, ".");
        while (tokenizer.hasMoreTokens()) {
            System.out.println(tokenizer.nextToken());
     }
     }

    // Method 3: Using substring() and indexOf()
	
	// 1 6 3 . 1 2 1 . 1 2 . 3 0
	// 0 1 2 3 4 5 6 7 8 9 10 11 12
    public static void useSubstringAndIndexOf(String ip) {
        int start = 0;
        int dotIndex;

        while ((dotIndex = ip.indexOf('.', start))!= -1) {
            System.out.println(ip.substring(start, dotIndex));
            start = dotIndex + 1;
    }

        // Print the last part after the last dot
        System.out.println(ip.substring(start));
   }
  }

