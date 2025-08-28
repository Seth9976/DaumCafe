package okhttp3;

import com.google.common.base.z;
import java.util.ArrayList;
import java.util.Locale;
import java.util.regex.Matcher;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;

public final class i0 {
    @f
    public final j0 -deprecated_get(String s) {
        A.checkNotNullParameter(s, "mediaType");
        return this.get(s);
    }

    @f
    public final j0 -deprecated_parse(String s) {
        A.checkNotNullParameter(s, "mediaType");
        return this.parse(s);
    }

    public i0(s s0) {
        super();
    }

    public final j0 get(String s) {
        A.checkNotNullParameter(s, "<this>");
        Matcher matcher0 = j0.access$getTYPE_SUBTYPE$cp().matcher(s);
        if(!matcher0.lookingAt()) {
            throw new IllegalArgumentException(("No subtype found for: \"" + s + '\"').toString());
        }
        String s1 = matcher0.group(1);
        A.checkNotNullExpressionValue(s1, "typeSubtype.group(1)");
        Locale locale0 = Locale.US;
        String s2 = z.m(locale0, "US", s1, locale0, "this as java.lang.String).toLowerCase(locale)");
        String s3 = matcher0.group(2);
        A.checkNotNullExpressionValue(s3, "typeSubtype.group(2)");
        A.checkNotNullExpressionValue(locale0, "US");
        String s4 = s3.toLowerCase(locale0);
        A.checkNotNullExpressionValue(s4, "this as java.lang.String).toLowerCase(locale)");
        ArrayList arrayList0 = new ArrayList();
        Matcher matcher1 = j0.access$getPARAMETER$cp().matcher(s);
        int v = matcher0.end();
        while(v < s.length()) {
            matcher1.region(v, s.length());
            if(matcher1.lookingAt()) {
                String s5 = matcher1.group(1);
                if(s5 == null) {
                    v = matcher1.end();
                    continue;
                }
                String s6 = matcher1.group(2);
                if(s6 == null) {
                    s6 = matcher1.group(3);
                }
                else if(N.startsWith$default(s6, "\'", false, 2, null) && N.endsWith$default(s6, "\'", false, 2, null) && s6.length() > 2) {
                    s6 = s6.substring(1, s6.length() - 1);
                    A.checkNotNullExpressionValue(s6, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                arrayList0.add(s5);
                arrayList0.add(s6);
                v = matcher1.end();
                continue;
            }
            StringBuilder stringBuilder0 = new StringBuilder("Parameter is not formatted correctly: \"");
            String s7 = s.substring(v);
            A.checkNotNullExpressionValue(s7, "this as java.lang.String).substring(startIndex)");
            stringBuilder0.append(s7);
            stringBuilder0.append("\" for: \"");
            throw new IllegalArgumentException(androidx.compose.animation.j0.q(stringBuilder0, s, '\"').toString());
        }
        return new j0(s, s2, s4, ((String[])arrayList0.toArray(new String[0])), null);
    }

    public final j0 parse(String s) {
        A.checkNotNullParameter(s, "<this>");
        try {
            return this.get(s);
        }
        catch(IllegalArgumentException unused_ex) {
            return null;
        }
    }
}

