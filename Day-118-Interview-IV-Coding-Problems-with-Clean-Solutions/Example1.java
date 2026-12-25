// Day 118 · Interview IV: Coding Problems with Clean Solutions
// Linked list problems: reverse, middle and cycle detection
// Run: java Example1.java        (or: javac Example1.java && java Example1)
public class Example1 {
    static final class Node {
        int val;
        Node next;
        Node(int v) { val = v; }
    }

    static Node build(int... vals) {
        Node dummy = new Node(0), cur = dummy;
        for (int v : vals) { cur.next = new Node(v); cur = cur.next; }
        return dummy.next;
    }

    static String show(Node h) {
        StringBuilder sb = new StringBuilder();
        for (Node n = h; n != null; n = n.next) sb.append(n.val).append(n.next != null ? " -> " : "");
        return sb.toString();
    }

    static Node reverse(Node head) {
        Node prev = null, cur = head;
        while (cur != null) { Node next = cur.next; cur.next = prev; prev = cur; cur = next; }
        return prev;
    }

    static Node middle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        return slow;
    }

    static boolean hasCycle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Node list = build(1, 2, 3, 4, 5, 6, 7);
        System.out.println("list     : " + show(list));
        System.out.println("middle   : " + middle(list).val);
        Node rev = reverse(list);
        System.out.println("reversed : " + show(rev));
        System.out.println("cycle?   : " + hasCycle(rev));
        Node c = build(1, 2, 3, 4);
        c.next.next.next.next = c.next;                 // 4 -> 2 creates a cycle
        System.out.println("after linking 4 -> 2, cycle? " + hasCycle(c));
    }
}
