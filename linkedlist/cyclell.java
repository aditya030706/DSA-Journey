// Node is defined as:
// class Node{
//     int val;
//     Node next;
//     Node(int x){
//     	val = x; next = null;
//     }
// }
class Solution{
    static int solve(Node root){
        
        if(root==null || root.next==null || root.next.next==null){
            return 0;
            
            
        }
        Node previous=root;
        Node current=root.next;
        
        int count=0;
     
        
        while(current.next != null){
               Node next=current.next;
               
            if(current.val>previous.val && current.val>next.val){
                count++;
            } 
            
             else if(current.val<previous.val && current.val<next.val){
                count++;
            } 
            
            previous=current;
            current=next;
        }
        
        
        return count;
        
    
    }
}
