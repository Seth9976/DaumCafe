package r5;

import B0.a;
import O0.l;
import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.util.LinkedHashSet;

public final class g extends l {
    public final SideSheetBehavior a;

    public g(SideSheetBehavior sideSheetBehavior0) {
        this.a = sideSheetBehavior0;
        super();
    }

    @Override  // O0.l
    public int clampViewPositionHorizontal(View view0, int v, int v1) {
        return a.clamp(v, this.a.b.F(), this.a.b.E());
    }

    @Override  // O0.l
    public int clampViewPositionVertical(View view0, int v, int v1) {
        return view0.getTop();
    }

    @Override  // O0.l
    public int getViewHorizontalDragRange(View view0) {
        return this.a.n + this.a.q;
    }

    @Override  // O0.l
    public void onViewDragStateChanged(int v) {
        if(v == 1) {
            SideSheetBehavior sideSheetBehavior0 = this.a;
            if(sideSheetBehavior0.h) {
                sideSheetBehavior0.a(1);
            }
        }
    }

    @Override  // O0.l
    public void onViewPositionChanged(View view0, int v, int v1, int v2, int v3) {
        SideSheetBehavior sideSheetBehavior0 = this.a;
        View view1 = sideSheetBehavior0.getCoplanarSiblingView();
        if(view1 != null) {
            ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view1.getLayoutParams();
            if(viewGroup$MarginLayoutParams0 != null) {
                sideSheetBehavior0.b.h0(viewGroup$MarginLayoutParams0, view0.getLeft(), view0.getRight());
                view1.setLayoutParams(viewGroup$MarginLayoutParams0);
            }
        }
        LinkedHashSet linkedHashSet0 = sideSheetBehavior0.x;
        if(!linkedHashSet0.isEmpty()) {
            float f = sideSheetBehavior0.b.f(v);
            for(Object object0: linkedHashSet0) {
                ((d)object0).onSlide(view0, f);
            }
        }
    }

    @Override  // O0.l
    public void onViewReleased(View view0, float f, float f1) {
        SideSheetBehavior sideSheetBehavior0 = this.a;
        int v = 3;
        if(!sideSheetBehavior0.b.N(f)) {
            if(!sideSheetBehavior0.b.c0(view0, f)) {
                if(f != 0.0f && Math.abs(f) > Math.abs(f1)) {
                    v = 5;
                }
                else {
                    int v1 = view0.getLeft();
                    if(Math.abs(v1 - sideSheetBehavior0.getExpandedOffset()) >= Math.abs(v1 - sideSheetBehavior0.b.D())) {
                        v = 5;
                    }
                }
            }
            else if(sideSheetBehavior0.b.S(f, f1) || sideSheetBehavior0.b.Q(view0)) {
                v = 5;
            }
        }
        sideSheetBehavior0.c(view0, v, true);
    }

    @Override  // O0.l
    public boolean tryCaptureView(View view0, int v) {
        return this.a.i == 1 ? false : this.a.r != null && this.a.r.get() == view0;
    }
}

