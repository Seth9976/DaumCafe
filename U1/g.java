package U1;

import androidx.work.z;
import kotlin.jvm.internal.A;

public abstract class g {
    public static final String a;

    static {
        String s = z.tagWithPrefix("BrdcstRcvrCnstrntTrckr");
        A.checkNotNullExpressionValue(s, "tagWithPrefix(\"BrdcstRcvrCnstrntTrckr\")");
        g.a = s;
    }

    public static final String access$getTAG$p() {
        return g.a;
    }
}

