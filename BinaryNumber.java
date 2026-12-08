package Homeworks;

import java.util.Arrays;

public class BinaryNumber {

	private int data[];
	private int length;
	
	public BinaryNumber(int length) {
		this.length = length;
		this.data = new int[length];
	}
	
	public BinaryNumber(String str) {
		this.length = str.length();
		this.data = new int[str.length()];
		for (int i=0; i < str.length(); i++) {
			if (str.charAt(i) != '0' && str.charAt(i) != '1')
				throw new IllegalArgumentException("Binary strings may only contain 0 and 1: " + str);
		this.data[i] = Character.getNumericValue(str.charAt(i));
		}
	}
	
	public int getLength() {
		return this.length;
	}
	
	public int getDigit(int index) {
		if (index >= this.length || index < 0)
			throw new ArrayIndexOutOfBoundsException("The given index is out of bounds.");
		return this.data[index];
	}
	

	public int[] getInnerArray() {
		return data;
	}
	
	public int toDecimal() {
		// Integer math (shift + add) instead of Math.pow, which goes through doubles
		int num = 0;
		for (int i=0; i < length; i++) {
			num = (num << 1) + this.data[i];
		}
		return num;
		}

	public static int[] bwor(BinaryNumber bn1, BinaryNumber bn2) {
		if (bn1.length != bn2.length)
			throw new IllegalArgumentException("Binary numbers must be the same length");
		int array[] = new int[bn1.length];
		for (int i=0; i <bn1.length; i++) {
			if (bn1.data[i] == 1 || bn2.data[i] == 1)
				array[i] = 1;
			else
				array[i] = 0;
		}
		return array;
	}
		
	public static int[] bwand(BinaryNumber bn1, BinaryNumber bn2) {
		if (bn1.length != bn2.length)
			throw new IllegalArgumentException("Binary numbers must be the same length");
		int array[] = new int[bn1.length];
		for (int i=0; i <bn1.length; i++) {
			if (bn1.data[i] == 1 && bn2.data[i] == 1)
				array[i] = 1;
			else
				array[i] = 0;
		}
		return array;
	}
	
	
	// direction -1 shifts left (appends zeros, multiplies by 2^amount),
	// direction 1 shifts right (drops the lowest bits, divides by 2^amount)
	public void bitShift(int direction, int amount) {
		int array[];
		if (amount < 0) {
			throw new IllegalArgumentException("Shift amount cannot be negative");
		}
		if (direction == 1) {
			if (amount > this.length)
				throw new IllegalArgumentException("Cannot shift right by more than the number of digits");
			array = Arrays.copyOf(this.data, this.length - amount);
		} else if (direction == -1) {
			array = Arrays.copyOf(this.data, this.length + amount); // new slots are already 0
		} else {
			throw new IllegalArgumentException("Direction must be -1 (left) or 1 (right)");
		}
		this.data = array;
		this.length = this.data.length;
	}
	
	public void add(BinaryNumber aBinaryNumber) {
		int carry = 0;
		// Pad the shorter number with leading zeros. The offset is the
		// difference in lengths (the old code used the shorter length, which
		// went out of bounds), and the argument is padded in a copy so the
		// caller's BinaryNumber is not changed as a side effect.
		int other[] = aBinaryNumber.data;
		if(this.length < aBinaryNumber.length) {
			int newarray[] = new int[aBinaryNumber.length];
			int offset = aBinaryNumber.length - this.length;
			for(int i = 0; i < this.length; i++) {
				newarray[i + offset] = this.data[i];
			}
			this.data = newarray;
			this.length = this.data.length;
		}
		else if(this.length > aBinaryNumber.length) {
			other = new int[this.length];
			int offset = this.length - aBinaryNumber.length;
			for(int i = 0; i < aBinaryNumber.length; i++) {
				other[i + offset] = aBinaryNumber.data[i];
			}
		}
		for(int i = this.length - 1; i >= 0; i--) {
				int x = this.data[i] + other[i] + carry;
				if(x < 2) {
					this.data[i] = x;
					carry = 0;
				}
				else{
					this.data[i] = x - 2;
					carry = 1;
			}
		}
		if(carry == 1) {
				int newarray[] = new int[this.length + 1];
				for(int i = 0; i < this.length; i++) {
					newarray[i + 1] = this.data[i];
			}
			newarray[0] = 1;
			this.data = newarray;
		}
		this.length = this.data.length;
	}
	public String toString() {
		String s = "";
		for(int i = 0; i < this.length; i++)
			s += String.valueOf(this.data[i]);
	return s;
}
	
	public static void main(String[] args) {
		BinaryNumber bn1 = new BinaryNumber("1001");
		BinaryNumber bn2 = new BinaryNumber("0111");
		bn1.add(bn2);
		System.out.println(bn1);
	}

	
	
}
