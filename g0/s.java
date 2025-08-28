package G0;

import android.os.Build.VERSION;
import android.view.accessibility.AccessibilityNodeInfo.RangeInfo;

public final class s {
    public static final int RANGE_TYPE_FLOAT = 1;
    public static final int RANGE_TYPE_INT = 0;
    public static final int RANGE_TYPE_PERCENT = 2;
    public final Object a;

    public s(int v, float f, float f1, float f2) {
        super();
        if(Build.VERSION.SDK_INT >= 30) {
            this.a = n.createRangeInfo(v, f, f1, f2);
            return;
        }
        this.a = AccessibilityNodeInfo.RangeInfo.obtain(v, f, f1, f2);
    }

    public s(AccessibilityNodeInfo.RangeInfo accessibilityNodeInfo$RangeInfo0) {
        super();
        this.a = accessibilityNodeInfo$RangeInfo0;
    }

    public float getCurrent() {
        return ((AccessibilityNodeInfo.RangeInfo)this.a).getCurrent();
    }

    public float getMax() {
        return ((AccessibilityNodeInfo.RangeInfo)this.a).getMax();
    }

    public float getMin() {
        return ((AccessibilityNodeInfo.RangeInfo)this.a).getMin();
    }

    public int getType() {
        return ((AccessibilityNodeInfo.RangeInfo)this.a).getType();
    }

    public static s obtain(int v, float f, float f1, float f2) {
        return new s(AccessibilityNodeInfo.RangeInfo.obtain(v, f, f1, f2));
    }
}

