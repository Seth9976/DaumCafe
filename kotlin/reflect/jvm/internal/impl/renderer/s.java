package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.f;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.text.N;

public abstract class s {
    public static final String render(f f0) {
        A.checkNotNullParameter(f0, "<this>");
        List list0 = f0.pathSegments();
        A.checkNotNullExpressionValue(list0, "pathSegments()");
        return s.renderFqName(list0);
    }

    public static final String render(i i0) {
        A.checkNotNullParameter(i0, "<this>");
        String s = i0.asString();
        A.checkNotNullExpressionValue(s, "asString()");
        if(!r.KEYWORDS.contains(s)) {
            int v = 0;
            while(v < s.length()) {
                int v1 = s.charAt(v);
                if(!Character.isLetterOrDigit(((char)v1)) && v1 != 0x5F) {
                    goto label_13;
                }
                ++v;
            }
            String s1 = i0.asString();
            A.checkNotNullExpressionValue(s1, "asString()");
            return s1;
        }
    label_13:
        String s2 = i0.asString();
        A.checkNotNullExpressionValue(s2, "asString()");
        return "`" + s2 + '`';
    }

    public static final String renderFqName(List list0) {
        A.checkNotNullParameter(list0, "pathSegments");
        StringBuilder stringBuilder0 = new StringBuilder();
        for(Object object0: list0) {
            if(stringBuilder0.length() > 0) {
                stringBuilder0.append(".");
            }
            stringBuilder0.append(s.render(((i)object0)));
        }
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }

    public static final String replacePrefixesInTypeRepresentations(String s, String s1, String s2, String s3, String s4) {
        A.checkNotNullParameter(s, "lowerRendered");
        A.checkNotNullParameter(s1, "lowerPrefix");
        A.checkNotNullParameter(s2, "upperRendered");
        A.checkNotNullParameter(s3, "upperPrefix");
        A.checkNotNullParameter(s4, "foldedPrefix");
        if(N.startsWith$default(s, s1, false, 2, null) && N.startsWith$default(s2, s3, false, 2, null)) {
            String s5 = s.substring(s1.length());
            A.checkNotNullExpressionValue(s5, "this as java.lang.String).substring(startIndex)");
            String s6 = s2.substring(s3.length());
            A.checkNotNullExpressionValue(s6, "this as java.lang.String).substring(startIndex)");
            String s7 = s4 + s5;
            if(A.areEqual(s5, s6)) {
                return s7;
            }
            return s.typeStringsDifferOnlyInNullability(s5, s6) ? s7 + '!' : null;
        }
        return null;
    }

    public static final boolean typeStringsDifferOnlyInNullability(String s, String s1) {
        A.checkNotNullParameter(s, "lower");
        A.checkNotNullParameter(s1, "upper");
        return A.areEqual(s, N.replace$default(s1, "?", "", false, 4, null)) || N.endsWith$default(s1, "?", false, 2, null) && A.areEqual((s + '?'), s1) || A.areEqual(("(" + s + ")?"), s1);
    }
}

