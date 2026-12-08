package Homeworks;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/*
 * The original tests compared against one exact bit pattern. A Huffman tree is
 * not unique when frequencies tie, and the tie order depends on the Java
 * version's PriorityQueue, so those tests broke on a different JDK even though
 * the tree was valid. These tests check properties that hold for any valid tree.
 */
class HuffmanTreeTest {

	private static final String TEXT = "testing this string to see if it encodes";

	@Test
	void testBitsToString() {
		HuffmanTree t = new HuffmanTree(TEXT);
		Boolean[] b1 = {true, true, false};
		assertEquals("110", t.bitsToString(b1));
	}

	@Test
	void testDecodeRoundTrip() {
		HuffmanTree t = new HuffmanTree(TEXT);
		assertEquals("string", t.decode(t.encode("string")));
		assertEquals(TEXT, t.decode(t.encode(TEXT)));
	}

	@Test
	void testEncodeMatchesEfficientEncode() {
		HuffmanTree t = new HuffmanTree(TEXT);
		assertArrayEquals(t.encode(TEXT), t.efficientEncode(TEXT));
	}

	@Test
	void testEncodingIsCompressed() {
		// 8 bits per character uncompressed; Huffman must do better on this text
		HuffmanTree t = new HuffmanTree(TEXT);
		assertTrue(t.encode(TEXT).length < TEXT.length() * 8);
	}

	@Test
	void testUnknownCharacter() {
		HuffmanTree t = new HuffmanTree(TEXT);
		assertThrows(IllegalArgumentException.class, () -> t.encode("xyz"));
	}

	@Test
	void testInvalidBits() {
		HuffmanTree t = new HuffmanTree(TEXT);
		// a single bit can never reach a leaf in a tree with this many characters
		assertThrows(IllegalArgumentException.class, () -> t.decode(new Boolean[] {true}));
	}

	@Test
	void testSingleCharacter() {
		HuffmanTree t = new HuffmanTree("aaaa");
		Boolean[] bits = t.encode("aaa");
		assertEquals(3, bits.length);
		assertEquals("aaa", t.decode(bits));
	}
}
