package hw4;

import java.util.Iterator;
import java.util.Vector;

public class ArrayBasedStack<E> implements StackInterface<E> {
private final int ARRCAPACITY=10000;
private Object [] arr;
private int numElements;
public ArrayBasedStack() {
	this.arr= new Object[ARRCAPACITY];
	this.numElements=0;
	}
public ArrayBasedStack(int s){
    this.numElements=0;
	this.arr=new Object[s];

}


	@Override
	public Iterator<E> iterator() {
		Vector<E> vec = new Vector<E>(this.numElements);
		int count= this.numElements-1;
		for(int i=count; i >=0;i--) {
			vec.add((E) this.arr[i]);
		}
		ElementIterator<E> iterator =new ElementIterator<E>(vec);
		return iterator;
	}

	@Override
	public boolean isEmpty() {
		// TODO Auto-generated method stub
		return (this.numElements==0);
	}

	@Override
	public int size() {
		// TODO Auto-generated method stub
		return this.numElements;
	}

	@Override
	public StackInterface<E> copy() {
		StackInterface<E> copy = new ArrayBasedStack<E>(this.arr.length);
		 if(this.numElements==0){
	            return copy;
	        }
			for(int i=0; i < this.numElements;i++) {
				
			
			
			copy.push((E)arr[i]);
			}
			return copy;
	}

	@Override
	public void push(E e) throws IllegalStateException, NullPointerException {
		if(e==null) {
			throw new NullPointerException("");
		}else if(this.numElements==arr.length) {
			throw new IllegalStateException("");
		}else {
			//this.numElements;
			this.arr[this.numElements]=e;
			this.numElements++;
		}
		
	}

	@Override
	public E peek() {
		if(this.numElements==0) {
			return null;
		}else {
			return (E) this.arr[this.numElements-1];
		}
	}

	@Override
	public E pop() {
		if(this.numElements==0) {
			return null;
		}else {
			E removed= (E) this.arr[this.numElements-1];
			this.numElements--;
			return removed;
		}
	}

	@Override
	public void clear() {
		this.arr= new Object[ARRCAPACITY];
		this.numElements=0;
		
		
	}

}
