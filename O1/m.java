package O1;

import G0.r;
import G0.u;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.n1;
import androidx.recyclerview.widget.v1;
import androidx.viewpager2.widget.ViewPager2;

public final class m extends LinearLayoutManager {
    public final ViewPager2 a;

    public m(ViewPager2 viewPager20, Context context0) {
        this.a = viewPager20;
        super(context0);
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public final void calculateExtraLayoutSpace(v1 v10, int[] arr_v) {
        ViewPager2 viewPager20 = this.a;
        int v = viewPager20.getOffscreenPageLimit();
        if(v == -1) {
            super.calculateExtraLayoutSpace(v10, arr_v);
            return;
        }
        int v1 = viewPager20.getPageSize() * v;
        arr_v[0] = v1;
        arr_v[1] = v1;
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onInitializeAccessibilityNodeInfo(n1 n10, v1 v10, u u0) {
        super.onInitializeAccessibilityNodeInfo(n10, v10, u0);
        this.a.u.getClass();
    }

    @Override  // androidx.recyclerview.widget.f1
    public void onInitializeAccessibilityNodeInfoForItem(n1 n10, v1 v10, View view0, u u0) {
        ViewPager2 viewPager20 = this.a.u.d;
        int v = 0;
        int v1 = viewPager20.getOrientation() == 1 ? viewPager20.h.getPosition(view0) : 0;
        if(viewPager20.getOrientation() == 0) {
            v = viewPager20.h.getPosition(view0);
        }
        u0.setCollectionItemInfo(r.obtain(v1, 1, v, 1, false, false));
    }

    @Override  // androidx.recyclerview.widget.f1
    public boolean performAccessibilityAction(n1 n10, v1 v10, int v, Bundle bundle0) {
        this.a.u.getClass();
        return super.performAccessibilityAction(n10, v10, v, bundle0);
    }

    @Override  // androidx.recyclerview.widget.f1
    public boolean requestChildRectangleOnScreen(RecyclerView recyclerView0, View view0, Rect rect0, boolean z, boolean z1) {
        return false;
    }
}

