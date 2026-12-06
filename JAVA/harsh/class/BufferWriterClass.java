import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

 class BufferWriterClass {
    public static void main(String[] args) {
        try {
            // BufferedWriter bw = new BufferedWriter(new FileWriter("employees.txt"));

            FileWriter fw = new FileWriter("employees.txt");
            BufferedWriter bw = new BufferedWriter(fw);

            // * write method
            char[] arr = { 'J', 'A', 'V', 'A' };
            bw.write('B'); // character
            bw.write("\nHello World"); // * string
            bw.write(arr);
            bw.write("Programming", 3, 5);
            bw.write(arr, 1, 2);


            bw.flush();
            
            bw.newLine();
            bw.write(arr, 1, 2);
            
            bw.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
