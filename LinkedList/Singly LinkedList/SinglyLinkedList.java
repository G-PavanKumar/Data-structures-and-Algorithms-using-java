package singly_list;

public class SinglyLinkedList {
	Node head;
	Node tail;
	int size;
	
	public void insert(int ele) {
		Node node=new Node(ele);
		if(head==null) {
			head=node;
			tail=node;
		}else {
			tail.next=node;
			tail=node;
		}
		size++;
	}
	public void display() {
		if(head==null) {
			System.out.println("List is empty");
		}else {
			Node temp=head;
			while(temp!=null) {
				System.out.print(temp.data+" ");
				temp=temp.next;
			}
			System.out.println();
		}
	}
}
