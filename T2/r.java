package T2;

import U2.j;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewTreeObserver;
import com.bumptech.glide.m;
import com.bumptech.glide.request.e;
import com.bumptech.glide.request.k;
import java.util.ArrayList;

public abstract class r extends a {
    public final View c;
    public final q d;
    public o e;
    public boolean f;
    public boolean g;
    public static boolean h;
    public static int i;

    static {
        r.i = m.glide_custom_view_target_tag;
    }

    public r(View view0) {
        super();
        this.c = (View)W2.r.checkNotNull(view0);
        this.d = new q(view0);
    }

    @Deprecated
    public r(View view0, boolean z) {
        this(view0);
        if(z) {
            this.waitForLayout();
        }
    }

    public final r clearOnDetach() {
        if(this.e != null) {
            return this;
        }
        o o0 = new o(this);
        this.e = o0;
        if(!this.g) {
            this.c.addOnAttachStateChangeListener(o0);
            this.g = true;
        }
        return this;
    }

    @Override  // T2.a
    public e getRequest() {
        Object object0 = this.c.getTag(r.i);
        if(object0 != null) {
            if(!(object0 instanceof e)) {
                throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
            }
            return (e)object0;
        }
        return null;
    }

    @Override  // T2.a
    public void getSize(T2.m m0) {
        q q0 = this.d;
        int v = q0.a.getPaddingLeft();
        int v1 = q0.a.getPaddingRight();
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = q0.a.getLayoutParams();
        int v2 = 0;
        int v3 = viewGroup$LayoutParams0 == null ? 0 : viewGroup$LayoutParams0.width;
        int v4 = q0.a(q0.a.getWidth(), v3, v1 + v);
        View view0 = q0.a;
        int v5 = view0.getPaddingTop();
        int v6 = view0.getPaddingBottom();
        ViewGroup.LayoutParams viewGroup$LayoutParams1 = view0.getLayoutParams();
        if(viewGroup$LayoutParams1 != null) {
            v2 = viewGroup$LayoutParams1.height;
        }
        int v7 = q0.a(view0.getHeight(), v2, v6 + v5);
        if((v4 > 0 || v4 == 0x80000000) && (v7 > 0 || v7 == 0x80000000)) {
            ((k)m0).onSizeReady(v4, v7);
        }
        else {
            ArrayList arrayList0 = q0.b;
            if(!arrayList0.contains(m0)) {
                arrayList0.add(m0);
            }
            if(q0.d == null) {
                ViewTreeObserver viewTreeObserver0 = view0.getViewTreeObserver();
                p p0 = new p(q0);
                q0.d = p0;
                viewTreeObserver0.addOnPreDrawListener(p0);
            }
        }
    }

    public View getView() {
        return this.c;
    }

    @Override  // T2.a
    public void onLoadCleared(Drawable drawable0) {
        super.onLoadCleared(drawable0);
        q q0 = this.d;
        ViewTreeObserver viewTreeObserver0 = q0.a.getViewTreeObserver();
        if(viewTreeObserver0.isAlive()) {
            viewTreeObserver0.removeOnPreDrawListener(q0.d);
        }
        q0.d = null;
        q0.b.clear();
        if(!this.f) {
            o o0 = this.e;
            if(o0 != null && this.g) {
                this.c.removeOnAttachStateChangeListener(o0);
                this.g = false;
            }
        }
    }

    @Override  // T2.a
    public void onLoadStarted(Drawable drawable0) {
        super.onLoadStarted(drawable0);
        o o0 = this.e;
        if(o0 != null && !this.g) {
            this.c.addOnAttachStateChangeListener(o0);
            this.g = true;
        }
    }

    @Override  // T2.a
    public abstract void onResourceReady(Object arg1, j arg2);

    @Override  // T2.a
    public void removeCallback(T2.m m0) {
        this.d.b.remove(m0);
    }

    @Override  // T2.a
    public void setRequest(e e0) {
        r.h = true;
        this.c.setTag(r.i, e0);
    }

    @Deprecated
    public static void setTagId(int v) {
        if(r.h) {
            throw new IllegalArgumentException("You cannot set the tag id more than once or change the tag id after the first request has been made");
        }
        r.i = v;
    }

    @Override
    public String toString() {
        return "Target for: " + this.c;
    }

    public final r waitForLayout() {
        this.d.c = true;
        return this;
    }
}

