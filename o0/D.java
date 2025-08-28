package O0;

import G0.u;
import G0.x;
import G0.y;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.collection.A0;
import androidx.core.view.G0;
import androidx.core.view.b;
import java.util.ArrayList;

public abstract class d extends b {
    public static final int HOST_ID = -1;
    public static final int INVALID_ID = 0x80000000;
    public final Rect d;
    public final Rect e;
    public final Rect f;
    public final int[] g;
    public final AccessibilityManager h;
    public final View i;
    public c j;
    public int k;
    public int l;
    public int m;
    public static final Rect n;
    public static final a o;
    public static final O0.b p;

    static {
        d.n = new Rect(0x7FFFFFFF, 0x7FFFFFFF, 0x80000000, 0x80000000);
        d.o = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        d.p = new O0.b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public d(View view0) {
        super();
        this.d = new Rect();
        this.e = new Rect();
        this.f = new Rect();
        this.g = new int[2];
        this.k = 0x80000000;
        this.l = 0x80000000;
        this.m = 0x80000000;
        if(view0 == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.i = view0;
        this.h = (AccessibilityManager)view0.getContext().getSystemService("accessibility");
        view0.setFocusable(true);
        if(G0.getImportantForAccessibility(view0) == 0) {
            G0.setImportantForAccessibility(view0, 1);
        }
    }

    public final AccessibilityEvent a(int v, int v1) {
        View view0 = this.i;
        if(v != -1) {
            AccessibilityEvent accessibilityEvent0 = AccessibilityEvent.obtain(v1);
            u u0 = this.f(v);
            accessibilityEvent0.getText().add(u0.getText());
            accessibilityEvent0.setContentDescription(u0.getContentDescription());
            accessibilityEvent0.setScrollable(u0.isScrollable());
            accessibilityEvent0.setPassword(u0.isPassword());
            accessibilityEvent0.setEnabled(u0.isEnabled());
            accessibilityEvent0.setChecked(u0.isChecked());
            if(accessibilityEvent0.getText().isEmpty() && accessibilityEvent0.getContentDescription() == null) {
                throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
            }
            accessibilityEvent0.setClassName(u0.getClassName());
            y.setSource(accessibilityEvent0, view0, v);
            accessibilityEvent0.setPackageName(view0.getContext().getPackageName());
            return accessibilityEvent0;
        }
        AccessibilityEvent accessibilityEvent1 = AccessibilityEvent.obtain(v1);
        view0.onInitializeAccessibilityEvent(accessibilityEvent1);
        return accessibilityEvent1;
    }

    public final u b(int v) {
        u u0 = u.obtain();
        u0.setEnabled(true);
        u0.setFocusable(true);
        u0.setClassName("android.view.View");
        Rect rect0 = d.n;
        u0.setBoundsInParent(rect0);
        u0.setBoundsInScreen(rect0);
        View view0 = this.i;
        u0.setParent(view0);
        this.i(v, u0);
        if(u0.getText() == null && u0.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect1 = this.e;
        u0.getBoundsInParent(rect1);
        if(rect1.equals(rect0)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int v1 = u0.getActions();
        if((v1 & 0x40) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if((v1 & 0x80) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        u0.setPackageName(view0.getContext().getPackageName());
        u0.setSource(view0, v);
        if(this.k == v) {
            u0.setAccessibilityFocused(true);
            u0.addAction(0x80);
        }
        else {
            u0.setAccessibilityFocused(false);
            u0.addAction(0x40);
        }
        boolean z = this.l == v;
        if(z) {
            u0.addAction(2);
        }
        else if(u0.isFocusable()) {
            u0.addAction(1);
        }
        u0.setFocused(z);
        int[] arr_v = this.g;
        view0.getLocationOnScreen(arr_v);
        Rect rect2 = this.d;
        u0.getBoundsInScreen(rect2);
        if(rect2.equals(rect0)) {
            u0.getBoundsInParent(rect2);
            if(u0.mParentVirtualDescendantId != -1) {
                u u1 = u.obtain();
                for(int v2 = u0.mParentVirtualDescendantId; v2 != -1; v2 = u1.mParentVirtualDescendantId) {
                    u1.setParent(view0, -1);
                    u1.setBoundsInParent(rect0);
                    this.i(v2, u1);
                    u1.getBoundsInParent(rect1);
                    rect2.offset(rect1.left, rect1.top);
                }
                u1.recycle();
            }
            rect2.offset(arr_v[0] - view0.getScrollX(), arr_v[1] - view0.getScrollY());
        }
        Rect rect3 = this.f;
        if(view0.getLocalVisibleRect(rect3)) {
            rect3.offset(arr_v[0] - view0.getScrollX(), arr_v[1] - view0.getScrollY());
            if(rect2.intersect(rect3)) {
                u0.setBoundsInScreen(rect2);
                if(!rect2.isEmpty() && view0.getWindowVisibility() == 0) {
                    for(ViewParent viewParent0 = view0.getParent(); true; viewParent0 = ((View)viewParent0).getParent()) {
                        if(!(viewParent0 instanceof View)) {
                            if(viewParent0 == null) {
                                break;
                            }
                            u0.setVisibleToUser(true);
                            break;
                        }
                        if(((View)viewParent0).getAlpha() <= 0.0f || ((View)viewParent0).getVisibility() != 0) {
                            break;
                        }
                    }
                }
            }
        }
        return u0;
    }

    public abstract int c(float arg1, float arg2);

    public final boolean clearKeyboardFocusForVirtualView(int v) {
        if(this.l != v) {
            return false;
        }
        this.l = 0x80000000;
        this.j(v, false);
        this.sendEventForVirtualView(v, 8);
        return true;
    }

    public abstract void d(ArrayList arg1);

    public final boolean dispatchHoverEvent(MotionEvent motionEvent0) {
        if(this.h.isEnabled() && this.h.isTouchExplorationEnabled()) {
            switch(motionEvent0.getAction()) {
                case 7: 
                case 9: {
                    int v = this.c(motionEvent0.getX(), motionEvent0.getY());
                    int v1 = this.m;
                    if(v1 != v) {
                        this.m = v;
                        this.sendEventForVirtualView(v, 0x80);
                        this.sendEventForVirtualView(v1, 0x100);
                    }
                    return v != 0x80000000;
                }
                case 10: {
                    int v2 = this.m;
                    if(v2 != 0x80000000) {
                        this.m = 0x80000000;
                        this.sendEventForVirtualView(0x80000000, 0x80);
                        this.sendEventForVirtualView(v2, 0x100);
                        return true;
                    }
                    return false;
                }
                default: {
                    return false;
                }
            }
        }
        return false;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent0) {
        int v = 0;
        if(keyEvent0.getAction() != 1) {
            int v1 = 66;
            int v2 = keyEvent0.getKeyCode();
            switch(v2) {
                case 19: 
                case 20: 
                case 21: 
                case 22: {
                    if(keyEvent0.hasNoModifiers()) {
                        switch(v2) {
                            case 19: {
                                v1 = 33;
                                break;
                            }
                            case 21: {
                                v1 = 17;
                                break;
                            }
                            case 22: {
                                break;
                            }
                            default: {
                                v1 = 130;
                            }
                        }
                        int v3 = keyEvent0.getRepeatCount();
                        boolean z;
                        for(z = false; v < v3 + 1 && this.e(v1, null); z = true) {
                            ++v;
                        }
                        return z;
                    }
                    break;
                }
                case 61: {
                    if(keyEvent0.hasNoModifiers()) {
                        return this.e(2, null) != 0;
                    }
                    if(keyEvent0.hasModifiers(1)) {
                        v = this.e(1, null);
                    }
                    break;
                }
                case 23: 
                case 66: {
                    if(keyEvent0.hasNoModifiers() && keyEvent0.getRepeatCount() == 0) {
                        int v4 = this.l;
                        if(v4 != 0x80000000) {
                            this.g(v4, 16);
                        }
                        return true;
                    }
                    break;
                }
                default: {
                    return false;
                }
            }
        }
        return v != 0;
    }

    public final boolean e(int v, Rect rect0) {
        u u2;
        ArrayList arrayList0 = new ArrayList();
        this.d(arrayList0);
        A0 a00 = new A0();
        for(int v1 = 0; v1 < arrayList0.size(); ++v1) {
            u u0 = this.b(((int)(((Integer)arrayList0.get(v1)))));
            a00.put(((int)(((Integer)arrayList0.get(v1)))), u0);
        }
        int v2 = 0x80000000;
        u u1 = this.l == 0x80000000 ? null : ((u)a00.get(this.l));
        a a0 = d.o;
        O0.b b0 = d.p;
        View view0 = this.i;
        if(v == 1 || v == 2) {
            u2 = (u)h.findNextFocusInRelativeDirection(a00, b0, a0, u1, v, G0.getLayoutDirection(view0) == 1, false);
        }
        else {
            if(v != 17 && v != 33 && v != 66 && v != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect1 = new Rect();
            int v3 = this.l;
            if(v3 != 0x80000000) {
                this.f(v3).getBoundsInParent(rect1);
            }
            else if(rect0 == null) {
                int v4 = view0.getWidth();
                int v5 = view0.getHeight();
                switch(v) {
                    case 17: {
                        rect1.set(v4, 0, v4, v5);
                        break;
                    }
                    case 33: {
                        rect1.set(0, v5, v4, v5);
                        break;
                    }
                    case 66: {
                        rect1.set(-1, 0, -1, v5);
                        break;
                    }
                    case 130: {
                        rect1.set(0, -1, v4, -1);
                        break;
                    }
                    default: {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                }
            }
            else {
                rect1.set(rect0);
            }
            u2 = (u)h.findNextFocusInAbsoluteDirection(a00, b0, a0, u1, rect1, v);
        }
        if(u2 != null) {
            v2 = a00.keyAt(a00.indexOfValue(u2));
        }
        return this.requestKeyboardFocusForVirtualView(v2);
    }

    public final u f(int v) {
        if(v == -1) {
            View view0 = this.i;
            u u0 = u.obtain(view0);
            G0.onInitializeAccessibilityNodeInfo(view0, u0);
            ArrayList arrayList0 = new ArrayList();
            this.d(arrayList0);
            if(u0.getChildCount() > 0 && arrayList0.size() > 0) {
                throw new RuntimeException("Views cannot have both real and virtual children");
            }
            int v1 = arrayList0.size();
            for(int v2 = 0; v2 < v1; ++v2) {
                u0.addChild(view0, ((int)(((Integer)arrayList0.get(v2)))));
            }
            return u0;
        }
        return this.b(v);
    }

    public abstract boolean g(int arg1, int arg2);

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.k;
    }

    @Override  // androidx.core.view.b
    public x getAccessibilityNodeProvider(View view0) {
        if(this.j == null) {
            this.j = new c(this);
        }
        return this.j;
    }

    @Deprecated
    public int getFocusedVirtualView() {
        return this.getAccessibilityFocusedVirtualViewId();
    }

    public final int getKeyboardFocusedVirtualViewId() {
        return this.l;
    }

    public void h(u u0) {
    }

    public abstract void i(int arg1, u arg2);

    public final void invalidateRoot() {
        this.invalidateVirtualView(-1, 1);
    }

    public final void invalidateVirtualView(int v) {
        this.invalidateVirtualView(v, 0);
    }

    public final void invalidateVirtualView(int v, int v1) {
        if(v != 0x80000000 && this.h.isEnabled()) {
            View view0 = this.i;
            ViewParent viewParent0 = view0.getParent();
            if(viewParent0 != null) {
                AccessibilityEvent accessibilityEvent0 = this.a(v, 0x800);
                G0.c.setContentChangeTypes(accessibilityEvent0, v1);
                viewParent0.requestSendAccessibilityEvent(view0, accessibilityEvent0);
            }
        }
    }

    public void j(int v, boolean z) {
    }

    public final void onFocusChanged(boolean z, int v, Rect rect0) {
        int v1 = this.l;
        if(v1 != 0x80000000) {
            this.clearKeyboardFocusForVirtualView(v1);
        }
        if(z) {
            this.e(v, rect0);
        }
    }

    @Override  // androidx.core.view.b
    public void onInitializeAccessibilityEvent(View view0, AccessibilityEvent accessibilityEvent0) {
        super.onInitializeAccessibilityEvent(view0, accessibilityEvent0);
    }

    @Override  // androidx.core.view.b
    public void onInitializeAccessibilityNodeInfo(View view0, u u0) {
        super.onInitializeAccessibilityNodeInfo(view0, u0);
        this.h(u0);
    }

    public final boolean requestKeyboardFocusForVirtualView(int v) {
        if(!this.i.isFocused() && !this.i.requestFocus()) {
            return false;
        }
        int v1 = this.l;
        if(v1 == v) {
            return false;
        }
        if(v1 != 0x80000000) {
            this.clearKeyboardFocusForVirtualView(v1);
        }
        if(v == 0x80000000) {
            return false;
        }
        this.l = v;
        this.j(v, true);
        this.sendEventForVirtualView(v, 8);
        return true;
    }

    public final boolean sendEventForVirtualView(int v, int v1) {
        if(v != 0x80000000 && this.h.isEnabled()) {
            ViewParent viewParent0 = this.i.getParent();
            return viewParent0 == null ? false : viewParent0.requestSendAccessibilityEvent(this.i, this.a(v, v1));
        }
        return false;
    }
}

