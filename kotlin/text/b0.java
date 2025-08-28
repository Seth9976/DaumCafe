package kotlin.text;

import java.util.Locale;
import kotlin.jvm.internal.A;

public abstract class b0 {
    public static final String titlecaseImpl(char c) {
        String s = String.valueOf(c);
        A.checkNotNull(s, "null cannot be cast to non-null type java.lang.String");
        Locale locale0 = Locale.ROOT;
        String s1 = s.toUpperCase(locale0);
        A.checkNotNullExpressionValue(s1, "toUpperCase(...)");
        if(s1.length() > 1) {
            if(c != 329) {
                A.checkNotNull(s1, "null cannot be cast to non-null type java.lang.String");
                String s2 = s1.substring(1);
                A.checkNotNullExpressionValue(s2, "substring(...)");
                A.checkNotNull(s2, "null cannot be cast to non-null type java.lang.String");
                String s3 = s2.toLowerCase(locale0);
                A.checkNotNullExpressionValue(s3, "toLowerCase(...)");
                return s1.charAt(0) + s3;
            }
            return s1;
        }
        return String.valueOf(Character.toTitleCase(c));
    }
}

