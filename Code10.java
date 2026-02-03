class College {
    String collegeName;
    String location;

    void displayDetails() {
        System.out.println("College Name: " + collegeName);
        System.out.println("Location    : " + location);
        System.out.println("-----------------------");
    }
    public static void main(String[] args) {

        College c1 = new College();
        c1.collegeName = "ABC Engineering College";
        c1.location = "Bengaluru";

      
        College c2 = new College();
        c2.collegeName = "XYZ Degree College";
        c2.location = "Mysuru";


        College c3 = new College();
        c3.collegeName = "National Science College";
        c3.location = "Hubballi";

        c1.displayDetails();
        c2.displayDetails();
        c3.displayDetails();
    }
}
