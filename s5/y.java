package s5;

import O4.b;
import O4.h;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff.Mode;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.snackbar.SnackbarContentLayout;
import net.daum.android.cafe.activity.search.suggest.j;

public final class y extends v {
    public final AccessibilityManager G;
    public boolean H;
    public x I;
    public static final int[] J;

    static {
        y.J = new int[]{b.snackbarButtonStyle, b.snackbarTextViewStyle};
    }

    public y(Context context0, ViewGroup viewGroup0, SnackbarContentLayout snackbarContentLayout0, SnackbarContentLayout snackbarContentLayout1) {
        super(context0, viewGroup0, snackbarContentLayout0, snackbarContentLayout1);
        this.G = (AccessibilityManager)viewGroup0.getContext().getSystemService("accessibility");
    }

    @Override  // s5.v
    public void dismiss() {
        super.dismiss();
    }

    public static y f(Context context0, View view0, CharSequence charSequence0, int v) {
        ViewGroup viewGroup1;
        ViewGroup viewGroup0 = null;
        while(true) {
            if(view0 instanceof CoordinatorLayout) {
                viewGroup1 = (ViewGroup)view0;
                break;
            }
            if(view0 instanceof FrameLayout) {
                if(view0.getId() == 0x1020002) {
                    viewGroup1 = (ViewGroup)view0;
                    break;
                }
                viewGroup0 = (ViewGroup)view0;
            }
            if(view0 != null) {
                ViewParent viewParent0 = view0.getParent();
                view0 = viewParent0 instanceof View ? ((View)viewParent0) : null;
            }
            if(view0 == null) {
                viewGroup1 = viewGroup0;
                break;
            }
        }
        if(viewGroup1 == null) {
            throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
        }
        if(context0 == null) {
            context0 = viewGroup1.getContext();
        }
        LayoutInflater layoutInflater0 = LayoutInflater.from(context0);
        TypedArray typedArray0 = context0.obtainStyledAttributes(y.J);
        int v1 = typedArray0.getResourceId(0, -1);
        int v2 = typedArray0.getResourceId(1, -1);
        typedArray0.recycle();
        SnackbarContentLayout snackbarContentLayout0 = (SnackbarContentLayout)layoutInflater0.inflate((v1 == -1 || v2 == -1 ? h.design_layout_snackbar_include : h.mtrl_layout_snackbar_include), viewGroup1, false);
        y y0 = new y(context0, viewGroup1, snackbarContentLayout0, snackbarContentLayout0);
        y0.setText(charSequence0);
        y0.setDuration(v);
        return y0;
    }

    @Override  // s5.v
    public int getDuration() {
        int v = super.getDuration();
        if(v == -2) {
            return -2;
        }
        AccessibilityManager accessibilityManager0 = this.G;
        if(Build.VERSION.SDK_INT >= 29) {
            return this.H ? accessibilityManager0.getRecommendedTimeoutMillis(v, 7) : accessibilityManager0.getRecommendedTimeoutMillis(v, 3);
        }
        return !this.H || !accessibilityManager0.isTouchExplorationEnabled() ? v : -2;
    }

    @Override  // s5.v
    public boolean isShown() {
        return super.isShown();
    }

    public static y make(Context context0, View view0, CharSequence charSequence0, int v) {
        return y.f(context0, view0, charSequence0, v);
    }

    public static y make(View view0, int v, int v1) {
        return y.make(view0, view0.getResources().getText(v), v1);
    }

    public static y make(View view0, CharSequence charSequence0, int v) {
        return y.f(null, view0, charSequence0, v);
    }

    public y setAction(int v, View.OnClickListener view$OnClickListener0) {
        return this.setAction(this.getContext().getText(v), view$OnClickListener0);
    }

    public y setAction(CharSequence charSequence0, View.OnClickListener view$OnClickListener0) {
        Button button0 = ((SnackbarContentLayout)this.i.getChildAt(0)).getActionView();
        if(!TextUtils.isEmpty(charSequence0) && view$OnClickListener0 != null) {
            this.H = true;
            button0.setVisibility(0);
            button0.setText(charSequence0);
            button0.setOnClickListener(new j(5, this, view$OnClickListener0));
            return this;
        }
        button0.setVisibility(8);
        button0.setOnClickListener(null);
        this.H = false;
        return this;
    }

    public y setActionTextColor(int v) {
        ((SnackbarContentLayout)this.i.getChildAt(0)).getActionView().setTextColor(v);
        return this;
    }

    public y setActionTextColor(ColorStateList colorStateList0) {
        ((SnackbarContentLayout)this.i.getChildAt(0)).getActionView().setTextColor(colorStateList0);
        return this;
    }

    public y setBackgroundTint(int v) {
        return this.setBackgroundTintList(ColorStateList.valueOf(v));
    }

    public y setBackgroundTintList(ColorStateList colorStateList0) {
        this.i.setBackgroundTintList(colorStateList0);
        return this;
    }

    public y setBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
        this.i.setBackgroundTintMode(porterDuff$Mode0);
        return this;
    }

    @Deprecated
    public y setCallback(x x0) {
        x x1 = this.I;
        if(x1 != null) {
            this.removeCallback(x1);
        }
        if(x0 != null) {
            this.addCallback(x0);
        }
        this.I = x0;
        return this;
    }

    public y setMaxInlineActionWidth(int v) {
        ((SnackbarContentLayout)this.i.getChildAt(0)).setMaxInlineActionWidth(v);
        return this;
    }

    public y setText(int v) {
        return this.setText(this.getContext().getText(v));
    }

    public y setText(CharSequence charSequence0) {
        ((SnackbarContentLayout)this.i.getChildAt(0)).getMessageView().setText(charSequence0);
        return this;
    }

    public y setTextColor(int v) {
        ((SnackbarContentLayout)this.i.getChildAt(0)).getMessageView().setTextColor(v);
        return this;
    }

    public y setTextColor(ColorStateList colorStateList0) {
        ((SnackbarContentLayout)this.i.getChildAt(0)).getMessageView().setTextColor(colorStateList0);
        return this;
    }

    public y setTextMaxLines(int v) {
        ((SnackbarContentLayout)this.i.getChildAt(0)).getMessageView().setMaxLines(v);
        return this;
    }

    @Override  // s5.v
    public void show() {
        super.show();
    }
}

