package G0;

import android.os.Build.VERSION;
import android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo;

public final class r {
    public final AccessibilityNodeInfo.CollectionItemInfo a;

    public r(AccessibilityNodeInfo.CollectionItemInfo accessibilityNodeInfo$CollectionItemInfo0) {
        super();
        this.a = accessibilityNodeInfo$CollectionItemInfo0;
    }

    public int getColumnIndex() {
        return this.a.getColumnIndex();
    }

    public int getColumnSpan() {
        return this.a.getColumnSpan();
    }

    public String getColumnTitle() {
        return Build.VERSION.SDK_INT < 33 ? null : o.getCollectionItemColumnTitle(this.a);
    }

    public int getRowIndex() {
        return this.a.getRowIndex();
    }

    public int getRowSpan() {
        return this.a.getRowSpan();
    }

    public String getRowTitle() {
        return Build.VERSION.SDK_INT < 33 ? null : o.getCollectionItemRowTitle(this.a);
    }

    @Deprecated
    public boolean isHeading() {
        return this.a.isHeading();
    }

    public boolean isSelected() {
        return this.a.isSelected();
    }

    public static r obtain(int v, int v1, int v2, int v3, boolean z) {
        return new r(AccessibilityNodeInfo.CollectionItemInfo.obtain(v, v1, v2, v3, z));
    }

    public static r obtain(int v, int v1, int v2, int v3, boolean z, boolean z1) {
        return new r(AccessibilityNodeInfo.CollectionItemInfo.obtain(v, v1, v2, v3, z, z1));
    }
}

