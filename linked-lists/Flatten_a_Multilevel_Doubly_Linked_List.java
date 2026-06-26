class Solution {
    public Node f(Node curr){
        Node last=curr;
        while(curr!=null){
            Node next=curr.next;
            if(curr.child!=null){
                Node childHead=curr.child;
                Node childTail=f(curr.child);
                curr.child=null;
                curr.next=childHead;
                childHead.prev=curr;
                if(next!=null){
                    childTail.next=next;
                    next.prev=childTail;
                }
                last=childTail;
            }
            else{
                last=curr;
            }
            curr=next;
        }
        return last;
    }
    public Node flatten(Node head) {
        if(head==null){
            return null;
        }
        f(head);
        return head;
    }
}