package androidx.core.view;

import G0.m;
import G0.u;
import G0.x;
import android.os.Bundle;
import android.view.View.AccessibilityDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.Collections;
import java.util.List;
import r0.e;

public final class a extends View.AccessibilityDelegate {
    public final b a;

    public a(b b0) {
        super();
        this.a = b0;
    }

    @Override  // android.view.View$AccessibilityDelegate
    public boolean dispatchPopulateAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        return this.a.dispatchPopulateAccessibilityEvent(view0, accessibilityEvent0);
    }

    @Override  // android.view.View$AccessibilityDelegate
    public AccessibilityNodeProvider getAccessibilityNodeProvider(View view0) {
        x x0 = this.a.getAccessibilityNodeProvider(view0);
        return x0 == null ? null : ((AccessibilityNodeProvider)x0.getProvider());
    }

    @Override  // android.view.View$AccessibilityDelegate
    public void onInitializeAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        this.a.onInitializeAccessibilityEvent(view0, accessibilityEvent0);
    }

    @Override  // android.view.View$AccessibilityDelegate
    public void onInitializeAccessibilityNodeInfo(View view0, AccessibilityNodeInfo accessibilityNodeInfo0) {
        u u0 = u.wrap(accessibilityNodeInfo0);
        u0.setScreenReaderFocusable(G0.isScreenReaderFocusable(view0));
        u0.setHeading(G0.isAccessibilityHeading(view0));
        u0.setPaneTitle(G0.getAccessibilityPaneTitle(view0));
        u0.setStateDescription(G0.getStateDescription(view0));
        this.a.onInitializeAccessibilityNodeInfo(view0, u0);
        u0.addSpansToExtras(accessibilityNodeInfo0.getText(), view0);
        List list0 = (List)view0.getTag(e.tag_accessibility_actions);
        if(list0 == null) {
            list0 = Collections.emptyList();
        }
        for(int v = 0; v < list0.size(); ++v) {
            u0.addAction(((m)list0.get(v)));
        }
    }

    @Override  // android.view.View$AccessibilityDelegate
    public void onPopulateAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        this.a.onPopulateAccessibilityEvent(view0, accessibilityEvent0);
    }

    @Override  // android.view.View$AccessibilityDelegate
    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup0, View view0, AccessibilityEvent accessibilityEvent0) {
        return this.a.onRequestSendAccessibilityEvent(viewGroup0, view0, accessibilityEvent0);
    }

    @Override  // android.view.View$AccessibilityDelegate
    public boolean performAccessibilityAction(View view0, int v, Bundle bundle0) {
        return this.a.performAccessibilityAction(view0, v, bundle0);
    }

    @Override  // android.view.View$AccessibilityDelegate
    public void sendAccessibilityEvent(View view0, int v) {
        this.a.sendAccessibilityEvent(view0, v);
    }

    @Override  // android.view.View$AccessibilityDelegate
    public void sendAccessibilityEventUnchecked(View view0, AccessibilityEvent accessibilityEvent0) {
        this.a.sendAccessibilityEventUnchecked(view0, accessibilityEvent0);
    }
}

