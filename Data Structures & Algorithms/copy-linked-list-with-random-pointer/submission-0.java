/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Node dummy = new Node(0);
        Node firstPass = dummy;
        Node first = head;
        Map<Node, Node> nodeRandMap = new HashMap<>(); // node in first and 2nd

        while (head != null) {
            var newNode = new Node(head.val);
            nodeRandMap.put(head, newNode);
            head = head.next;
            firstPass.next = newNode;
            firstPass = newNode;
        }

        Node pass = dummy.next; // 2nd pass

        while (pass != null) {
            pass.random = nodeRandMap.get(first.random);
            first = first.next;
            pass = pass.next;
        }

        return dummy.next;
    }
}
