package com.google.android.material.transformation;

import O4.a;
import P4.h;
import P4.j;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.G0;
import java.util.HashMap;
import q0.f;
import y5.g;

@Deprecated
public class FabTransformationSheetBehavior extends FabTransformationBehavior {
    public HashMap j;

    public FabTransformationSheetBehavior() {
        super();
    }

    public FabTransformationSheetBehavior(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
    }

    @Override  // com.google.android.material.transformation.ExpandableTransformationBehavior
    public final void a(View view0, View view1, boolean z, boolean z1) {
        ViewParent viewParent0 = view1.getParent();
        if(viewParent0 instanceof CoordinatorLayout) {
            int v = ((CoordinatorLayout)viewParent0).getChildCount();
            if(z) {
                this.j = new HashMap(v);
            }
            for(int v1 = 0; v1 < v; ++v1) {
                View view2 = ((CoordinatorLayout)viewParent0).getChildAt(v1);
                if(view2 != view1 && (!(view2.getLayoutParams() instanceof f) || !(((f)view2.getLayoutParams()).getBehavior() instanceof FabTransformationScrimBehavior))) {
                    if(z) {
                        this.j.put(view2, view2.getImportantForAccessibility());
                        G0.setImportantForAccessibility(view2, 4);
                    }
                    else if(this.j != null && this.j.containsKey(view2)) {
                        G0.setImportantForAccessibility(view2, ((int)(((Integer)this.j.get(view2)))));
                    }
                }
            }
            if(!z) {
                this.j = null;
            }
        }
        super.a(view0, view1, z, z1);
    }

    @Override  // com.google.android.material.transformation.FabTransformationBehavior
    public final g h(Context context0, boolean z) {
        int v = z ? a.mtrl_fab_transformation_sheet_expand_spec : a.mtrl_fab_transformation_sheet_collapse_spec;
        g g0 = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
        g0.timings = h.createFromResource(context0, v);
        g0.positioning = new j(17, 0.0f, 0.0f);
        return g0;
    }
}

