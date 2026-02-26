public class Student {
    int ID;
    String Name;
    double Mark;

    public Student(int ID, String Name, double Mark) {
        this.ID = ID;
        this.Name = Name;
        this.Mark = Mark;
    }

    public String getRank(double marks) {
        if (marks < 5.0) return "Fail";
        else if (marks < 6.5) return "Medium";
        else if (marks < 7.5) return "Good";
        else if (marks < 9.0) return "Very Good";
        else return "Excellent";
    }

    @Override
    public String toString() {
        return "ID=" + ID + ", Name=" + Name +
                ", Mark=" + Mark + ", Rank=" + getRank(Mark);
    }
}