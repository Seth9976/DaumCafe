package r;

import I1.w;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.collection.G;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import o.a;
import u0.h;
import y0.c;

public final class n1 {
    public WeakHashMap a;
    public final WeakHashMap b;
    public TypedValue c;
    public boolean d;
    public m1 e;
    public static final PorterDuff.Mode f;
    public static n1 g;
    public static final l1 h;

    static {
        n1.f = PorterDuff.Mode.SRC_IN;
        n1.h = new l1(6);
    }

    public n1() {
        super();
        this.b = new WeakHashMap(0);
    }

    public final Drawable a(Context context0, int v) {
        Drawable drawable0;
        if(this.c == null) {
            this.c = new TypedValue();
        }
        TypedValue typedValue0 = this.c;
        context0.getResources().getValue(v, typedValue0, true);
        long v1 = ((long)typedValue0.assetCookie) << 0x20 | ((long)typedValue0.data);
        __monitor_enter(this);
        try {
            drawable0 = null;
            G g0 = (G)this.b.get(context0);
            if(g0 == null) {
                goto label_22;
            }
            else {
                WeakReference weakReference0 = (WeakReference)g0.get(v1);
                if(weakReference0 != null) {
                    Drawable.ConstantState drawable$ConstantState0 = (Drawable.ConstantState)weakReference0.get();
                    if(drawable$ConstantState0 == null) {
                        g0.remove(v1);
                    }
                    else {
                        drawable0 = drawable$ConstantState0.newDrawable(context0.getResources());
                    }
                }
                goto label_20;
            }
            goto label_23;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_20:
        __monitor_exit(this);
        goto label_23;
    label_22:
        __monitor_exit(this);
    label_23:
        if(drawable0 != null) {
            return drawable0;
        }
        Drawable drawable1 = this.e == null ? null : ((D)this.e).createDrawableFor(this, context0, v);
        if(drawable1 != null) {
            drawable1.setChangingConfigurations(typedValue0.changingConfigurations);
            __monitor_enter(this);
            try {
                Drawable.ConstantState drawable$ConstantState1 = drawable1.getConstantState();
                if(drawable$ConstantState1 != null) {
                    G g1 = (G)this.b.get(context0);
                    if(g1 == null) {
                        g1 = new G();
                        this.b.put(context0, g1);
                    }
                    g1.put(v1, new WeakReference(drawable$ConstantState1));
                    goto label_40;
                }
                goto label_42;
            }
            catch(Throwable throwable1) {
                __monitor_exit(this);
                throw throwable1;
            }
        label_40:
            __monitor_exit(this);
            return drawable1;
        label_42:
            __monitor_exit(this);
        }
        return drawable1;
    }

    public final Drawable b(Context context0, int v, boolean z) {
        Drawable drawable1;
        __monitor_enter(this);
        try {
            if(!this.d) {
                this.d = true;
                Drawable drawable0 = this.getDrawable(context0, a.abc_vector_test);
                if(drawable0 == null || !(drawable0 instanceof w) && !"android.graphics.drawable.VectorDrawable".equals(drawable0.getClass().getName())) {
                    this.d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawable1 = this.a(context0, v);
            if(drawable1 == null) {
                drawable1 = h.getDrawable(context0, v);
            }
            if(drawable1 != null) {
                drawable1 = this.d(context0, v, z, drawable1);
            }
            if(drawable1 != null) {
                A0.a(drawable1);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return drawable1;
    }

    public final ColorStateList c(Context context0, int v) {
        ColorStateList colorStateList1;
        __monitor_enter(this);
        try {
            WeakHashMap weakHashMap0 = this.a;
            ColorStateList colorStateList0 = null;
            if(weakHashMap0 == null) {
                colorStateList1 = null;
            }
            else {
                androidx.collection.A0 a00 = (androidx.collection.A0)weakHashMap0.get(context0);
                colorStateList1 = a00 == null ? null : ((ColorStateList)a00.get(v));
            }
            if(colorStateList1 == null) {
                m1 m10 = this.e;
                if(m10 != null) {
                    colorStateList0 = ((D)m10).getTintListForDrawableRes(context0, v);
                }
                if(colorStateList0 != null) {
                    if(this.a == null) {
                        this.a = new WeakHashMap();
                    }
                    androidx.collection.A0 a01 = (androidx.collection.A0)this.a.get(context0);
                    if(a01 == null) {
                        a01 = new androidx.collection.A0();
                        this.a.put(context0, a01);
                    }
                    a01.append(v, colorStateList0);
                }
                colorStateList1 = colorStateList0;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return colorStateList1;
    }

    public final Drawable d(Context context0, int v, boolean z, Drawable drawable0) {
        ColorStateList colorStateList0 = this.c(context0, v);
        PorterDuff.Mode porterDuff$Mode0 = null;
        if(colorStateList0 != null) {
            drawable0 = c.wrap(drawable0.mutate());
            c.setTintList(drawable0, colorStateList0);
            m1 m10 = this.e;
            if(m10 != null) {
                porterDuff$Mode0 = ((D)m10).getTintModeForDrawableRes(v);
            }
            if(porterDuff$Mode0 != null) {
                c.setTintMode(drawable0, porterDuff$Mode0);
                return drawable0;
            }
            return drawable0;
        }
        return this.e != null && ((D)this.e).tintDrawable(context0, v, drawable0) || (this.e != null && ((D)this.e).tintDrawableUsingColorFilter(context0, v, drawable0) || !z) ? drawable0 : null;
    }

    public static n1 get() {
        Class class0 = n1.class;
        __monitor_enter(class0);
        try {
            if(n1.g == null) {
                n1.g = new n1();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return n1.g;
    }

    public Drawable getDrawable(Context context0, int v) {
        Drawable drawable0;
        __monitor_enter(this);
        try {
            drawable0 = this.b(context0, v, false);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return drawable0;
    }

    public static PorterDuffColorFilter getPorterDuffColorFilter(int v, PorterDuff.Mode porterDuff$Mode0) {
        PorterDuffColorFilter porterDuffColorFilter0;
        Class class0 = n1.class;
        __monitor_enter(class0);
        try {
            l1 l10 = n1.h;
            l10.getClass();
            int v1 = (v + 0x1F) * 0x1F;
            porterDuffColorFilter0 = (PorterDuffColorFilter)l10.get(((int)(porterDuff$Mode0.hashCode() + v1)));
            if(porterDuffColorFilter0 == null) {
                porterDuffColorFilter0 = new PorterDuffColorFilter(v, porterDuff$Mode0);
                PorterDuffColorFilter porterDuffColorFilter1 = (PorterDuffColorFilter)l10.put(((int)(porterDuff$Mode0.hashCode() + v1)), porterDuffColorFilter0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return porterDuffColorFilter0;
    }

    public void onConfigurationChanged(Context context0) {
        __monitor_enter(this);
        try {
            G g0 = (G)this.b.get(context0);
            if(g0 != null) {
                g0.clear();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public void setHooks(m1 m10) {
        __monitor_enter(this);
        this.e = m10;
        __monitor_exit(this);
    }
}

