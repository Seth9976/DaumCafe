package G0;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo.TouchDelegateInfo;
import java.util.Map;

public abstract class j {
    public static AccessibilityNodeInfo.TouchDelegateInfo h(Map map0) {
        return new AccessibilityNodeInfo.TouchDelegateInfo(map0);
    }

    public static void l(int v, View view0) {
        view0.setTransitionVisibility(v);
    }
}

