package com.infosec.double_columnar;

import java.util.Arrays;

public class DoubleColumnarCipher {
    
    // ENCRYPTION
    public static String encrypt(String text, String key1, String key2) {

        String cleaned = text.toUpperCase().replaceAll("[^A-Z]", "");

        if (cleaned.isEmpty()) {
            throw new IllegalArgumentException("Enter a valid message.");
        }

        String firstRound = encryptRound(cleaned, key1);
        String secondRound = encryptRound(firstRound, key2);

        return secondRound;
    }

    // DECRYPTION
    public static String decrypt(String text, String key1, String key2) {

        String cleaned = text.toUpperCase().replaceAll("[^A-Z]", "");

        if (cleaned.isEmpty()) {
            throw new IllegalArgumentException("Enter encrypted text.");
        }

        String firstRound = decryptRound(cleaned, key2);
        String secondRound = decryptRound(firstRound, key1);

        return secondRound;
    }

    // GET COLUMN ORDER
    private static Integer[] getColumnOrder(String key) {

        final String cleanKey =
                key.toUpperCase().replaceAll("[^A-Z]", "");

        if (cleanKey.isEmpty()) {
            throw new IllegalArgumentException("Key cannot be empty.");
        }

        Integer[] order = new Integer[cleanKey.length()];

        for (int i = 0; i < order.length; i++) {
            order[i] = i;
        }

        Arrays.sort(order, (a, b) -> {

            int comparison = Character.compare(
                    cleanKey.charAt(a),
                    cleanKey.charAt(b)
            );

            return comparison != 0
                    ? comparison
                    : Integer.compare(a, b);
        });

        return order;
    }

    // ONE ENCRYPTION ROUND
    private static String encryptRound(String text, String key) {

        Integer[] order = getColumnOrder(key);

        int columns = order.length;

        StringBuilder result = new StringBuilder();

        for (int col : order) {

            for (int i = col; i < text.length(); i += columns) {

                result.append(text.charAt(i));
            }
        }

        return result.toString();
    }

    // ONE DECRYPTION ROUND
    private static String decryptRound(String text, String key) {

        Integer[] order = getColumnOrder(key);

        int columns = order.length;
        int length = text.length();

        int rows = (length + columns - 1) / columns;
        int extra = length % columns;

        char[][] grid = new char[rows][columns];

        int position = 0;

        for (int col : order) {

            int columnLength = length / columns;

            if (col < extra) {
                columnLength++;
            }

            for (int row = 0; row < columnLength; row++) {

                grid[row][col] = text.charAt(position++);
            }
        }

        StringBuilder result = new StringBuilder();

        for (int row = 0; row < rows; row++) {

            for (int col = 0; col < columns; col++) {

                if (grid[row][col] != '\0') {
                    result.append(grid[row][col]);
                }
            }
        }

        return result.toString();
    }
}
