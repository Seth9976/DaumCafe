package androidx.compose.ui.text.platform;

import androidx.compose.ui.text.L;
import java.util.Locale;
import kotlin.jvm.internal.A;
import kotlin.text.c;

public final class g implements L {
    public static final int $stable;

    public g() {
        super();
    }

    @Override  // androidx.compose.ui.text.L
    public String capitalize(String s, Locale locale0) {
        if(s.length() > 0) {
            int v = s.charAt(0);
            String s1 = s.substring(1);
            A.checkNotNullExpressionValue(s1, "this as java.lang.String).substring(startIndex)");
            return (Character.isLowerCase(((char)v)) ? c.titlecase(((char)v), locale0) : String.valueOf(((char)v))) + s1;
        }
        return s;
    }

    @Override  // androidx.compose.ui.text.L
    public String decapitalize(String s, Locale locale0) {
        if(s.length() > 0) {
            String s1 = s.substring(1);
            A.checkNotNullExpressionValue(s1, "this as java.lang.String).substring(startIndex)");
            return c.lowercase(s.charAt(0), locale0) + s1;
        }
        return s;
    }

    @Override  // androidx.compose.ui.text.L
    public String toLowerCase(String s, Locale locale0) {
        String s1 = s.toLowerCase(locale0);
        A.checkNotNullExpressionValue(s1, "this as java.lang.String).toLowerCase(locale)");
        return s1;
    }

    @Override  // androidx.compose.ui.text.L
    public String toUpperCase(String s, Locale locale0) {
        String s1 = s.toUpperCase(locale0);
        A.checkNotNullExpressionValue(s1, "this as java.lang.String).toUpperCase(locale)");
        return s1;
    }
}

