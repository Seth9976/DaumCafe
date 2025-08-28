package G0;

import A6.a;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction;

public final class m {
    public static final m ACTION_ACCESSIBILITY_FOCUS;
    public static final m ACTION_CLEAR_ACCESSIBILITY_FOCUS;
    public static final m ACTION_CLEAR_FOCUS;
    public static final m ACTION_CLEAR_SELECTION;
    public static final m ACTION_CLICK;
    public static final m ACTION_COLLAPSE;
    public static final m ACTION_CONTEXT_CLICK;
    public static final m ACTION_COPY;
    public static final m ACTION_CUT;
    public static final m ACTION_DISMISS;
    public static final m ACTION_DRAG_CANCEL;
    public static final m ACTION_DRAG_DROP;
    public static final m ACTION_DRAG_START;
    public static final m ACTION_EXPAND;
    public static final m ACTION_FOCUS;
    public static final m ACTION_HIDE_TOOLTIP;
    public static final m ACTION_IME_ENTER;
    public static final m ACTION_LONG_CLICK;
    public static final m ACTION_MOVE_WINDOW;
    public static final m ACTION_NEXT_AT_MOVEMENT_GRANULARITY;
    public static final m ACTION_NEXT_HTML_ELEMENT;
    public static final m ACTION_PAGE_DOWN;
    public static final m ACTION_PAGE_LEFT;
    public static final m ACTION_PAGE_RIGHT;
    public static final m ACTION_PAGE_UP;
    public static final m ACTION_PASTE;
    public static final m ACTION_PRESS_AND_HOLD;
    public static final m ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY;
    public static final m ACTION_PREVIOUS_HTML_ELEMENT;
    public static final m ACTION_SCROLL_BACKWARD;
    public static final m ACTION_SCROLL_DOWN;
    public static final m ACTION_SCROLL_FORWARD;
    public static final m ACTION_SCROLL_IN_DIRECTION;
    public static final m ACTION_SCROLL_LEFT;
    public static final m ACTION_SCROLL_RIGHT;
    public static final m ACTION_SCROLL_TO_POSITION;
    public static final m ACTION_SCROLL_UP;
    public static final m ACTION_SELECT;
    public static final m ACTION_SET_PROGRESS;
    public static final m ACTION_SET_SELECTION;
    public static final m ACTION_SET_TEXT;
    public static final m ACTION_SHOW_ON_SCREEN;
    public static final m ACTION_SHOW_TEXT_SUGGESTIONS;
    public static final m ACTION_SHOW_TOOLTIP;
    public final Object a;
    public final int b;
    public final Class c;
    public final H d;

    static {
        AccessibilityNodeInfo.AccessibilityAction accessibilityNodeInfo$AccessibilityAction0 = null;
        m.ACTION_FOCUS = new m(1, null);
        m.ACTION_CLEAR_FOCUS = new m(2, null);
        m.ACTION_SELECT = new m(4, null);
        m.ACTION_CLEAR_SELECTION = new m(8, null);
        m.ACTION_CLICK = new m(16, null);
        m.ACTION_LONG_CLICK = new m(0x20, null);
        m.ACTION_ACCESSIBILITY_FOCUS = new m(0x40, null);
        m.ACTION_CLEAR_ACCESSIBILITY_FOCUS = new m(0x80, null);
        m.ACTION_NEXT_AT_MOVEMENT_GRANULARITY = new m(0x100, A.class);
        m.ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY = new m(0x200, A.class);
        m.ACTION_NEXT_HTML_ELEMENT = new m(0x400, B.class);
        m.ACTION_PREVIOUS_HTML_ELEMENT = new m(0x800, B.class);
        m.ACTION_SCROLL_FORWARD = new m(0x1000, null);
        m.ACTION_SCROLL_BACKWARD = new m(0x2000, null);
        m.ACTION_COPY = new m(0x4000, null);
        m.ACTION_PASTE = new m(0x8000, null);
        m.ACTION_CUT = new m(0x10000, null);
        m.ACTION_SET_SELECTION = new m(0x20000, F.class);
        m.ACTION_EXPAND = new m(0x40000, null);
        m.ACTION_COLLAPSE = new m(0x80000, null);
        m.ACTION_DISMISS = new m(0x100000, null);
        m.ACTION_SET_TEXT = new m(0x200000, G.class);
        int v = Build.VERSION.SDK_INT;
        m.ACTION_SHOW_ON_SCREEN = new m(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, 0x1020036, null, null, null);
        m.ACTION_SCROLL_TO_POSITION = new m(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, 0x1020037, null, null, D.class);
        m.ACTION_SCROLL_UP = new m(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, 0x1020038, null, null, null);
        m.ACTION_SCROLL_LEFT = new m(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, 0x1020039, null, null, null);
        m.ACTION_SCROLL_DOWN = new m(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, 0x102003A, null, null, null);
        m.ACTION_SCROLL_RIGHT = new m(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, 0x102003B, null, null, null);
        m.ACTION_PAGE_UP = new m((v < 29 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP), 0x1020046, null, null, null);
        m.ACTION_PAGE_DOWN = new m((v < 29 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN), 0x1020047, null, null, null);
        m.ACTION_PAGE_LEFT = new m((v < 29 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT), 0x1020048, null, null, null);
        m.ACTION_PAGE_RIGHT = new m((v < 29 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT), 0x1020049, null, null, null);
        m.ACTION_CONTEXT_CLICK = new m(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, 0x102003C, null, null, null);
        m.ACTION_SET_PROGRESS = new m(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, 0x102003D, null, null, E.class);
        m.ACTION_MOVE_WINDOW = new m(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, 0x1020042, null, null, C.class);
        m.ACTION_SHOW_TOOLTIP = new m(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP, 0x1020044, null, null, null);
        m.ACTION_HIDE_TOOLTIP = new m(AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP, 0x1020045, null, null, null);
        m.ACTION_PRESS_AND_HOLD = new m((v < 30 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD), 0x102004A, null, null, null);
        m.ACTION_IME_ENTER = new m((v < 30 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER), 0x1020054, null, null, null);
        m.ACTION_DRAG_START = new m((v < 0x20 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START), 0x1020055, null, null, null);
        m.ACTION_DRAG_DROP = new m((v < 0x20 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP), 0x1020056, null, null, null);
        m.ACTION_DRAG_CANCEL = new m((v < 0x20 ? null : AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL), 0x1020057, null, null, null);
        m.ACTION_SHOW_TEXT_SUGGESTIONS = new m((v < 33 ? null : a.n()), 0x1020058, null, null, null);
        if(v >= 34) {
            accessibilityNodeInfo$AccessibilityAction0 = p.getActionScrollInDirection();
        }
        m.ACTION_SCROLL_IN_DIRECTION = new m(accessibilityNodeInfo$AccessibilityAction0, 0x102005E, null, null, null);
    }

    public m(int v, CharSequence charSequence0) {
        this(null, v, charSequence0, null, null);
    }

    public m(int v, CharSequence charSequence0, H h0) {
        this(null, v, charSequence0, h0, null);
    }

    public m(int v, Class class0) {
        this(null, v, null, null, class0);
    }

    public m(Object object0, int v, CharSequence charSequence0, H h0, Class class0) {
        super();
        this.b = v;
        this.d = h0;
        this.a = object0 == null ? new AccessibilityNodeInfo.AccessibilityAction(v, charSequence0) : object0;
        this.c = class0;
    }

    public m createReplacementAction(CharSequence charSequence0, H h0) {
        return new m(null, this.b, charSequence0, h0, this.c);
    }

    @Override
    public boolean equals(Object object0) {
        if(!(object0 instanceof m)) {
            return false;
        }
        Object object1 = ((m)object0).a;
        return this.a == null ? object1 == null : this.a.equals(object1);
    }

    public int getId() {
        return ((AccessibilityNodeInfo.AccessibilityAction)this.a).getId();
    }

    public CharSequence getLabel() {
        return ((AccessibilityNodeInfo.AccessibilityAction)this.a).getLabel();
    }

    @Override
    public int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    public boolean perform(View view0, Bundle bundle0) {
        z z1;
        H h0 = this.d;
        if(h0 != null) {
            Class class0 = this.c;
            z z0 = null;
            if(class0 != null) {
                try {
                    z1 = (z)class0.getDeclaredConstructor(null).newInstance(null);
                }
                catch(Exception exception0) {
                    Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (class0 == null ? "null" : class0.getName()), exception0);
                    return h0.perform(view0, z0);
                }
                try {
                    z1.setBundle(bundle0);
                    return h0.perform(view0, z1);
                }
                catch(Exception exception0) {
                    z0 = z1;
                }
                Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (class0 == null ? "null" : class0.getName()), exception0);
                return h0.perform(view0, z0);
            }
            return h0.perform(view0, null);
        }
        return false;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("AccessibilityActionCompat: ");
        String s = u.b(this.b);
        if(s.equals("ACTION_UNKNOWN") && this.getLabel() != null) {
            s = this.getLabel().toString();
        }
        stringBuilder0.append(s);
        return stringBuilder0.toString();
    }
}

