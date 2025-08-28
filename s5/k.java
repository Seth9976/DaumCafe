package s5;

import G0.u;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.b;

public final class k extends b {
    public final v d;

    public k(v v0) {
        this.d = v0;
        super();
    }

    @Override  // androidx.core.view.b
    public void onInitializeAccessibilityNodeInfo(View view0, u u0) {
        super.onInitializeAccessibilityNodeInfo(view0, u0);
        u0.addAction(0x100000);
        u0.setDismissable(true);
    }

    @Override  // androidx.core.view.b
    public boolean performAccessibilityAction(View view0, int v, Bundle bundle0) {
        if(v == 0x100000) {
            this.d.dismiss();
            return true;
        }
        return super.performAccessibilityAction(view0, v, bundle0);
    }
}

