package G0;

import android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo.Builder;
import android.view.accessibility.AccessibilityNodeInfo.CollectionItemInfo;
import android.view.accessibility.AccessibilityNodeInfo.ExtraRenderingInfo;
import android.view.accessibility.AccessibilityNodeInfo;

public abstract class o {
    public static r buildCollectionItemInfoCompat(boolean z, int v, int v1, int v2, int v3, boolean z1, String s, String s1) {
        return new r(new AccessibilityNodeInfo.CollectionItemInfo.Builder().setHeading(z).setColumnIndex(v).setRowIndex(v1).setColumnSpan(v2).setRowSpan(v3).setSelected(z1).setRowTitle(s).setColumnTitle(s1).build());
    }

    public static u getChild(AccessibilityNodeInfo accessibilityNodeInfo0, int v, int v1) {
        return u.e(accessibilityNodeInfo0.getChild(v, v1));
    }

    public static String getCollectionItemColumnTitle(Object object0) {
        return ((AccessibilityNodeInfo.CollectionItemInfo)object0).getColumnTitle();
    }

    public static String getCollectionItemRowTitle(Object object0) {
        return ((AccessibilityNodeInfo.CollectionItemInfo)object0).getRowTitle();
    }

    public static AccessibilityNodeInfo.ExtraRenderingInfo getExtraRenderingInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0.getExtraRenderingInfo();
    }

    public static u getParent(AccessibilityNodeInfo accessibilityNodeInfo0, int v) {
        return u.e(accessibilityNodeInfo0.getParent(v));
    }

    public static String getUniqueId(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0.getUniqueId();
    }

    public static boolean isTextSelectable(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0.isTextSelectable();
    }

    public static void setTextSelectable(AccessibilityNodeInfo accessibilityNodeInfo0, boolean z) {
        accessibilityNodeInfo0.setTextSelectable(z);
    }

    public static void setUniqueId(AccessibilityNodeInfo accessibilityNodeInfo0, String s) {
        accessibilityNodeInfo0.setUniqueId(s);
    }
}

