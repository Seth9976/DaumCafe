package kotlin.text;

import java.util.Locale;
import kotlin.jvm.internal.A;

public class c {
    public c() {
        super();
    }

    public static int checkRadix(int v) [...] // Inlined contents

    public static final int digitOf(char c, int v) {
        return Character.digit(c, v);
    }

    public static final CharCategory getCategory(char c) {
        return CharCategory.Companion.valueOf(Character.getType(c));
    }

    public static final CharDirectionality getDirectionality(char c) {
        return CharDirectionality.Companion.valueOf(Character.getDirectionality(c));
    }

    // 去混淆评级： 低(20)
    public static boolean isWhitespace(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    public static String lowercase(char c, Locale locale0) {
        A.checkNotNullParameter(locale0, "locale");
        String s = String.valueOf(c);
        A.checkNotNull(s, "null cannot be cast to non-null type java.lang.String");
        String s1 = s.toLowerCase(locale0);
        A.checkNotNullExpressionValue(s1, "toLowerCase(...)");
        return s1;
    }

    public static String titlecase(char c, Locale locale0) {
        A.checkNotNullParameter(locale0, "locale");
        String s = c.uppercase(c, locale0);
        if(s.length() > 1) {
            if(c != 329) {
                A.checkNotNull(s, "null cannot be cast to non-null type java.lang.String");
                String s1 = s.substring(1);
                A.checkNotNullExpressionValue(s1, "substring(...)");
                A.checkNotNull(s1, "null cannot be cast to non-null type java.lang.String");
                String s2 = s1.toLowerCase(Locale.ROOT);
                A.checkNotNullExpressionValue(s2, "toLowerCase(...)");
                return s.charAt(0) + s2;
            }
            return s;
        }
        String s3 = String.valueOf(c);
        A.checkNotNull(s3, "null cannot be cast to non-null type java.lang.String");
        String s4 = s3.toUpperCase(Locale.ROOT);
        A.checkNotNullExpressionValue(s4, "toUpperCase(...)");
        return A.areEqual(s, s4) ? String.valueOf(Character.toTitleCase(c)) : s;
    }

    public static final String uppercase(char c, Locale locale0) {
        A.checkNotNullParameter(locale0, "locale");
        String s = String.valueOf(c);
        A.checkNotNull(s, "null cannot be cast to non-null type java.lang.String");
        String s1 = s.toUpperCase(locale0);
        A.checkNotNullExpressionValue(s1, "toUpperCase(...)");
        return s1;
    }
}

