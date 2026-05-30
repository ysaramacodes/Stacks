package hw4;

import java.util.Iterator;
import java.util.Vector;

public class ElementIterator<E> implements Iterator<E>{
//allows to cycle through a list.
	
	
	private Vector<E> stack;
	private int count;
	
//	public ElementIterator() {
//		
//	}
	@Override
	public boolean hasNext() {
	
	
		return (count<this.stack.size());
	}

	@Override
	public E next() {
		E nextElement =stack.get(count);
		count++;
		return nextElement;
	}

	public ElementIterator(Vector<E> elements) {
		this.stack=elements;
		this.count=0;
	}
	


}
