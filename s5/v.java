package s5;

import O4.b;
import P4.a;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.G0;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.K;
import com.google.android.material.internal.V;
import com.google.android.material.snackbar.BaseTransientBottomBar.Behavior;
import com.google.android.material.snackbar.SnackbarContentLayout;
import java.util.ArrayList;
import java.util.List;
import k5.o;
import q0.f;

public abstract class v {
    public static final TimeInterpolator A = null;
    public static final int ANIMATION_MODE_FADE = 1;
    public static final int ANIMATION_MODE_SLIDE = 0;
    public static final TimeInterpolator B = null;
    public static final TimeInterpolator C = null;
    public static final Handler D = null;
    public static final int[] E = null;
    public static final String F = null;
    public static final int LENGTH_INDEFINITE = -2;
    public static final int LENGTH_LONG = 0;
    public static final int LENGTH_SHORT = -1;
    public final int a;
    public final int b;
    public final int c;
    public final TimeInterpolator d;
    public final TimeInterpolator e;
    public final TimeInterpolator f;
    public final ViewGroup g;
    public final Context h;
    public final u i;
    public final SnackbarContentLayout j;
    public int k;
    public boolean l;
    public q m;
    public boolean n;
    public final i o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public boolean v;
    public ArrayList w;
    public BaseTransientBottomBar.Behavior x;
    public final AccessibilityManager y;
    public final l z;

    static {
        v.A = a.FAST_OUT_SLOW_IN_INTERPOLATOR;
        v.B = a.LINEAR_INTERPOLATOR;
        v.C = a.LINEAR_OUT_SLOW_IN_INTERPOLATOR;
        v.E = new int[]{b.snackbarStyle};
        v.F = v.class.getSimpleName();
        v.D = new Handler(Looper.getMainLooper(), new h());  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public v(Context context0, ViewGroup viewGroup0, SnackbarContentLayout snackbarContentLayout0, SnackbarContentLayout snackbarContentLayout1) {
        super();
        this.n = false;
        this.o = new i(this);
        this.z = new l(this);
        if(snackbarContentLayout0 == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if(snackbarContentLayout1 == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.g = viewGroup0;
        this.j = snackbarContentLayout1;
        this.h = context0;
        K.checkAppCompatTheme(context0);
        LayoutInflater layoutInflater0 = LayoutInflater.from(context0);
        TypedArray typedArray0 = context0.obtainStyledAttributes(v.E);
        int v = typedArray0.getResourceId(0, -1);
        typedArray0.recycle();
        u u0 = (u)layoutInflater0.inflate((v == -1 ? O4.h.design_layout_snackbar : O4.h.mtrl_layout_snackbar), viewGroup0, false);
        this.i = u0;
        u0.setBaseTransientBottomBar(this);
        float f = u0.getActionTextColorAlpha();
        if(f != 1.0f) {
            int v1 = snackbarContentLayout0.c.getCurrentTextColor();
            int v2 = d5.b.layer(d5.b.getColor(snackbarContentLayout0, b.colorSurface), v1, f);
            snackbarContentLayout0.c.setTextColor(v2);
        }
        snackbarContentLayout0.setMaxInlineActionWidth(u0.getMaxInlineActionWidth());
        u0.addView(snackbarContentLayout0);
        G0.setAccessibilityLiveRegion(u0, 1);
        G0.setImportantForAccessibility(u0, 1);
        G0.setFitsSystemWindows(u0, true);
        G0.setOnApplyWindowInsetsListener(u0, new j(this));
        G0.setAccessibilityDelegate(u0, new k(this));
        this.y = (AccessibilityManager)context0.getSystemService("accessibility");
        this.c = o.resolveThemeDuration(context0, b.motionDurationLong2, 0xFA);
        this.a = o.resolveThemeDuration(context0, b.motionDurationLong2, 150);
        this.b = o.resolveThemeDuration(context0, b.motionDurationMedium1, 75);
        this.d = o.resolveThemeInterpolator(context0, b.motionEasingEmphasizedInterpolator, v.B);
        this.f = o.resolveThemeInterpolator(context0, b.motionEasingEmphasizedInterpolator, v.C);
        this.e = o.resolveThemeInterpolator(context0, b.motionEasingEmphasizedInterpolator, v.A);
    }

    public final void a(int v) {
        C.b().onDismissed(this.z);
        ArrayList arrayList0 = this.w;
        if(arrayList0 != null) {
            for(int v1 = arrayList0.size() - 1; v1 >= 0; --v1) {
                ((r)this.w.get(v1)).onDismissed(this, v);
            }
        }
        u u0 = this.i;
        ViewParent viewParent0 = u0.getParent();
        if(viewParent0 instanceof ViewGroup) {
            ((ViewGroup)viewParent0).removeView(u0);
        }
    }

    public v addCallback(r r0) {
        if(r0 == null) {
            return this;
        }
        if(this.w == null) {
            this.w = new ArrayList();
        }
        this.w.add(r0);
        return this;
    }

    public final void b() {
        C.b().onShown(this.z);
        ArrayList arrayList0 = this.w;
        if(arrayList0 != null) {
            for(int v = arrayList0.size() - 1; v >= 0; --v) {
                ((r)this.w.get(v)).onShown(this);
            }
        }
    }

    public final void c() {
        int v;
        if(this.getAnchorView() == null) {
            v = 0;
        }
        else {
            int[] arr_v = new int[2];
            this.getAnchorView().getLocationOnScreen(arr_v);
            int v1 = arr_v[1];
            int[] arr_v1 = new int[2];
            this.g.getLocationOnScreen(arr_v1);
            int v2 = arr_v1[1];
            v = this.g.getHeight() + v2 - v1;
        }
        this.s = v;
        this.e();
    }

    public final void d() {
        boolean z = true;
        AccessibilityManager accessibilityManager0 = this.y;
        if(accessibilityManager0 != null) {
            List list0 = accessibilityManager0.getEnabledAccessibilityServiceList(1);
            if(list0 == null || !list0.isEmpty()) {
                z = false;
            }
        }
        u u0 = this.i;
        if(z) {
            u0.post(new s5.o(this));
            return;
        }
        if(u0.getParent() != null) {
            u0.setVisibility(0);
        }
        this.b();
    }

    public void dismiss() {
        C.b().dismiss(this.z, 3);
    }

    public final void e() {
        u u0 = this.i;
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = u0.getLayoutParams();
        String s = v.F;
        if(!(viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams)) {
            Log.w(s, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if(u0.k == null) {
            Log.w(s, "Unable to update margins because original view margins are not set");
            return;
        }
        if(u0.getParent() == null) {
            return;
        }
        int v = this.getAnchorView() == null ? this.p : this.s;
        int v1 = u0.k.bottom + v;
        int v2 = u0.k.left + this.q;
        int v3 = u0.k.right + this.r;
        int v4 = u0.k.top;
        boolean z = ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).bottomMargin != v1 || ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).leftMargin != v2 || ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).rightMargin != v3 || ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).topMargin != v4;
        if(z) {
            ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).bottomMargin = v1;
            ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).leftMargin = v2;
            ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).rightMargin = v3;
            ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).topMargin = v4;
            u0.requestLayout();
        }
        if((z || this.u != this.t) && Build.VERSION.SDK_INT >= 29 && this.t > 0 && !this.l) {
            ViewGroup.LayoutParams viewGroup$LayoutParams1 = u0.getLayoutParams();
            if(viewGroup$LayoutParams1 instanceof f && ((f)viewGroup$LayoutParams1).getBehavior() instanceof SwipeDismissBehavior) {
                u0.removeCallbacks(this.o);
                u0.post(this.o);
            }
        }
    }

    public View getAnchorView() {
        return this.m == null ? null : ((View)this.m.c.get());
    }

    public int getAnimationMode() {
        return this.i.getAnimationMode();
    }

    public BaseTransientBottomBar.Behavior getBehavior() {
        return this.x;
    }

    public Context getContext() {
        return this.h;
    }

    public int getDuration() {
        return this.k;
    }

    public View getView() {
        return this.i;
    }

    public boolean isAnchorViewLayoutListenerEnabled() {
        return this.n;
    }

    public boolean isGestureInsetBottomIgnored() {
        return this.l;
    }

    public boolean isShown() {
        return C.b().isCurrent(this.z);
    }

    public boolean isShownOrQueued() {
        return C.b().isCurrentOrNext(this.z);
    }

    public v removeCallback(r r0) {
        if(r0 == null) {
            return this;
        }
        ArrayList arrayList0 = this.w;
        if(arrayList0 == null) {
            return this;
        }
        arrayList0.remove(r0);
        return this;
    }

    public v setAnchorView(int v) {
        View view0 = this.g.findViewById(v);
        if(view0 == null) {
            throw new IllegalArgumentException("Unable to find anchor view with id: " + v);
        }
        return this.setAnchorView(view0);
    }

    public v setAnchorView(View view0) {
        q q1;
        q q0 = this.m;
        if(q0 != null) {
            q0.a();
        }
        if(view0 == null) {
            q1 = null;
        }
        else {
            q q2 = new q(this, view0);
            if(G0.isAttachedToWindow(view0)) {
                V.addOnGlobalLayoutListener(view0, q2);
            }
            view0.addOnAttachStateChangeListener(q2);
            q1 = q2;
        }
        this.m = q1;
        return this;
    }

    public void setAnchorViewLayoutListenerEnabled(boolean z) {
        this.n = z;
    }

    public v setAnimationMode(int v) {
        this.i.setAnimationMode(v);
        return this;
    }

    public v setBehavior(BaseTransientBottomBar.Behavior baseTransientBottomBar$Behavior0) {
        this.x = baseTransientBottomBar$Behavior0;
        return this;
    }

    public v setDuration(int v) {
        this.k = v;
        return this;
    }

    public v setGestureInsetBottomIgnored(boolean z) {
        this.l = z;
        return this;
    }

    public void show() {
        C.b().show(this.getDuration(), this.z);
    }
}

