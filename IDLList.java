package Homeworks;

import java.util.ArrayList;
//Nicholas Cali
//I pledge my honor that I have abided by the Stevens Honor System

public class IDLList<E> {
	
	private static class Node<E>{
		private E data;
		private Node<E> next;
		private Node<E> prev;
		
		
		Node(E elem) {
			this.data = elem;
			next = null;
			prev= null;
		}
		
		
		public Node(E elem, Node<E> prev, Node<E> next) {
			this.data = elem;
			this.prev = prev;
			this.next = next;
		}
	
	}
	
	private Node<E> head;
	private Node<E> tail;
	private int size;
	private ArrayList<Node<E>> indices;
	
	
	public IDLList() {
		head = null;
		tail = null;
		size = 0;
		indices = new ArrayList<Node<E>>();
	}
	
	
	
	// Inserts elem so that it ends up at position index (0 = front, size = back)
	public boolean add(int index, E elem) {
		if (index < 0 || index > size) {
			throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
		}
		if (index == 0) {
			return add(elem);
		}
		if (index == size) {
			return append(elem);
		}
		// Insert between curr.prev and curr
		Node<E> curr = indices.get(index);
		Node<E> newCurr = new Node<>(elem, curr.prev, curr);
		curr.prev.next = newCurr;
		curr.prev = newCurr;
		indices.add(index, newCurr);
		size++;
		return true;
	}
	
	
	// Adds elem at the head of the list
	public boolean add(E elem) {
		if (head == null) {
			head = new Node<E>(elem);
			tail = head;
		}else {
			Node<E> current = head;
			head = new Node<E>(elem, null, current);
			current.prev = head;
		}
		indices.add(0, head); // keep the index list in sync with the nodes
		size++;
		return true;
	}
	
	
	// Adds elem at the tail of the list
	public boolean append(E elem) {
		 if (tail == null) {
			 return add(elem);
		 }
		 Node<E> current = tail;
		 tail = new Node<E>(elem, current, null); // link back to the old tail too
		 current.next = tail;
		 indices.add(tail);
		 size++;
		 return true;
	}
	
	
	public E get(int index) {
		if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
		}
		return indices.get(index).data;
	}
	
	
	public E getHead() {
		if (size == 0) {
			throw new IllegalStateException("List is empty");
		}
		return head.data;
	}
		
	
	public E getLast() {
		if (size == 0) {
			throw new IllegalStateException("List is empty");
		}
		return tail.data;
	}
	
	
	public int size() {
		return size;
	}

	
	// Removes and returns the head
	public E remove() {
		if (size == 0) {
			throw new IllegalStateException("List is empty");
		}
		return removeAt(0);
	}


	// Removes and returns the tail
	public E removeLast() {
		if (size == 0) {
			throw new IllegalStateException("List is empty");
		}
		return removeAt(size-1);
	}
	
	
	// Removes and returns the element at index
	public E removeAt(int index) {
		if (index < 0 || index >= size) {
			throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
		}
		// Jump straight to the node through the index list (the old code always
		// started from the head, so it removed the wrong node)
		Node<E> current = indices.get(index);
		if (current.prev == null) {
			head = current.next;
		} else {
			current.prev.next = current.next;
		}
		if (current.next == null) {
			tail = current.prev;
		} else {
			current.next.prev = current.prev;
		}
		current.prev = null;
		current.next = null;
		indices.remove(index);
		size--;
		return current.data;
	}
		
		
	// Removes the first occurrence of elem; returns false if it is not in the list
	public boolean remove(E elem) {
		for(int i = 0; i < size; i++) {
			E data = indices.get(i).data;
			if (data == null ? elem == null : data.equals(elem)) {
				removeAt(i);
				return true;
			}
		}
		return false;
	}
	
		
	public String toString() {
			Node<E> curr = head;
			// new StringBuilder('[') would set the capacity to 91, not add a '['
			StringBuilder s1 = new StringBuilder("[");
			while (curr != null) {
					s1.append(curr.data);
					if (curr.next != null)
						s1.append(",");
					curr = curr.next;
			}
			s1.append("]");
			return s1.toString();
	}
	
}






