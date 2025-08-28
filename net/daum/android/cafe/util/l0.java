package net.daum.android.cafe.util;

import androidx.compose.animation.j0;
import java.util.Arrays;

public final class l0 {
    public static final int ALPHABET = 3;
    public static final char[] ALPHABET_FIRST_PHONEME = null;
    public static final int HANGUL = 1;
    public static final char HANGUL_BASE_UNIT = 'Ɍ';
    public static final char HANGUL_BEGIN_UNICODE = '가';
    public static final char HANGUL_END_UNICODE = '힣';
    public static final char[] HANGUL_FIRST_PHONEME = null;
    public static final char[] HANGUL_LAST_PHONEME = null;
    public static final char[] HANGUL_MIDDLE_PHONEME = null;
    public static final int JAPANESE = 2;
    public static final char JAPANESE_BEGIN_UNICODE = 'ぁ';
    public static final char JAPANESE_END_UNICODE = 'ヶ';
    public static final char[] JAPANESE_FIRST_PHONEME = null;
    public static final char JAPANESE_HALF_KATAKANA_BEGIN = '｡';
    public static final char JAPANESE_HALF_KATAKANA_END = 'ﾟ';
    public static final char JAPANESE_HIRAGANA_END = 'ゟ';
    public static final char JAPANESE_KATAKANA_BEGIN = 'ァ';
    public static final int NUMERIC = 4;
    public static final char[] NUMERIC_FIRST_PHONEME = null;
    public static final int UNKNOWN = 5;
    public static final char[] a;
    public static final char b;
    public static final char c;

    static {
        l0.HANGUL_FIRST_PHONEME = new char[]{'ㄱ', 'ㄲ', 'ㄴ', 'ㄷ', 'ㄸ', 'ㄹ', 'ㅁ', 'ㅂ', 'ㅃ', 'ㅅ', 'ㅆ', 'ㅇ', 'ㅈ', 'ㅉ', 'ㅊ', 'ㅋ', 'ㅌ', 'ㅍ', 'ㅎ'};
        l0.HANGUL_MIDDLE_PHONEME = new char[]{'ㅏ', 'ㅐ', 'ㅑ', 'ㅒ', 'ㅓ', 'ㅔ', 'ㅕ', 'ㅖ', 'ㅗ', 'ㅘ', 'ㅙ', 'ㅚ', 'ㅛ', 'ㅜ', 'ㅝ', 'ㅞ', 'ㅟ', 'ㅠ', 'ㅡ', 'ㅢ', 'ㅣ'};
        l0.HANGUL_LAST_PHONEME = new char[]{' ', 'ㄱ', 'ㄲ', 'ㄳ', 'ㄴ', 'ㄵ', 'ㄶ', 'ㄷ', 'ㄹ', 'ㄺ', 'ㄻ', 'ㄼ', 'ㄽ', 'ㄾ', 'ㄿ', 'ㅀ', 'ㅁ', 'ㅂ', 'ㅄ', 'ㅅ', 'ㅆ', 'ㅇ', 'ㅈ', 'ㅊ', 'ㅋ', 'ㅌ', 'ㅍ', 'ㅎ'};
        l0.JAPANESE_FIRST_PHONEME = new char[]{'あ', 'か', 'さ', 'た', 'な', 'は', 'ま', 'や', 'ら', 'わ'};
        l0.ALPHABET_FIRST_PHONEME = new char[]{'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z'};
        l0.NUMERIC_FIRST_PHONEME = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
        l0.a = new char[]{'。', '「', '」', '、', '・', 'ヲ', 'ァ', 'ィ', 'ゥ', 'ェ', 'ォ', 'ャ', 'ュ', 'ョ', 'ッ', 'ー', 'ア', 'イ', 'ウ', 'エ', 'オ', 'カ', 'キ', 'ク', 'ケ', 'コ', 'サ', 'シ', 'ス', 'セ', 'ソ', 'タ', 'チ', 'ツ', 'テ', 'ト', 'ナ', 'ニ', 'ヌ', 'ネ', 'ノ', 'ハ', 'ヒ', 'フ', 'ヘ', 'ホ', 'マ', 'ミ', 'ム', 'メ', 'モ', 'ヤ', 'ユ', 'ヨ', 'ラ', 'リ', 'ル', 'レ', 'ロ', 'ワ', 'ン', '゛', '゜'};
        l0.b = '｡';
        l0.c = 'ﾟ';
    }

    public l0() {
        super();
    }

    public static char a(char c) {
        return l0.d(c) ? l0.HANGUL_FIRST_PHONEME[(c - 0xAC00) / 588] : c;
    }

    public static String b(char c) {
        switch(c) {
            case 0x3132: {
                return "ㄱㄱ";
            }
            case 0x3133: {
                return "ㄱㅅ";
            }
            case 0x3135: {
                return "ㄴㅈ";
            }
            case 0x3136: {
                return "ㄴㅎ";
            }
            case 12600: {
                return "ㄷㄷ";
            }
            case 12602: {
                return "ㄹㄱ";
            }
            case 12603: {
                return "ㄹㅁ";
            }
            case 12604: {
                return "ㄹㅂ";
            }
            case 12605: {
                return "ㄹㅅ";
            }
            case 12606: {
                return "ㄹㅌ";
            }
            case 0x313F: {
                return "ㄹㅍ";
            }
            case 0x3140: {
                return "ㄹㅎ";
            }
            case 0x3143: {
                return "ㅂㅂ";
            }
            case 0x3144: {
                return "ㅂㅅ";
            }
            case 0x3146: {
                return "ㅅㅅ";
            }
            case 0x3149: {
                return "ㅈㅈ";
            }
            case 0x3158: 
            case 0x3159: {
                return "ㅗㅏ";
            }
            case 0x315A: {
                return "ㅗㅣ";
            }
            case 0x315D: {
                return "ㅜㅓ";
            }
            case 0x315E: {
                return "ㅜㅔ";
            }
            case 0x315F: {
                return "ㅜㅣ";
            }
            case 0x3162: {
                return "ㅡㅣ";
            }
            default: {
                return String.valueOf(c);
            }
        }
    }

    public static void buildHangulPhoneme(char c, StringBuilder stringBuilder0) {
        if(!l0.d(c)) {
            stringBuilder0.append(c);
            return;
        }
        int v = (c - 0xAC00) % 28;
        int v1 = (c - 0xAC00 - v) / 28;
        stringBuilder0.append(l0.b(l0.HANGUL_FIRST_PHONEME[v1 / 21]));
        stringBuilder0.append(l0.b(l0.HANGUL_MIDDLE_PHONEME[v1 % 21]));
        if(v > 0) {
            stringBuilder0.append(l0.b(l0.HANGUL_LAST_PHONEME[v]));
        }
    }

    public static char c(char c) {
        return c < l0.b || c > l0.c ? c : l0.a[c - l0.b];
    }

    public static boolean containHangulFirstPhoneme(char c) {
        return Arrays.binarySearch(l0.HANGUL_FIRST_PHONEME, c) > -1;
    }

    public static boolean containJapaneseFirstPhoneme(char c) {
        return Arrays.binarySearch(l0.JAPANESE_FIRST_PHONEME, c) > -1;
    }

    public static boolean d(char c) {
        return 0xAC00 <= c && c <= 55203;
    }

    public static char getFirstPhoneme(String s) {
        if(z.isEmpty(s)) {
            return ' ';
        }
        int v = 0;
        int v1 = s.charAt(0);
        if(l0.d(((char)v1))) {
            return l0.a(((char)v1));
        }
        if(l0.isJapanese(((char)v1))) {
            int v2 = l0.isHiragana(((char)v1)) ? v1 - 0x3041 : v1 - 0x30A1;
            if(v2 < 0 || v2 >= 10) {
                if(v2 >= 10 && v2 < 20) {
                    return l0.JAPANESE_FIRST_PHONEME[1];
                }
                if(v2 >= 20 && v2 < 30) {
                    return l0.JAPANESE_FIRST_PHONEME[2];
                }
                if(v2 >= 30 && v2 < 41) {
                    return l0.JAPANESE_FIRST_PHONEME[3];
                }
                if(v2 >= 41 && v2 < 46) {
                    return l0.JAPANESE_FIRST_PHONEME[4];
                }
                if(v2 >= 46 && v2 < 61) {
                    return l0.JAPANESE_FIRST_PHONEME[5];
                }
                if(v2 >= 61 && v2 < 66) {
                    return l0.JAPANESE_FIRST_PHONEME[6];
                }
                if(v2 >= 66 && v2 < 72) {
                    return l0.JAPANESE_FIRST_PHONEME[7];
                }
                if(v2 >= 72 && v2 < 77) {
                    return l0.JAPANESE_FIRST_PHONEME[8];
                }
                if(v2 >= 77 && v2 < 84) {
                    v = 9;
                }
            }
            return l0.JAPANESE_FIRST_PHONEME[v];
        }
        return Character.toLowerCase(((char)v1));
    }

    public static String getHangulFirstPhoneme(String s) {
        if(s == null) {
            return null;
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        for(int v = 0; v < s.length(); ++v) {
            int v1 = s.charAt(v);
            if(l0.d(((char)v1))) {
                stringBuilder0.append(l0.a(((char)v1)));
            }
            else {
                stringBuilder0.append(((char)v1));
            }
        }
        return stringBuilder0.toString();
    }

    public static String getHangulFirstPhoneme(String s, String s1) {
        if(s != null && s1 != null) {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v = Math.min(s.length(), s1.length());
            for(int v1 = 0; v1 < v; ++v1) {
                int v2 = s.charAt(v1);
                if(!l0.d(((char)v2)) || !l0.containHangulFirstPhoneme(s1.charAt(v1))) {
                    stringBuilder0.append(((char)v2));
                }
                else {
                    stringBuilder0.append(l0.a(((char)v2)));
                }
            }
            return stringBuilder0.toString();
        }
        return null;
    }

    public static int getHangulFirstPhonemeIndex(String s, String s1) {
        return l0.getHangulFirstPhoneme(s).indexOf(s1);
    }

    public static String getHangulPhoneme(char c) {
        StringBuilder stringBuilder0 = new StringBuilder();
        l0.buildHangulPhoneme(c, stringBuilder0);
        return stringBuilder0.toString();
    }

    public static String getHangulPhoneme(String s) {
        if(s == null) {
            return null;
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        for(int v = 0; v < s.length(); ++v) {
            int v1 = s.charAt(v);
            if(l0.d(((char)v1))) {
                int v2 = (v1 - 0xAC00) % 28;
                int v3 = (v1 - 0xAC00 - v2) / 28;
                stringBuilder0.append(l0.b(l0.HANGUL_FIRST_PHONEME[v3 / 21]));
                stringBuilder0.append(l0.b(l0.HANGUL_MIDDLE_PHONEME[v3 % 21]));
                if(v2 > 0) {
                    stringBuilder0.append(l0.b(l0.HANGUL_LAST_PHONEME[v2]));
                }
            }
            else {
                stringBuilder0.append(((char)v1));
            }
        }
        return stringBuilder0.toString();
    }

    public static int getMatchStartIndex(String s, String s1) {
        String s2 = s.replaceAll("\\s", "").toLowerCase();
        String s3 = s1.replaceAll("\\s", "");
        int v = l0.getHangulFirstPhonemeIndex(s2, s3);
        if(v >= 0) {
            return v;
        }
        int v1 = s2.indexOf(s3.toLowerCase());
        if(v1 >= 0) {
            return v1;
        }
        int v2 = l0.getMixedHangulFirstPhonemeIndex(s2, s3);
        if(v2 >= 0) {
            return v2;
        }
        return l0.isJapanese(s3.toCharArray()) ? l0.hiraganaToKatakana(s3).indexOf(l0.hiraganaToKatakana(s2)) : v2;
    }

    public static int getMixedHangulFirstPhonemeIndex(String s, String s1) {
        String s2 = l0.getHangulFirstPhoneme(s);
        String s3 = l0.getHangulFirstPhoneme(s1);
        if(!s2.contains(s3)) {
            return -1;
        }
        int v = 0;
        while(v <= s.length() - s1.length()) {
            int v1 = s2.indexOf(s3, v);
            if(v1 < 0) {
                return -1;
            }
            int v2;
            for(v2 = 0; v2 < s1.length(); ++v2) {
                int v3 = v1 + v2;
                if(s2.charAt(v3) != s1.charAt(v2) && s.charAt(v3) != s1.charAt(v2)) {
                    if(v2 == s1.length() - 1) {
                        String s4 = l0.getHangulPhoneme(s1.charAt(v2));
                        String s5 = l0.getHangulPhoneme(s.charAt(v3));
                        if(v3 + 1 < s.length()) {
                            StringBuilder stringBuilder0 = j0.s(s5);
                            stringBuilder0.append(s2.charAt(v3 + 1));
                            s5 = stringBuilder0.toString();
                        }
                        if(s5.indexOf(s4) == 0) {
                            continue;
                        }
                    }
                    break;
                }
            }
            if(v2 == s1.length()) {
                return v1;
            }
            v = v1 + 1;
        }
        return -1;
    }

    public static boolean hasHalfKatakana(String s) {
        char[] arr_c = s.toCharArray();
        for(int v = 0; v < arr_c.length; ++v) {
            if(l0.isHalfKatakana(arr_c[v])) {
                return true;
            }
        }
        return false;
    }

    public static String hiraganaToKatakana(String s) {
        if(z.isEmpty(s)) {
            return "";
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        for(int v = 0; v < s.length(); ++v) {
            if(l0.isHiragana(s.charAt(v))) {
                stringBuilder0.append(((char)(s.charAt(v) + 0x60)));
            }
            else {
                stringBuilder0.append(s.charAt(v));
            }
        }
        return stringBuilder0.toString();
    }

    public static boolean isHalfKatakana(char c) {
        return 0xFF61 <= c && c <= 0xFF9F;
    }

    public static boolean isHangulFirstPhonemeStartWith(String s, String s1) {
        if(s != null && s1 != null) {
            return l0.getHangulFirstPhoneme(s).startsWith(s1);
        }
        return s == null ? s1 == null : true;
    }

    public static boolean isHangulFirstPhonemeString(String s) {
        for(int v = 0; v < s.length(); ++v) {
            if(Arrays.binarySearch(l0.HANGUL_FIRST_PHONEME, s.charAt(v)) < 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean isHiragana(char c) {
        return c >= 0x3041 && c <= 0x309F;
    }

    // 去混淆评级： 低(20)
    public static boolean isJapanese(char c) {
        return 0x3041 <= c && c <= 0x30F6 || 0xFF61 <= c && c <= 0xFF9F;
    }

    public static boolean isJapanese(char[] arr_c) {
        for(int v = 0; v < arr_c.length; ++v) {
            if(l0.isJapanese(arr_c[v])) {
                return true;
            }
        }
        return false;
    }

    public static boolean isJapaneseHiragana(String s) {
        if(z.isEmpty(s)) {
            return false;
        }
        char[] arr_c = s.toCharArray();
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            if(v1 >= 0x3041 && v1 <= 0x309F) {
                return true;
            }
        }
        return false;
    }

    public static boolean isMatch(String s, String s1) {
        return l0.getMatchStartIndex(s, s1) >= 0;
    }

    public static boolean isStartWith(String s, String s1) {
        String s2 = s.replaceAll("\\s", "").toLowerCase();
        return l0.isHangulFirstPhonemeStartWith(s2, s1) ? true : s2.startsWith(s1.toLowerCase());
    }

    public static boolean matchInHangulPhoneme(String s, String s1) {
        return l0.getHangulPhoneme(s.toLowerCase()).contains(l0.getHangulPhoneme(s1.toLowerCase()));
    }

    public static int startsWith(char c) {
        if(l0.containHangulFirstPhoneme(c)) {
            return 1;
        }
        if(Arrays.binarySearch(l0.ALPHABET_FIRST_PHONEME, c) > -1) {
            return 3;
        }
        if(Arrays.binarySearch(l0.NUMERIC_FIRST_PHONEME, c) > -1) {
            return 4;
        }
        return l0.containJapaneseFirstPhoneme(c) ? 2 : 5;
    }

    public static int startsWith(String s) {
        return l0.startsWith(l0.getFirstPhoneme(s));
    }

    public static String toZenkakuKatakanaIfNeeded(String s) {
        int v3;
        int v = 0;
        switch(s.length()) {
            case 0: {
                return s;
            }
            case 1: {
                return l0.c(s.charAt(0)) + "";
            }
            default: {
                StringBuffer stringBuffer0 = new StringBuffer(s);
                while(v < stringBuffer0.length() - 1) {
                    int v1 = stringBuffer0.charAt(v);
                    int v2 = stringBuffer0.charAt(v + 1);
                    if(v2 != 0xFF9E) {
                        if(v2 == 0xFF9F && "ﾊﾋﾌﾍﾎ".indexOf(v1) > -1) {
                            switch(v1) {
                                case 0xFF8A: {
                                    v3 = 0x30D1;
                                    break;
                                }
                                case 0xFF8B: {
                                    v3 = 12500;
                                    break;
                                }
                                case 0xFF8C: {
                                    v3 = 0x30D7;
                                    break;
                                }
                                case 0xFF8D: {
                                    v3 = 0x30DA;
                                    break;
                                }
                                case 0xFF8E: {
                                    v3 = 0x30DD;
                                }
                            }
                        }
                    }
                    else if("ｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾊﾋﾌﾍﾎ".indexOf(v1) > -1) {
                        switch(v1) {
                            case 0xFF76: {
                                v3 = 0x30AC;
                                break;
                            }
                            case 0xFF77: {
                                v3 = 0x30AE;
                                break;
                            }
                            case 0xFF78: {
                                v3 = 0x30B0;
                                break;
                            }
                            case 0xFF79: {
                                v3 = 0x30B2;
                                break;
                            }
                            case 0xFF7A: {
                                v3 = 0x30B4;
                                break;
                            }
                            case 0xFF7B: {
                                v3 = 0x30B6;
                                break;
                            }
                            case 0xFF7C: {
                                v3 = 0x30B8;
                                break;
                            }
                            case 0xFF7D: {
                                v3 = 0x30BA;
                                break;
                            }
                            case 0xFF7E: {
                                v3 = 0x30BC;
                                break;
                            }
                            case 0xFF7F: {
                                v3 = 0x30BE;
                                break;
                            }
                            case 0xFF80: {
                                v3 = 0x30C0;
                                break;
                            }
                            case 0xFF81: {
                                v3 = 0x30C2;
                                break;
                            }
                            case 0xFF82: {
                                v3 = 0x30C5;
                                break;
                            }
                            case 0xFF83: {
                                v3 = 0x30C7;
                                break;
                            }
                            case 0xFF84: {
                                v3 = 0x30C9;
                                break;
                            }
                            case 0xFF8A: {
                                v3 = 0x30D0;
                                break;
                            }
                            case 0xFF8B: {
                                v3 = 0x30D3;
                                break;
                            }
                            case 0xFF8C: {
                                v3 = 0x30D6;
                                break;
                            }
                            case 0xFF8D: {
                                v3 = 0x30D9;
                                break;
                            }
                            case 0xFF8E: {
                                v3 = 0x30DC;
                            }
                        }
                    }
                    else {
                        v3 = v1;
                    }
                    if(v3 == v1) {
                        int v4 = l0.c(((char)v1));
                        if(v4 != v1) {
                            stringBuffer0.setCharAt(v, ((char)v4));
                        }
                    }
                    else {
                        stringBuffer0.setCharAt(v, ((char)v3));
                        stringBuffer0.deleteCharAt(v + 1);
                    }
                    ++v;
                }
                if(v < stringBuffer0.length()) {
                    int v5 = stringBuffer0.charAt(v);
                    int v6 = l0.c(((char)v5));
                    if(v6 != v5) {
                        stringBuffer0.setCharAt(v, ((char)v6));
                    }
                }
                return stringBuffer0.toString();
            }
        }
    }
}

