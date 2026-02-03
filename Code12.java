class Student {
    private String name;
    private int marks;
    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        } else {
            System.out.println("Invalid marks! Marks must be between 0 and 100.");
        }
    }
    public int getMarks() {
        return marks;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public static void main(String[] args) {

        Student s = new Student();

        s.setName("Geetha");
        s.setMarks(85);    
        System.out.println("Marks: " + s.getMarks());

        s.setMarks(120);
        System.out.println("Marks after invalid input: " + s.getMarks());
    }
}
