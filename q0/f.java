package q0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

public final class f extends ViewGroup.MarginLayoutParams {
    public c a;
    public int anchorGravity;
    public boolean b;
    public int c;
    public int d;
    public int dodgeInsetEdges;
    public int e;
    public View f;
    public View g;
    public int gravity;
    public boolean h;
    public boolean i;
    public int insetEdge;
    public boolean j;
    public boolean k;
    public int keyline;
    public final Rect l;
    public Object m;

    public f(int v, int v1) {
        super(v, v1);
        this.b = false;
        this.gravity = 0;
        this.anchorGravity = 0;
        this.keyline = -1;
        this.c = -1;
        this.insetEdge = 0;
        this.dodgeInsetEdges = 0;
        this.l = new Rect();
    }

    public f(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        c c0;
        this.b = false;
        this.gravity = 0;
        this.anchorGravity = 0;
        this.keyline = -1;
        this.c = -1;
        this.insetEdge = 0;
        this.dodgeInsetEdges = 0;
        this.l = new Rect();
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, p0.c.CoordinatorLayout_Layout);
        this.gravity = typedArray0.getInteger(p0.c.CoordinatorLayout_Layout_android_layout_gravity, 0);
        this.c = typedArray0.getResourceId(p0.c.CoordinatorLayout_Layout_layout_anchor, -1);
        this.anchorGravity = typedArray0.getInteger(p0.c.CoordinatorLayout_Layout_layout_anchorGravity, 0);
        this.keyline = typedArray0.getInteger(p0.c.CoordinatorLayout_Layout_layout_keyline, -1);
        this.insetEdge = typedArray0.getInt(p0.c.CoordinatorLayout_Layout_layout_insetEdge, 0);
        this.dodgeInsetEdges = typedArray0.getInt(p0.c.CoordinatorLayout_Layout_layout_dodgeInsetEdges, 0);
        boolean z = typedArray0.hasValue(p0.c.CoordinatorLayout_Layout_layout_behavior);
        this.b = z;
        if(z) {
            String s = typedArray0.getString(p0.c.CoordinatorLayout_Layout_layout_behavior);
            if(TextUtils.isEmpty(s)) {
                c0 = null;
            }
            else {
                if(s.startsWith(".")) {
                    s = context0.getPackageName() + s;
                }
                else if(s.indexOf(46) < 0) {
                    String s1 = CoordinatorLayout.v;
                    if(!TextUtils.isEmpty(s1)) {
                        s = s1 + '.' + s;
                    }
                }
                try {
                    ThreadLocal threadLocal0 = CoordinatorLayout.x;
                    Map map0 = (Map)threadLocal0.get();
                    if(map0 == null) {
                        map0 = new HashMap();
                        threadLocal0.set(map0);
                    }
                    Constructor constructor0 = (Constructor)map0.get(s);
                    if(constructor0 == null) {
                        constructor0 = Class.forName(s, false, context0.getClassLoader()).getConstructor(CoordinatorLayout.w);
                        constructor0.setAccessible(true);
                        map0.put(s, constructor0);
                    }
                    c0 = (c)constructor0.newInstance(context0, attributeSet0);
                    goto label_44;
                }
                catch(Exception exception0) {
                }
                throw new RuntimeException("Could not inflate Behavior subclass " + s, exception0);
            }
        label_44:
            this.a = c0;
        }
        typedArray0.recycle();
        c c1 = this.a;
        if(c1 != null) {
            c1.onAttachedToLayoutParams(this);
        }
    }

    public f(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        super(viewGroup$LayoutParams0);
        this.b = false;
        this.gravity = 0;
        this.anchorGravity = 0;
        this.keyline = -1;
        this.c = -1;
        this.insetEdge = 0;
        this.dodgeInsetEdges = 0;
        this.l = new Rect();
    }

    public f(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        super(viewGroup$MarginLayoutParams0);
        this.b = false;
        this.gravity = 0;
        this.anchorGravity = 0;
        this.keyline = -1;
        this.c = -1;
        this.insetEdge = 0;
        this.dodgeInsetEdges = 0;
        this.l = new Rect();
    }

    public f(f f0) {
        super(f0);
        this.b = false;
        this.gravity = 0;
        this.anchorGravity = 0;
        this.keyline = -1;
        this.c = -1;
        this.insetEdge = 0;
        this.dodgeInsetEdges = 0;
        this.l = new Rect();
    }

    public final boolean a(int v) {
        switch(v) {
            case 0: {
                return this.i;
            }
            case 1: {
                return this.j;
            }
            default: {
                return false;
            }
        }
    }

    public int getAnchorId() {
        return this.c;
    }

    public c getBehavior() {
        return this.a;
    }

    public void setAnchorId(int v) {
        this.g = null;
        this.f = null;
        this.c = v;
    }

    public void setBehavior(c c0) {
        c c1 = this.a;
        if(c1 != c0) {
            if(c1 != null) {
                c1.onDetachedFromLayoutParams();
            }
            this.a = c0;
            this.m = null;
            this.b = true;
            if(c0 != null) {
                c0.onAttachedToLayoutParams(this);
            }
        }
    }
}

