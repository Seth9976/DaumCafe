package androidx.compose.material3.internal;

import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.Regex;
import kotlin.text.T;
import kotlin.text.s;
import kotlin.text.x;
import kotlin.text.z;

public abstract class q {
    public static final int DaysInWeek = 7;
    public static final long MillisecondsIn24Hours = 86400000L;

    public static final t datePatternAsInputFormat(String s) {
        String s1 = new Regex("[^dMy/\\-.]").replace(s, "");
        String s2 = new Regex("d{1,2}").replace(s1, "dd");
        String s3 = new Regex("M{1,2}").replace(s2, "MM");
        String s4 = T.removeSuffix(N.replace$default(new Regex("y{1,4}").replace(s3, "yyyy"), "My", "M/y", false, 4, null), ".");
        x x0 = Regex.find$default(new Regex("[/\\-.]"), s4, 0, 2, null);
        A.checkNotNull(x0);
        s s5 = ((z)((kotlin.text.A)x0).getGroups()).get(0);
        A.checkNotNull(s5);
        int v = s5.getRange().getFirst();
        String s6 = s4.substring(v, v + 1);
        A.checkNotNullExpressionValue(s6, "this as java.lang.String…ing(startIndex, endIndex)");
        return new t(s4, s6.charAt(0));
    }
}

