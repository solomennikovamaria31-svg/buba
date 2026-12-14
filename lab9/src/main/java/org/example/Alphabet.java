package org.example;

public final class Alphabet {
    public static final String vowels =
            "аеёиоуыэюяaeiouyАЕЁИОУЫЭЮЯAEIOUY";
    public static final String consonants =
            "бвгджзйклмнпрстфхцчшщbcdfghjklmnpqrstvwxyz" +
                    "БВГДЖЗЙКЛМНПРСТФХЦЧШЩBCDFGHJKLMNPQRSTVWXYZ";

    private Alphabet() {}

    public static boolean isVowel(char c) {
        return vowels.indexOf(c) != -1;
    }

    public static boolean isConsonant(char c) {
        return consonants.indexOf(c) != -1;
    }
}