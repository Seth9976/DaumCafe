package G0;

import android.os.Bundle;
import java.util.List;

public class x {
    public static final int HOST_VIEW_ID = -1;
    public final Object a;

    public x() {
        super();
        this.a = new w(this);  // 初始化器: LG0/v;-><init>(LG0/x;)V
    }

    public x(Object object0) {
        super();
        this.a = object0;
    }

    public void addExtraDataToAccessibilityNodeInfo(int v, u u0, String s, Bundle bundle0) {
    }

    public u createAccessibilityNodeInfo(int v) {
        return null;
    }

    public List findAccessibilityNodeInfosByText(String s, int v) [...] // Inlined contents

    public u findFocus(int v) {
        return null;
    }

    public Object getProvider() {
        return this.a;
    }

    public boolean performAction(int v, int v1, Bundle bundle0) {
        return false;
    }
}

