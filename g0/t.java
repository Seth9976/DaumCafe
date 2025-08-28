package G0;

import android.graphics.Region;
import android.os.Build.VERSION;
import android.view.accessibility.AccessibilityNodeInfo.TouchDelegateInfo;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.Map;

public final class t {
    public final AccessibilityNodeInfo.TouchDelegateInfo a;

    public t(AccessibilityNodeInfo.TouchDelegateInfo accessibilityNodeInfo$TouchDelegateInfo0) {
        super();
        this.a = accessibilityNodeInfo$TouchDelegateInfo0;
    }

    public t(Map map0) {
        super();
        if(Build.VERSION.SDK_INT >= 29) {
            this.a = j.h(map0);
            return;
        }
        this.a = null;
    }

    public Region getRegionAt(int v) {
        return Build.VERSION.SDK_INT < 29 ? null : this.a.getRegionAt(v);
    }

    public int getRegionCount() {
        return Build.VERSION.SDK_INT < 29 ? 0 : this.a.getRegionCount();
    }

    public u getTargetForRegion(Region region0) {
        if(Build.VERSION.SDK_INT >= 29) {
            AccessibilityNodeInfo accessibilityNodeInfo0 = this.a.getTargetForRegion(region0);
            return accessibilityNodeInfo0 == null ? null : u.wrap(accessibilityNodeInfo0);
        }
        return null;
    }
}

