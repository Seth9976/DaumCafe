package U0;

import G0.u;
import android.view.View;
import androidx.core.view.b;
import androidx.drawerlayout.widget.DrawerLayout;

public final class d extends b {
    @Override  // androidx.core.view.b
    public void onInitializeAccessibilityNodeInfo(View view0, u u0) {
        super.onInitializeAccessibilityNodeInfo(view0, u0);
        if(!DrawerLayout.h(view0)) {
            u0.setParent(null);
        }
    }
}

