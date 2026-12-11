
class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        if (head==null||head.next==null)
            return head;
        ListNode prev=head;
        ListNode temp=head.next;
        while (temp!=null) {
            if (prev.val==temp.val) {
                while (temp!=null&&temp.val==prev.val) {
                    temp=temp.next;
                }
                prev.next=temp;
            }
            else {
                prev=temp;
                temp=temp.next;
            }
        }
        return head;
    }
}
