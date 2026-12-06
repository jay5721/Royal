

class pythonlanguage {
    String creator;
    int releaseYear;
    String features;

    // Constructor
    public pythonlanguage(String creator, int releaseYear, String features) {
        this.creator = creator;
        this.releaseYear = releaseYear;
        this.features = features;
    }

    // Method to display details
    public void displayInfo() {
        System.out.println("Python Language Details:");
        System.out.println("Creator: " + creator);
        System.out.println("Release Year: " + releaseYear);
        System.out.println("Key Features: " + features);
    }

    // Main method to test
    public static void main(String[] args) {
        pythonlanguage py = new pythonlanguage("Guido van Rossum", 1991,
                "Simple syntax, interpreted, object-oriented, versatile");

        py.displayInfo();
    }
}
