package U1;

import androidx.work.z;
import kotlin.jvm.internal.A;

public abstract class n {
    public static final String a;

    static {
        String s = z.tagWithPrefix("StorageNotLowTracker");
        A.checkNotNullExpressionValue(s, "tagWithPrefix(\"StorageNotLowTracker\")");
        n.a = s;
    }

    public static final String access$getTAG$p() {
        return n.a;
    }
}

