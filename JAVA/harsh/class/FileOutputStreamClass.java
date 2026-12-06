import java.io.FileOutputStream;
import java.io.IOException;

 class FileOutputStreamClass {
    public static void main(String[] args) {
        try
        {
            // FileOutputStream fos = new FileOutputStream("products.txt", true);
            FileOutputStream fos = new FileOutputStream("products.txt");
            
            fos.write(65);
            
            byte [] arr = {65,66,67,68};
            fos.write(arr);
            fos.write(arr, 1, 2);
            
            String name = "harsh";
            fos.write(name.getBytes());
            
            fos.close();
            // FileOutputStream fos1 = new FileOutputStream("video.mp4");
            // fos1.close();
        }catch(IOException e)
        {
            System.out.println(e.getMessage());
        }
    }
}
