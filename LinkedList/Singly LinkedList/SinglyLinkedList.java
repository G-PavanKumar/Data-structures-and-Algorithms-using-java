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
	
	public void insertFirst(int ele) {
		Node node=new Node(ele);
		if(head==null) {
			head=tail=node;
		}else {
			node.next=head;
			head=node;
		}
		size++;
	}
	
	public void insertAt(int pos,int ele) {
		if(pos<1 || pos>size) {
			System.out.println("Invalid position");
		}
		else if(pos==1) {
			insertFirst(ele);
		}
		else {
			Node node=new Node(ele);
			int c=1;
			Node temp=head;
			while(c<pos-1) {
				c++;
				temp=temp.next;
			}
			node.next=temp.next;
			temp.next=node;
			size++;
		}
	}
	
	public void deleteFirst() {
		if(head==null) {
			System.out.println("List is Empty");
		}
		else if(head==tail) {
			head=tail=null;
			size--;
		}else {
			head=head.next;
			size--;
		}
	}
	
	public void deleteLast() {
		if(head==null) {
			System.out.println("List is Empty");
		}
		else if(head==tail) {
			head=tail=null;
			size--;
		}else {
			Node temp=head;
			while(temp.next!=tail) {
				temp=temp.next;
			}
			tail=temp;
			tail.next=null;
			size--;
		}
	}
	
	public void deleteAt(int pos) {
		if(pos<1 || pos>size) {
			System.out.println("Invalid position");
		}else if(pos==1) {
			deleteFirst();
		}
		else if(pos==size) {
			deleteLast();
		}
		else {
			int c=1;
			Node temp=head;
			while(c<pos-1) {
				c++;
				temp=temp.next;
			}
			temp.next=temp.next.next;
			size--;
		}
	}

	public void deleteEle(int ele) {
		if(head==null) {
			System.out.println("List is Empty");
		}
		else {
			Node temp=head;
			boolean flag=false;
			while(temp.next!=tail) {
				if(temp.next.data==ele) {
					temp.next=temp.next.next;
					size--;
					flag=true;
					continue;
				}
				temp=temp.next;
			}
			if(head.data==ele) {
				deleteFirst();flag=true;
			}
			if(tail.data==ele) {
				deleteLast();flag=true;
			}
			if(!flag) {
				System.out.println(ele+" is not present in List");
			}
		}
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
