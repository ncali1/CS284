package Homeworks;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class BinaryNumberTest {

	@Test
	void testToDecimal() {
		assertEquals(9, new BinaryNumber("1001").toDecimal());
		assertEquals(0, new BinaryNumber("0000").toDecimal());
	}

	@Test
	void testAddSameLength() {
		BinaryNumber a = new BinaryNumber("1001");
		a.add(new BinaryNumber("0111"));
		assertEquals("10000", a.toString());
	}

	@Test
	void testAddDifferentLengths() {
		BinaryNumber a = new BinaryNumber("1");
		BinaryNumber b = new BinaryNumber("1011");
		a.add(b);
		assertEquals(12, a.toDecimal());
		assertEquals("1011", b.toString()); // the argument is not modified

		BinaryNumber c = new BinaryNumber("1011");
		c.add(new BinaryNumber("11"));
		assertEquals(14, c.toDecimal());
	}

	@Test
	void testBitShift() {
		BinaryNumber a = new BinaryNumber("101");
		a.bitShift(-1, 2);
		assertEquals("10100", a.toString());
		a.bitShift(1, 3);
		assertEquals("10", a.toString());
		assertThrows(IllegalArgumentException.class, () -> a.bitShift(0, 1));
		assertThrows(IllegalArgumentException.class, () -> a.bitShift(1, -1));
	}

	@Test
	void testBitwise() {
		BinaryNumber a = new BinaryNumber("1100");
		BinaryNumber b = new BinaryNumber("1010");
		assertArrayEquals(new int[] {1, 1, 1, 0}, BinaryNumber.bwor(a, b));
		assertArrayEquals(new int[] {1, 0, 0, 0}, BinaryNumber.bwand(a, b));
		assertThrows(IllegalArgumentException.class, () -> BinaryNumber.bwor(a, new BinaryNumber("1")));
	}

	@Test
	void testInvalidString() {
		assertThrows(IllegalArgumentException.class, () -> new BinaryNumber("102"));
	}
}
