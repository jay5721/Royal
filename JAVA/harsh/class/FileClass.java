import java.io.File;
import java.io.IOException;

class fileclass
{
    public static void main(String[] args) {
        
        try
        {
            // * file object - may or may not create the file 
            File f1 = new File("demo.txt");
            
            // * returns true or false
            boolean ans = f1.createNewFile();
            if(ans)
            {
                System.out.println("File Created Successfully...");
            }
            else 
            {
                System.out.println("File Already Exists (createNewFile())");
            }

            // * check if file exists
            boolean fileExists = f1.exists();
            if(fileExists)
            {
                System.out.println("File Already Exists (exist())");
            }
            else{
                System.out.println("File does not exists");
            }

            // * meta data -- information of file 
            System.out.println("File Name : " + f1.getName());
            System.out.println("File path : " + f1.getAbsolutePath());
            System.out.println("File length : " + f1.length());
            System.out.println("Can Read : " + f1.canRead());
            System.out.println("Can Write : " + f1.canWrite());


            if(f1.delete())
            {
                System.out.println("File deleted successfully...");
            }
        }catch(IOException e)
        {
            System.out.println(e.getMessage());
        }
        


    }
}