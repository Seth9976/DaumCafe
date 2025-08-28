package O1;

import G0.m;
import G0.u;
import android.os.Bundle;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.G0;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

public final class r {
    public final o a;
    public final p b;
    public q c;
    public final ViewPager2 d;

    public r(ViewPager2 viewPager20) {
        super();
        this.d = viewPager20;
        this.a = new o(this);
        this.b = new p(this);
    }

    public final void a() {
        ViewPager2 viewPager20 = this.d;
        int v = 0x1020048;
        G0.removeAccessibilityAction(viewPager20, 0x1020048);
        G0.removeAccessibilityAction(viewPager20, 0x1020049);
        G0.removeAccessibilityAction(viewPager20, 0x1020046);
        G0.removeAccessibilityAction(viewPager20, 0x1020047);
        if(viewPager20.getAdapter() == null) {
            return;
        }
        int v1 = viewPager20.getAdapter().getItemCount();
        if(v1 == 0) {
            return;
        }
        if(!viewPager20.isUserInputEnabled()) {
            return;
        }
        p p0 = this.b;
        o o0 = this.a;
        if(viewPager20.getOrientation() == 0) {
            boolean z = viewPager20.h.getLayoutDirection() == 1;
            if(z) {
                v = 0x1020049;
            }
            if(viewPager20.e < v1 - 1) {
                G0.replaceAccessibilityAction(viewPager20, new m((z ? 0x1020048 : 0x1020049), null), null, o0);
            }
            if(viewPager20.e > 0) {
                G0.replaceAccessibilityAction(viewPager20, new m(v, null), null, p0);
            }
        }
        else {
            if(viewPager20.e < v1 - 1) {
                G0.replaceAccessibilityAction(viewPager20, new m(0x1020047, null), null, o0);
            }
            if(viewPager20.e > 0) {
                G0.replaceAccessibilityAction(viewPager20, new m(0x1020046, null), null, p0);
            }
        }
    }

    public boolean handlesGetAccessibilityClassName() [...] // Inlined contents

    public boolean handlesPerformAccessibilityAction(int v, Bundle bundle0) {
        return v == 0x1000 || v == 0x2000;
    }

    public void onAttachAdapter(Q0 q00) {
        this.a();
        if(q00 != null) {
            q00.registerAdapterDataObserver(this.c);
        }
    }

    public void onDetachAdapter(Q0 q00) {
        if(q00 != null) {
            q00.unregisterAdapterDataObserver(this.c);
        }
    }

    public String onGetAccessibilityClassName() {
        return "androidx.viewpager.widget.ViewPager";
    }

    public void onInitialize(c c0, RecyclerView recyclerView0) {
        recyclerView0.setImportantForAccessibility(2);
        this.c = new q(this);
        ViewPager2 viewPager20 = this.d;
        if(viewPager20.getImportantForAccessibility() == 0) {
            viewPager20.setImportantForAccessibility(1);
        }
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
        int v1;
        int v;
        u u0 = u.wrap(accessibilityNodeInfo0);
        ViewPager2 viewPager20 = this.d;
        if(viewPager20.getAdapter() == null) {
            v = 0;
            v1 = 0;
        }
        else if(viewPager20.getOrientation() == 1) {
            v = viewPager20.getAdapter().getItemCount();
            v1 = 1;
        }
        else {
            v1 = viewPager20.getAdapter().getItemCount();
            v = 1;
        }
        u0.setCollectionInfo(G0.q.obtain(v, v1, false, 0));
        Q0 q00 = viewPager20.getAdapter();
        if(q00 != null) {
            int v2 = q00.getItemCount();
            if(v2 != 0 && viewPager20.isUserInputEnabled()) {
                if(viewPager20.e > 0) {
                    u0.addAction(0x2000);
                }
                if(viewPager20.e < v2 - 1) {
                    u0.addAction(0x1000);
                }
                u0.setScrollable(true);
            }
        }
    }

    public boolean onPerformAccessibilityAction(int v, Bundle bundle0) {
        if(!this.handlesPerformAccessibilityAction(v, bundle0)) {
            throw new IllegalStateException();
        }
        ViewPager2 viewPager20 = this.d;
        int v1 = v == 0x2000 ? viewPager20.getCurrentItem() - 1 : viewPager20.getCurrentItem() + 1;
        if(viewPager20.isUserInputEnabled()) {
            viewPager20.c(v1, true);
        }
        return true;
    }

    public void onRestorePendingState() {
        this.a();
    }

    public void onRvInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        accessibilityEvent0.setSource(this.d);
        accessibilityEvent0.setClassName(this.onGetAccessibilityClassName());
    }

    public void onSetLayoutDirection() {
        this.a();
    }

    public void onSetNewCurrentItem() {
        this.a();
    }

    public void onSetOrientation() {
        this.a();
    }

    public void onSetUserInputEnabled() {
        this.a();
    }
}

