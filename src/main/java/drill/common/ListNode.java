package drill.common;

/** Singly linked list node used by the linked-list and heap questions. */
public class ListNode {
    public int val;
    public ListNode next;

    public ListNode(int val) { this.val = val; }
    public ListNode(int val, ListNode next) { this.val = val; this.next = next; }

    /** Builds 1 -> 2 -> 3 from of(1, 2, 3). Returns null for no values. */
    public static ListNode of(int... vals) {
        ListNode dummy = new ListNode(0), tail = dummy;
        for (int v : vals) { tail.next = new ListNode(v); tail = tail.next; }
        return dummy.next;
    }

    /** Builds a list whose last node points back to the node at index pos (pos = -1: no cycle). */
    public static ListNode withCycle(int[] vals, int pos) {
        ListNode head = of(vals);
        if (pos < 0 || head == null) return head;
        ListNode entry = nodeAt(head, pos), tail = head;
        while (tail.next != null) tail = tail.next;
        tail.next = entry;
        return head;
    }

    /** The node at 0-based index i (walks i steps). */
    public static ListNode nodeAt(ListNode head, int i) {
        ListNode n = head;
        while (i-- > 0) n = n.next;
        return n;
    }

    /** Values of an acyclic list. Fails loudly if the list is longer than 100000 (probably a cycle). */
    public static int[] toArray(ListNode head) {
        java.util.List<Integer> out = new java.util.ArrayList<>();
        for (ListNode n = head; n != null; n = n.next) {
            out.add(n.val);
            if (out.size() > 100_000) throw new IllegalStateException("list too long: did you leave a cycle?");
        }
        return out.stream().mapToInt(Integer::intValue).toArray();
    }

    @Override public String toString() { return java.util.Arrays.toString(toArray(this)); }
}
