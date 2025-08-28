package androidx.recyclerview.widget;

import G0.u;
import G0.x;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.b;
import java.util.WeakHashMap;

public final class A1 extends b {
    public final B1 d;
    public final WeakHashMap e;

    public A1(B1 b10) {
        super();
        this.e = new WeakHashMap();
        this.d = b10;
    }

    @Override  // androidx.core.view.b
    public boolean dispatchPopulateAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        b b0 = (b)this.e.get(view0);
        return b0 == null ? super.dispatchPopulateAccessibilityEvent(view0, accessibilityEvent0) : b0.dispatchPopulateAccessibilityEvent(view0, accessibilityEvent0);
    }

    @Override  // androidx.core.view.b
    public x getAccessibilityNodeProvider(View view0) {
        b b0 = (b)this.e.get(view0);
        return b0 == null ? super.getAccessibilityNodeProvider(view0) : b0.getAccessibilityNodeProvider(view0);
    }

    @Override  // androidx.core.view.b
    public void onInitializeAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        b b0 = (b)this.e.get(view0);
        if(b0 != null) {
            b0.onInitializeAccessibilityEvent(view0, accessibilityEvent0);
            return;
        }
        super.onInitializeAccessibilityEvent(view0, accessibilityEvent0);
    }

    @Override  // androidx.core.view.b
    public void onInitializeAccessibilityNodeInfo(@SuppressLint({"InvalidNullabilityOverride"}) View view0, @SuppressLint({"InvalidNullabilityOverride"}) u u0) {
        B1 b10 = this.d;
        if(!b10.d.hasPendingAdapterUpdates()) {
            RecyclerView recyclerView0 = b10.d;
            if(recyclerView0.getLayoutManager() != null) {
                recyclerView0.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view0, u0);
                b b0 = (b)this.e.get(view0);
                if(b0 != null) {
                    b0.onInitializeAccessibilityNodeInfo(view0, u0);
                    return;
                }
                super.onInitializeAccessibilityNodeInfo(view0, u0);
                return;
            }
        }
        super.onInitializeAccessibilityNodeInfo(view0, u0);
    }

    @Override  // androidx.core.view.b
    public void onPopulateAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        b b0 = (b)this.e.get(view0);
        if(b0 != null) {
            b0.onPopulateAccessibilityEvent(view0, accessibilityEvent0);
            return;
        }
        super.onPopulateAccessibilityEvent(view0, accessibilityEvent0);
    }

    @Override  // androidx.core.view.b
    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup0, View view0, AccessibilityEvent accessibilityEvent0) {
        b b0 = (b)this.e.get(viewGroup0);
        return b0 == null ? super.onRequestSendAccessibilityEvent(viewGroup0, view0, accessibilityEvent0) : b0.onRequestSendAccessibilityEvent(viewGroup0, view0, accessibilityEvent0);
    }

    @Override  // androidx.core.view.b
    public boolean performAccessibilityAction(@SuppressLint({"InvalidNullabilityOverride"}) View view0, int v, @SuppressLint({"InvalidNullabilityOverride"}) Bundle bundle0) {
        B1 b10 = this.d;
        if(!b10.d.hasPendingAdapterUpdates()) {
            RecyclerView recyclerView0 = b10.d;
            if(recyclerView0.getLayoutManager() != null) {
                b b0 = (b)this.e.get(view0);
                if(b0 != null) {
                    return b0.performAccessibilityAction(view0, v, bundle0) ? true : recyclerView0.getLayoutManager().performAccessibilityActionForItem(view0, v, bundle0);
                }
                return super.performAccessibilityAction(view0, v, bundle0) ? true : recyclerView0.getLayoutManager().performAccessibilityActionForItem(view0, v, bundle0);
            }
        }
        return super.performAccessibilityAction(view0, v, bundle0);
    }

    @Override  // androidx.core.view.b
    public void sendAccessibilityEvent(View view0, int v) {
        b b0 = (b)this.e.get(view0);
        if(b0 != null) {
            b0.sendAccessibilityEvent(view0, v);
            return;
        }
        super.sendAccessibilityEvent(view0, v);
    }

    @Override  // androidx.core.view.b
    public void sendAccessibilityEventUnchecked(View view0, AccessibilityEvent accessibilityEvent0) {
        b b0 = (b)this.e.get(view0);
        if(b0 != null) {
            b0.sendAccessibilityEventUnchecked(view0, accessibilityEvent0);
            return;
        }
        super.sendAccessibilityEventUnchecked(view0, accessibilityEvent0);
    }
}

