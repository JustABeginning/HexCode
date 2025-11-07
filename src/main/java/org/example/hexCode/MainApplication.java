/* (C) 2025 */
package org.example.hexCode;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import org.example.hexCode.pkgAlgo.EncodeData;

public class MainApplication {

	public static void main(String[] args) {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		try {
			int c;
			do {
				System.out.println("\n[#] Choose:");
				System.out.println("\n\t1) To Encode");
				System.out.println("\n\t2) To Decode HEX");
				System.out.print("\nConfirm [1/2] ? ");
				c = Integer.parseInt(br.readLine());
				String str, data;
				switch (c) {
					case 1 :
						System.out.println("\nEnter a STRING:\n");
						str = br.readLine().trim();
						if (!str.isBlank()) {
							data = EncodeData.hexEncode(str);
							System.out.println("\n[+] ENCODED STRING (HEX) is:\n\n" + data);
							System.out.println("\n[*] Re-DECODED STRING (HEX) is:\n\n" + EncodeData.hexDecode(data));
						}
						break;
					case 2 :
						System.out.println("\nEnter the HEX_STRING:\n");
						str = br.readLine().trim();
						if (!str.isBlank()) {
							data = EncodeData.hexDecode(str);
							System.out.println("\n[+] DECODED STRING (HEX) is:\n\n" + data);
							if (data != null)
								System.out
										.println("\n[*] Re-ENCODED STRING (HEX) is:\n\n" + EncodeData.hexEncode(data));
						}
						break;
					default :
						System.out.println("\n[-] Invalid CHOICE !\n");
				}
			} while (c > 0 && c < 3);
		} catch (Exception ignored) {
			System.out.println("\n");
		}
	}

}
