import java.io.FileWriter;

class FileWriterClass {
    public static void main(String[] args) {
        try
        {
            // * will create a new file if file does not exist
            // * write mode 
            FileWriter fw = new FileWriter("student.txt");
            
            // *append mode
            // FileWriter fw = new FileWriter("student.txt", true);

            char [] arr = {'J','A','V','A'};
            // * write method 
            fw.write('B'); // character
            fw.write("\nHello World"); // * string
            fw.write(arr);
            fw.write("Programming",3,5);
            fw.write(arr,1,2);

            // * append
            fw.append('B');
            fw.append("Buffalo");
            fw.append("Buffalo",2,5);

            
            // * saves data immediately into file
            fw.flush();


            fw.close();
            
        }catch(Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}
