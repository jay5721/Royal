import java.io.FileReader;
import java.io.IOException;

class FileReadDemo {
    public static void main(String[] args) {
        try (FileReader fr = new FileReader("student.txt")) {
            // * opens file in read mode 

            System.out.println("File Ready : " + fr.ready());
            
            // * single character
            // System.out.println((char)fr.read());
            
            // * all data of file
            // int ch;
            // while(( ch = fr.read()) != -1)
            // {
            //     System.out.print((char)ch);
            // }
            
            // * character array
            char [] str = new char[50];
            // fr.read(str);
            // System.out.println(str);
            
            fr.read(str, 5, 15);
            System.out.println(str);
            System.out.println("File Ready : " + fr.ready());

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
