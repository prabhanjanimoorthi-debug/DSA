class Solution {
    public ListNode removeElements(ListNode head, int val) {
        while (head!=null&&head.val==val) {
            head=head.next;
        }
        if (head==null) {
            return head;
        }
        ListNode prev=head;
        ListNode temp=head.next;
        while (temp!=null) {
            if (temp.val==val) {
                prev.next=prev.next.next;
                temp=temp.next;
            }
            else {
                prev=temp;
                temp=temp.next;
            }
        }
        return head;
    }
}