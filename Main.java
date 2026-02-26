//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MyList ml = new MyList();

        ml.add(new Student(1, "An", 8.5));
        ml.add(new Student(2, "Binh", 6.8));
        ml.add(new Student(3, "Chi", 4.5));
        ml.add(new Student(4, "Dung", 9.2));

        ml.deleteFirst();

        System.out.println("DANH SÁCH SAU KHI XÓA PHẦN TỬ ĐẦU:");
        ml.traverse();
    }
}























































