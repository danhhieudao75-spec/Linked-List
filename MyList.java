public class MyList {
    Node head, tail;

    public MyList() {
        head = tail = null;
    }

    // Kiểm tra list rỗng
    public boolean isEmpty() {
        return head == null;
    }

    // Thêm Student vào cuối danh sách
    public void add(Student x) {
        Node q = new Node(x);
        if (isEmpty()) {
            head = tail = q;
        } else {
            tail.next = q;
            tail = q;
        }
    }

    // Duyệt danh sách
    public void traverse() {
        Node p = head;
        while (p != null) {
            System.out.println(p.info);
            p = p.next;
        }
    }

    // Xóa phần tử đầu
    public void deleteFirst() {
        if (isEmpty()) {
            System.out.println("List rỗng, ko có gì để xóa");
            return;
        }
        if (head != tail) {
            head = head.next;
        } else {
            head = tail = null;
        }
    }

    // Xóa phần tử cuối
    public void deleteLast() {
        if (isEmpty()) {
            System.out.println("List rỗng, ko có gì để xóa");
            return;
        }

        if (head == tail) {
            head = tail = null;






















            return;
        }

        Node prev = null;
        Node temp = head;

        while (temp.next != null) {
            prev = temp;
            temp = temp.next;
        }

        prev.next = null;
        tail = prev;
    }
}