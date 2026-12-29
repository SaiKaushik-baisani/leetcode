/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode oddEvenList(ListNode head) {

        ListNode oddHead = null;
        ListNode evenHead = null;
        ListNode oddTail = null;
        ListNode evenTail = null;
        int yo = 0;

        ListNode temp = head;
        while(temp != null){
            if(yo % 2 == 1){
                if(oddHead == null){
                    oddHead = temp;
                    oddTail = temp;
                    yo++;
                }
                else{
                    oddTail.next = temp;
                    oddTail = oddTail.next;
                    yo++;

                }
            }
            else{
                if(evenHead == null){
                    evenHead = temp;
                    evenTail = temp;
                    yo++;
                }
                else{
                    evenTail.next = temp;
                    evenTail = evenTail.next;
                    yo++;
                }
            }
            temp = temp.next;
        }

        if(oddHead == null){
            return evenHead;
        }
        else if(evenHead == null){
            return oddHead;
        }
        else{
            evenTail.next = oddHead;
            oddTail.next = null;
            return evenHead;
        }
        
    }
}