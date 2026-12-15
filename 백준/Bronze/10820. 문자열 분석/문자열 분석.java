import java.util.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while(sc.hasNextLine()){
            String line = sc.nextLine();
            int lowerCount = 0;
            int upperCount = 0;
            int digitCount = 0;
            int spaceCount = 0;

            for(int i=0; i<line.length(); i++){
                char ch = line.charAt(i);
                if('a'<= ch && ch <= 'z')
                    lowerCount++;
                else if('A'<= ch && ch <= 'Z')
                    upperCount++;
                else if('0'<= ch && ch <= '9')
                    digitCount++;
                else if (ch == ' ') 
                    spaceCount++;               
            }
            System.out.println(lowerCount + " " + upperCount + " " + digitCount + " " + spaceCount); 
        }
    }
}