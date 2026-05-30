package hw4;

import java.util.Iterator;
import java.util.Vector;



//

//

public class LinkedStack <E> implements StackInterface<E> {

	private Node<E> bottom;
	private Node<E> top;
	private int numElements;
	public LinkedStack() {
		this.bottom= null;
		this.top = null;
		this.numElements = 0;
	}
	public LinkedStack(int s) {
		this.numElements = 0;
		this.bottom = null;
		this.top = null;

	}
	@Override
	public Iterator<E> iterator() {
		Vector<E> vec = new Vector<E>(this.numElements);
		int count= this.numElements-1;
		int curr=this.numElements;
		Node<E> currentNode = this.bottom;
		while(curr > 0) {
			vec.add((E) currentNode);
			currentNode=currentNode.getNext();
			curr--;
		}
		//vec.add((E)currentNode);
		ElementIterator<E> iterator =new ElementIterator<E>(vec);
		return iterator;
	}

	@Override
	public boolean isEmpty() {
		return(this.numElements==0);
	}

	@Override
	public int size() {
		// TODO Auto-generated method stub
		return this.numElements;
	}

	@Override
	public StackInterface<E> copy() {
		StackInterface<E> copy = new LinkedStack<E>(this.numElements);
		if (this.isEmpty()) {
			return copy;
		}
		LinkedStack<E> node = new LinkedStack<E>();
		Node<E> currentNode = this.bottom;
		
		int curr = 0;
		while (curr < this.numElements) {
			
			copy.push(currentNode.getElement());
			currentNode=currentNode.getNext();


			curr++;
		}

		return copy;

	}

	@Override
	public void push(E e) throws IllegalStateException, NullPointerException {
		if(e ==null) {
			throw new NullPointerException("");
		}
		
		Node<E> newNode = new Node<E>(e);
		
		if(this.isEmpty()) {
			this.bottom=newNode;
			this.top=newNode;
			this.numElements++;
		}else {
			this.top.setNext((Node<E>) e);
			((Node<E>) e).setPrevious(top);
			this.top=(Node<E>) e;
			this.numElements++;
		}
		//this.numElements++;

	}

	@Override
	public E peek() {
		if(this.numElements==0) {
			return null;
		}
		else {
			return this.top.getElement();
		}
	}

	@Override
	public E pop() {
		
		//E temp = this.top.getElement();
		if(this.numElements==0) {
			return null;
		}
		E temp = this.top.getElement();
		
		if(this.numElements==1) {
			this.clear();
			
		}
		
		//else {
			//E temp = this.top.getElement();
			this.top=this.top.getPrevious();
			this.top.setNext(null);
			this.numElements--;
			//return temp;
		//	
		//}
		return temp;
	}

	@Override
	public void clear() {
		this.bottom=null;
		this.top=null;
		this.numElements=0;

	}

}
