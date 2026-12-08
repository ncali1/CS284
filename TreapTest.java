package Homeworks;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;


class TreapTest {

	@Test
	void test1() {
		Treap<Integer> t1 = new Treap<Integer>();
		assertTrue(t1.add(2, 19));
		assertTrue(t1.add(3, 98));
		assertTrue(t1.add(1, 23));
		assertTrue(t1.add(7, 54));
		assertTrue(t1.add(6, 34));
		assertTrue(t1.add(5, 45));
		assertTrue(t1.add(8, 40));
		assertTrue(t1.find(3));
		assertFalse(t1.find(45)); // 45 is a priority, not a key
		assertFalse(t1.find(37));
		assertFalse(t1.find(25));
		assertTrue(t1.delete(5));
		assertFalse(t1.find(5));
		assertFalse(t1.delete(41));
		// every other key must survive the delete
		for (int k : new int[] {1, 2, 3, 6, 7, 8}) {
			assertTrue(t1.find(k));
		}
	}
	
	@Test
	void test2() {
		Treap<Integer> t2 = new Treap<Integer>();
		assertTrue(t2.add(10, 10));
		assertTrue(t2.add(3, 20));
		assertTrue(t2.add(14, 30));
		assertTrue(t2.add(35, 40));
		assertTrue(t2.add(7, 50));
		assertTrue(t2.add(11, 80));
		assertTrue(t2.add(12, 100));
		assertTrue(t2.find(12));
		assertFalse(t2.find(100)); // 100 is a priority, not a key
		assertFalse(t2.find(47));
		assertFalse(t2.find(96));
		assertTrue(t2.delete(14));
		assertFalse(t2.delete(90));
		assertTrue(t2.find(7));
		for (int k : new int[] {10, 3, 35, 7, 11, 12}) {
			assertTrue(t2.find(k));
		}
	}

	@Test
	void testDeleteKeepsSubtrees() {
		// Deleting a node with only a right child used to drop that child
		Treap<Integer> t = new Treap<Integer>();
		t.add(5, 100);
		t.add(3, 90);
		t.add(4, 80); // right child of 3
		assertTrue(t.delete(3));
		assertTrue(t.find(4));
		assertTrue(t.find(5));
		assertFalse(t.add(4, 1)); // duplicates are rejected
	}
	
}
