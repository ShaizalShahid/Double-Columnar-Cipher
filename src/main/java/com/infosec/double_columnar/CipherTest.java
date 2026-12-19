
package com.infosec.double_columnar;

public class CipherTest {

    public static void main(String[] args) {

        String message = "HELLOWORLD";
        String key1 = "ZEBRA";
        String key2 = "CIPHER";

        System.out.println("Original Message: " + message);

        // Encryption
        String encrypted = DoubleColumnarCipher.encrypt(
                message, key1, key2
        );

        System.out.println("Encrypted Message: " + encrypted);

        // Decryption
        String decrypted = DoubleColumnarCipher.decrypt(
                encrypted, key1, key2
        );

        System.out.println("Decrypted Message: " + decrypted);

    }
}
