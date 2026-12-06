class intern3 {
    static String signupUsername = "demo111";
    static String signupPassword = "abc@123";

    static void login(String u, String p) throws Exception {
        if (u.equals(signupUsername) && p.equals(signupPassword)) {
            System.out.println("Login Successful");
        } else {
            throw new Exception("password Entered by the user is wrong");
        }
    }

    public static void main(String[] args) {
        String loginUsername = "demo111";
        String loginPassword = "ac@123";

        try {
            login(loginUsername, loginPassword);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
