
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
     ListNode temp=l1;
     ListNode t=l2;
     //int sum=0,sum2=0;
     ListNode head=null;
     ListNode tp=null;
     int carry=0;
     while(temp!=null || t!=null)
     {
         int sum=carry;
        if(temp!=null)
        {
          sum+=temp.val;
          temp=temp.next;
        }
        if(t!=null)
        {
            sum+=t.val;
            t=t.next;
        }
        carry=sum/10;
        int digit=sum%10;
        ListNode node=new ListNode(digit);
        if(head==null)
        {
          head=node;
          tp=head;
        }
        else
        {
            tp.next=node;
            tp=tp.next;
        }
        if (carry > 0) {
            tp.next = new ListNode(carry);
        }
     }
     return head;
    }
}