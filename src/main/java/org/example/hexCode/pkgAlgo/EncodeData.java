/* (C) 2025 */
package org.example.hexCode.pkgAlgo;

public class EncodeData {

	public static String hexEncode(String input) {
		final String hexChars = "0123456789abcdef";
		int inputLength = input.length();
		byte[] outputBytes = new byte[4 * inputLength];
		for (int i = 0, j = 0; i < inputLength; i++, j += 4) {
			outputBytes[j] = (byte) '\\';
			outputBytes[j + 1] = (byte) 'x';
			outputBytes[j + 2] = (byte) hexChars.charAt((input.charAt(i) >> 4) & 15);
			outputBytes[j + 3] = (byte) hexChars.charAt(input.charAt(i) & 15);
		}
		return new String(outputBytes);
	}

	private static int decodeHexChar(char ch) {
		if (ch >= 48 && ch <= 57)
			return ch - 48;
		else if (ch >= 'a' && ch <= 'f')
			return ch - 87;
		else
			return ch;
	}

	public static String hexDecode(String input) {
		int inputLength = input.length();
		if (inputLength % 4 == 0) {
			byte[] outputBytes = new byte[inputLength / 4];
			int charByte;
			for (int i = 0, j = 2; j < inputLength; i++, j += 4) {
				charByte = decodeHexChar(input.charAt(j));
				charByte = (charByte << 4) | decodeHexChar(input.charAt(j + 1));
				outputBytes[i] = (byte) charByte;
			}
			return new String(outputBytes);
		}
		return null;
	}

}
