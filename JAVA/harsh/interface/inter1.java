class eh2{
    public static void main(String[] args) {
        int a = 10;
        int b = 0;
        
        try
        {
            if(b==0)
            {
                throw new ArithmeticException("Division by zero is not allowed as it leaads to infinity");
            }
            System.out.println(a/b);
        }
        catch(ArithmeticException e)
        {
            System.out.println(e.getMessage());
        }
    }

}