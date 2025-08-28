package V4;

import G0.r;
import G0.u;
import android.view.View;
import androidx.core.view.b;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;

public final class e extends b {
    public final MaterialButtonToggleGroup d;

    public e(MaterialButtonToggleGroup materialButtonToggleGroup0) {
        this.d = materialButtonToggleGroup0;
        super();
    }

    @Override  // androidx.core.view.b
    public void onInitializeAccessibilityNodeInfo(View view0, u u0) {
        int v = -1;
        super.onInitializeAccessibilityNodeInfo(view0, u0);
        MaterialButtonToggleGroup materialButtonToggleGroup0 = this.d;
        materialButtonToggleGroup0.getClass();
        if(view0 instanceof MaterialButton) {
            int v2 = 0;
            for(int v1 = 0; v1 < materialButtonToggleGroup0.getChildCount(); ++v1) {
                if(materialButtonToggleGroup0.getChildAt(v1) == view0) {
                    v = v2;
                    break;
                }
                if(materialButtonToggleGroup0.getChildAt(v1) instanceof MaterialButton && materialButtonToggleGroup0.c(v1)) {
                    ++v2;
                }
            }
        }
        u0.setCollectionItemInfo(r.obtain(0, 1, v, 1, false, ((MaterialButton)view0).isChecked()));
    }
}

