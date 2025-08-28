package y8;

import java.util.Locale;
import kotlin.jvm.internal.A;
import kotlin.text.T;

public abstract class a {
    public static final boolean a(int v, String s, boolean z) {
        int v1 = s.charAt(v);
        return z ? 65 <= v1 && v1 < 91 : Character.isUpperCase(((char)v1));
    }

    public static final String capitalizeAsciiOnly(String s) {
        A.checkNotNullParameter(s, "<this>");
        if(s.length() == 0) {
            return s;
        }
        int v = s.charAt(0);
        if(97 <= v && v < 0x7B) {
            String s1 = s.substring(1);
            A.checkNotNullExpressionValue(s1, "this as java.lang.String).substring(startIndex)");
            return Character.toUpperCase(((char)v)) + s1;
        }
        return s;
    }

    public static final String decapitalizeAsciiOnly(String s) {
        A.checkNotNullParameter(s, "<this>");
        if(s.length() == 0) {
            return s;
        }
        int v = s.charAt(0);
        if(65 <= v && v < 91) {
            String s1 = s.substring(1);
            A.checkNotNullExpressionValue(s1, "this as java.lang.String).substring(startIndex)");
            return Character.toLowerCase(((char)v)) + s1;
        }
        return s;
    }

    public static final String decapitalizeSmartForCompiler(String s, boolean z) {
        String s2;
        A.checkNotNullParameter(s, "<this>");
        if(s.length() == 0 || !a.a(0, s, z)) {
            return s;
        }
        if(s.length() != 1 && a.a(1, s, z)) {
            Object object0 = null;
            for(Object object1: T.getIndices(s)) {
                if(!a.a(((Number)object1).intValue(), s, z)) {
                    object0 = object1;
                    break;
                }
            }
            if(((Integer)object0) != null) {
                int v = (int)(((Integer)object0));
                StringBuilder stringBuilder0 = new StringBuilder();
                String s1 = s.substring(0, v - 1);
                A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
                if(z) {
                    s2 = a.toLowerCaseAsciiOnly(s1);
                }
                else {
                    s2 = s1.toLowerCase(Locale.ROOT);
                    A.checkNotNullExpressionValue(s2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                }
                stringBuilder0.append(s2);
                String s3 = s.substring(v - 1);
                A.checkNotNullExpressionValue(s3, "this as java.lang.String).substring(startIndex)");
                stringBuilder0.append(s3);
                return stringBuilder0.toString();
            }
            if(z) {
                return a.toLowerCaseAsciiOnly(s);
            }
            String s4 = s.toLowerCase(Locale.ROOT);
            A.checkNotNullExpressionValue(s4, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            return s4;
        }
        if(z) {
            return a.decapitalizeAsciiOnly(s);
        }
        if(s.length() > 0) {
            String s5 = s.substring(1);
            A.checkNotNullExpressionValue(s5, "this as java.lang.String).substring(startIndex)");
            return Character.toLowerCase(s.charAt(0)) + s5;
        }
        return s;
    }

    public static final String toLowerCaseAsciiOnly(String s) {
        A.checkNotNullParameter(s, "<this>");
        StringBuilder stringBuilder0 = new StringBuilder(s.length());
        int v = s.length();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = s.charAt(v1);
            stringBuilder0.append(((char)(65 > v2 || v2 >= 91 ? s.charAt(v1) : Character.toLowerCase(((char)v2)))));
        }
        String s1 = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s1, "builder.toString()");
        return s1;
    }
}

