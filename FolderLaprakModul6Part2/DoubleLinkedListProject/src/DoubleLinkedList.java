public class DoubleLinkedList {
Node head, tail;
int size = 0;
    void init() { head = null; }
        boolean isEmpty() { return size == 0; }
            int size() { return size; }
        void addFirst(Node data) {
            if (isEmpty()) {
            head = data;
            tail = data;
        } else {
            data.next = head;
            head.prev = data;
            head = data;
    }
    size++;
    }

    void addLast(Node data) {
        if (isEmpty()) {
        head = data;
        tail = data;
    } else {
        tail.next = data;
        data.prev = tail;
        tail = data;
    }
    size++;
    }
    
    void print() {
            Node current = head;
            while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    //method untuk print kebalikan
    void printKebalikan() {
        Node current = tail;
        while (current != null) {
            System.out.println(current.data);
            current = current.prev;
        }
    }

//==============================================

    //mencari node dengan nilai tertentu
    Node findByValue(Object value) {
        Node current = head;
        while (current != null) {
            if (current.data.equals(value)) {
                return current;
            }
            current = current.next;
        }
        return null; //jika tidak ditemukan
    }

    //mencari node di posisi ke-n
    Node findByIndex(int n) {
        if (n < 0 || n >= size) {
            return null; //jika indeks tidak valid
        }
        Node current = head;
        for (int i = 0; i < n; i++) {
            current = current.next;
        }
        return current;
    }

    //menghapus node di posisi index ke-n jika ditemukan
    void removeByIndex(int index) {
        if (index < 0 || index >= size) return;
        if (size == 1) { head = null; tail = null; size--; return; }
        if (index == 0) {
            head = head.next;
            head.prev = null;
        } else if (index == size - 1) {
            tail = tail.prev;
            tail.next = null;
        } else {
            Node target = findByIndex(index);
            target.prev.next = target.next;
            target.next.prev = target.prev;
        }
        size--;
    }

    //menghapus node dengan nilai tertentu jika ditemukan
    void removeByValue(Object value) {
        Node target = findByValue(value);
        if (target == null) return;
        if (target == head) {
            head = head.next;
            if (head != null) head.prev = null;
            else tail = null;
        } else if (target == tail) {
            tail = tail.prev;
            tail.next = null;
        } else {
            target.prev.next = target.next;
            target.next.prev = target.prev;
        }
        size--;
    }

    //menambahkan node di posisi index ke-n
    void tambahIndex(Node data, int n) {
        if (n <= 0) { addFirst(data); return; }
        if (n >= size) { addLast(data); return; }
        Node target = findByIndex(n);
        Node prev = target.prev;
        data.next = target;
        data.prev = prev;
        prev.next = data;
        target.prev = data;
        size++;
    }

    //menambah node setelah node dengan nilai tertentu
    void tambahSetelah(Object value, Node data) {
        Node target = findByValue(value);
        if (target == null) return;
        if (target == tail) { addLast(data); return; }
        Node next = target.next;
        data.next = next;
        data.prev = target;
        target.next = data;
        next.prev = data;
        size++;
    }

    //menambah node sebelum node dengan nilai tertentu
    void tambahSebelum(Object value, Node data) {
        Node target = findByValue(value);
        if (target == null) return;
        if (target == head) { addFirst(data); return; }
        Node prev = target.prev;
        data.next = target;
        data.prev = prev;
        prev.next = data;
        target.prev = data;
        size++;
    }


    public static void main(String[] args) {
    DoubleLinkedList list = new DoubleLinkedList();

    Node nodeA = new Node("A");
    Node nodeB = new Node("B");
    Node nodeC = new Node("C");

    //diubah menjadi addLast
    list.addLast(nodeA);
    System.out.println("head: " + list.head.data);
    System.out.println("tail: " + list.tail.data);

    list.addLast(nodeB);
    System.out.println("head: " + list.head.data);
    System.out.println("tail: " + list.tail.data);

    list.addLast(nodeC);
    System.out.println("head: " + list.head.data);
    System.out.println("tail: " + list.tail.data);

    System.out.println("Next of B: " + nodeB.next.data);
    System.out.println("Prev of B: " + nodeB.prev.data);

    list.printKebalikan();

    list.print();

    // findByValue — cari node dengan nilai "B"
    Node found = list.findByValue("B");
    if (found != null) {
        System.out.println("findByValue(B): ditemukan -> " + found.data);
    } else {
        System.out.println("findByValue(B): tidak ditemukan");
    }

    // findByIndex — cari node di posisi ke-1 (0-based = nodeB)
    Node atIndex = list.findByIndex(1);
    if (atIndex != null) {
        System.out.println("findByIndex(1): " + atIndex.data);
    }

    // removeByIndex
    list.removeByIndex(1);
    System.out.println("c. Hapus index 1   : "); list.print();

    // removeByValue
    list.removeByValue("D");
    System.out.println("d. Hapus nilai D   : "); list.print();
    
    // tambahIndex — tambah node "D" di posisi ke-1 (antara B dan C)
    list.tambahIndex(new Node("D"), 1);
    System.out.print("Setelah tambahIndex(1, D): "); list.print();

    //tambah node setelah node dengan nilai data tertentu
    list.tambahSetelah("A", new Node("E"));
    System.out.print("Setelah tambahSetelah(A, E): "); list.print();

    //tambah node sebelum node dengan nilai data tertentu
    list.tambahSebelum("C", new Node("F"));
    System.out.print("Setelah tambahSebelum(C, F): "); list.print();
    }
}
