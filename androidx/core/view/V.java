package androidx.core.view;

import android.graphics.Rect;
import android.os.Build.VERSION;
import android.view.DisplayCutout;
import java.util.ArrayList;
import java.util.List;
import x0.f;

public final class v {
    public final DisplayCutout a;

    public v(Rect rect0, List list0) {
        this(s.a(rect0, list0));
    }

    public v(DisplayCutout displayCutout0) {
        super();
        this.a = displayCutout0;
    }

    public v(f f0, Rect rect0, Rect rect1, Rect rect2, Rect rect3, f f1) {
        DisplayCutout displayCutout0;
        int v = Build.VERSION.SDK_INT;
        if(v >= 30) {
            displayCutout0 = u.a(f0.toPlatformInsets(), rect0, rect1, rect2, rect3, f1.toPlatformInsets());
        }
        else if(v >= 29) {
            displayCutout0 = t.a(f0.toPlatformInsets(), rect0, rect1, rect2, rect3);
        }
        else {
            Rect rect4 = new Rect(f0.left, f0.top, f0.right, f0.bottom);
            ArrayList arrayList0 = new ArrayList();
            if(rect0 != null) {
                arrayList0.add(rect0);
            }
            if(rect1 != null) {
                arrayList0.add(rect1);
            }
            if(rect2 != null) {
                arrayList0.add(rect2);
            }
            if(rect3 != null) {
                arrayList0.add(rect3);
            }
            displayCutout0 = s.a(rect4, arrayList0);
        }
        this(displayCutout0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return v.class == class0 ? androidx.core.util.f.equals(this.a, ((v)object0).a) : false;
        }
        return false;
    }

    public List getBoundingRects() {
        return s.b(this.a);
    }

    public int getSafeInsetBottom() {
        return s.c(this.a);
    }

    public int getSafeInsetLeft() {
        return s.d(this.a);
    }

    public int getSafeInsetRight() {
        return s.e(this.a);
    }

    public int getSafeInsetTop() {
        return s.f(this.a);
    }

    public f getWaterfallInsets() {
        return Build.VERSION.SDK_INT < 30 ? f.NONE : f.toCompatInsets(u.b(this.a));
    }

    @Override
    public int hashCode() {
        return this.a == null ? 0 : this.a.hashCode();
    }

    @Override
    public String toString() {
        return "DisplayCutoutCompat{" + this.a + "}";
    }
}

