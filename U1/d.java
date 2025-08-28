package U1;

import androidx.work.z;
import kotlin.jvm.internal.A;

public abstract class d {
    public static final float BATTERY_LOW_THRESHOLD = 0.15f;
    public static final String a;

    static {
        String s = z.tagWithPrefix("BatteryNotLowTracker");
        A.checkNotNullExpressionValue(s, "tagWithPrefix(\"BatteryNotLowTracker\")");
        d.a = s;
    }

    public static final String access$getTAG$p() {
        return d.a;
    }
}

