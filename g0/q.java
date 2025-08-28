package G0;

import android.view.accessibility.AccessibilityNodeInfo.CollectionInfo;

public final class q {
    public static final int SELECTION_MODE_MULTIPLE = 2;
    public static final int SELECTION_MODE_NONE = 0;
    public static final int SELECTION_MODE_SINGLE = 1;
    public final AccessibilityNodeInfo.CollectionInfo a;

    public q(AccessibilityNodeInfo.CollectionInfo accessibilityNodeInfo$CollectionInfo0) {
        super();
        this.a = accessibilityNodeInfo$CollectionInfo0;
    }

    public int getColumnCount() {
        return this.a.getColumnCount();
    }

    public int getRowCount() {
        return this.a.getRowCount();
    }

    public int getSelectionMode() {
        return this.a.getSelectionMode();
    }

    public boolean isHierarchical() {
        return this.a.isHierarchical();
    }

    public static q obtain(int v, int v1, boolean z) {
        return new q(AccessibilityNodeInfo.CollectionInfo.obtain(v, v1, z));
    }

    public static q obtain(int v, int v1, boolean z, int v2) {
        return new q(AccessibilityNodeInfo.CollectionInfo.obtain(v, v1, z, v2));
    }
}

