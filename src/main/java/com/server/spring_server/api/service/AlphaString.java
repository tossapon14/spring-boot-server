package com.server.spring_server.api.service;

public class AlphaString {
    final private static String AlphaNumericString = "ABCDabcd!@#$%^efghijkEFGH01234lmnopqr&*()_+stuvxyz56789IJKLMNOPQRSTUVWXYZ";
    final static int AlphaLength = 73;
    final static int[] listSwap = new int[] { 100, 23, 35, 45, 5, 11, 8, 7, 45, 21, 20, 7, 14, 68, 11 };

    public static String ramdomText() {
        StringBuilder sb = new StringBuilder(15);

        for (int i = 0; i < 15; i++) {

            // generate a random number between
            // 0 to AlphaNumericString variable length
            int index = (int) (AlphaNumericString.length()
                    * Math.random());

            // add Character one by one in end of sb
            sb.append(AlphaNumericString
                    .charAt(index));
        }

        return sb.toString();
    }

    public static String encode(String ss) {
        int n = ss.length();
        StringBuilder sb = new StringBuilder(15);

        for (int i = 0; i < n; i++) {
            int index = (int) Math.abs((AlphaNumericString.indexOf(ss.charAt(i)) + listSwap[i]) % AlphaLength);
            // add Character one by one in end of sb
            sb.append(AlphaNumericString
                    .charAt(index));
        }
        return sb.toString();

    }

    public static String decode(String ss) {
        int n = ss.length();
        StringBuilder sb = new StringBuilder(15);
        for (int i = 0; i < n; i++) {
            int index = (AlphaLength - (listSwap[i] - AlphaNumericString.indexOf(ss.charAt(i))) % AlphaLength)
                    % AlphaLength;
            // add Character one by one in end of sb
            sb.append(AlphaNumericString
                    .charAt(index));
        }
        return sb.toString();
    }
}
