package u5;

import G0.r;
import G0.u;
import O4.h;
import R4.b;
import R4.i;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.G0;
import androidx.core.view.G;
import androidx.core.view.g0;
import androidx.core.widget.K;
import com.google.android.material.internal.V;
import com.google.android.material.tabs.TabLayout;
import m.a;
import r.h2;
import y0.c;

public final class m extends LinearLayout {
    public j b;
    public TextView c;
    public ImageView d;
    public View e;
    public b f;
    public View g;
    public TextView h;
    public ImageView i;
    public Drawable j;
    public int k;
    public final TabLayout l;
    public static final int m;

    public m(TabLayout tabLayout0, Context context0) {
        this.l = tabLayout0;
        super(context0);
        this.k = 2;
        this.g(context0);
        G0.setPaddingRelative(this, tabLayout0.f, tabLayout0.g, tabLayout0.h, tabLayout0.i);
        this.setGravity(17);
        this.setOrientation(!tabLayout0.E);
        this.setClickable(true);
        G0.setPointerIcon(this, g0.getSystemIcon(this.getContext(), 1002));
    }

    public static b a(m m0) {
        return m0.getBadge();
    }

    public static b b(m m0) {
        return m0.getOrCreateBadge();
    }

    public final boolean c() {
        return this.f != null;
    }

    public final void d() {
        if(!this.c()) {
            return;
        }
        this.setClipChildren(true);
        this.setClipToPadding(true);
        ViewGroup viewGroup0 = (ViewGroup)this.getParent();
        if(viewGroup0 != null) {
            viewGroup0.setClipChildren(true);
            viewGroup0.setClipToPadding(true);
        }
        View view0 = this.e;
        if(view0 != null) {
            i.detachBadgeDrawable(this.f, view0);
            this.e = null;
        }
    }

    @Override  // android.view.ViewGroup
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] arr_v = this.getDrawableState();
        if((this.j == null || !this.j.isStateful() ? false : this.j.setState(arr_v))) {
            this.invalidate();
            this.l.invalidate();
        }
    }

    public final void e() {
        FrameLayout frameLayout0 = null;
        if(!this.c()) {
            return;
        }
        if(this.g != null) {
            this.d();
            return;
        }
        if(this.d != null && (this.b != null && this.b.getIcon() != null)) {
            ImageView imageView0 = this.d;
            if(this.e == imageView0) {
                this.f(imageView0);
                return;
            }
            this.d();
            ImageView imageView1 = this.d;
            if(this.c() && imageView1 != null) {
                this.setClipChildren(false);
                this.setClipToPadding(false);
                ViewGroup viewGroup0 = (ViewGroup)this.getParent();
                if(viewGroup0 != null) {
                    viewGroup0.setClipChildren(false);
                    viewGroup0.setClipToPadding(false);
                }
                b b0 = this.f;
                if((imageView1 == this.d || imageView1 == this.c) && i.USE_COMPAT_PARENT) {
                    frameLayout0 = (FrameLayout)imageView1.getParent();
                }
                i.attachBadgeDrawable(b0, imageView1, frameLayout0);
                this.e = imageView1;
            }
        }
        else if(this.c != null && (this.b != null && this.b.getTabLabelVisibility() == 1)) {
            TextView textView0 = this.c;
            if(this.e == textView0) {
                this.f(textView0);
                return;
            }
            this.d();
            TextView textView1 = this.c;
            if(this.c() && textView1 != null) {
                this.setClipChildren(false);
                this.setClipToPadding(false);
                ViewGroup viewGroup1 = (ViewGroup)this.getParent();
                if(viewGroup1 != null) {
                    viewGroup1.setClipChildren(false);
                    viewGroup1.setClipToPadding(false);
                }
                b b1 = this.f;
                if((textView1 == this.d || textView1 == this.c) && i.USE_COMPAT_PARENT) {
                    frameLayout0 = (FrameLayout)textView1.getParent();
                }
                i.attachBadgeDrawable(b1, textView1, frameLayout0);
                this.e = textView1;
            }
        }
        else {
            this.d();
        }
    }

    public final void f(View view0) {
        if(this.c() && view0 == this.e) {
            i.setBadgeDrawableBounds(this.f, view0, (view0 != this.d && view0 != this.c || !i.USE_COMPAT_PARENT ? null : ((FrameLayout)view0.getParent())));
        }
    }

    public final void g(Context context0) {
        TabLayout tabLayout0 = this.l;
        int v = tabLayout0.u;
        GradientDrawable gradientDrawable0 = null;
        if(v == 0) {
            this.j = null;
        }
        else {
            Drawable drawable0 = a.getDrawable(context0, v);
            this.j = drawable0;
            if(drawable0 != null && drawable0.isStateful()) {
                this.j.setState(this.getDrawableState());
            }
        }
        GradientDrawable gradientDrawable1 = new GradientDrawable();
        gradientDrawable1.setColor(0);
        if(tabLayout0.o != null) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(0.00001f);
            gradientDrawable2.setColor(-1);
            ColorStateList colorStateList0 = n5.b.convertToRippleDrawableColor(tabLayout0.o);
            boolean z = tabLayout0.I;
            if(z) {
                gradientDrawable1 = null;
            }
            if(!z) {
                gradientDrawable0 = gradientDrawable2;
            }
            gradientDrawable1 = new RippleDrawable(colorStateList0, gradientDrawable1, gradientDrawable0);
        }
        G0.setBackground(this, gradientDrawable1);
        tabLayout0.invalidate();
    }

    private b getBadge() {
        return this.f;
    }

    public int getContentHeight() {
        View[] arr_view = {this.c, this.d, this.g};
        int v = 0;
        int v1 = 0;
        boolean z = false;
        for(int v2 = 0; v2 < 3; ++v2) {
            View view0 = arr_view[v2];
            if(view0 != null && view0.getVisibility() == 0) {
                v1 = z ? Math.min(v1, view0.getTop()) : view0.getTop();
                v = z ? Math.max(v, view0.getBottom()) : view0.getBottom();
                z = true;
            }
        }
        return v - v1;
    }

    public int getContentWidth() {
        View[] arr_view = {this.c, this.d, this.g};
        int v = 0;
        int v1 = 0;
        boolean z = false;
        for(int v2 = 0; v2 < 3; ++v2) {
            View view0 = arr_view[v2];
            if(view0 != null && view0.getVisibility() == 0) {
                v1 = z ? Math.min(v1, view0.getLeft()) : view0.getLeft();
                v = z ? Math.max(v, view0.getRight()) : view0.getRight();
                z = true;
            }
        }
        return v - v1;
    }

    private b getOrCreateBadge() {
        if(this.f == null) {
            this.f = b.create(this.getContext());
        }
        this.e();
        b b0 = this.f;
        if(b0 == null) {
            throw new IllegalStateException("Unable to create badge");
        }
        return b0;
    }

    public j getTab() {
        return this.b;
    }

    public final void h() {
        FrameLayout frameLayout1;
        FrameLayout frameLayout0;
        j j0 = this.b;
        View view0 = j0 == null ? null : j0.getCustomView();
        if(view0 == null) {
            View view2 = this.g;
            if(view2 != null) {
                this.removeView(view2);
                this.g = null;
            }
            this.h = null;
            this.i = null;
        }
        else {
            ViewParent viewParent0 = view0.getParent();
            if(viewParent0 != this) {
                if(viewParent0 != null) {
                    ((ViewGroup)viewParent0).removeView(view0);
                }
                View view1 = this.g;
                if(view1 != null) {
                    ViewParent viewParent1 = view1.getParent();
                    if(viewParent1 != null) {
                        ((ViewGroup)viewParent1).removeView(this.g);
                    }
                }
                this.addView(view0);
            }
            this.g = view0;
            TextView textView0 = this.c;
            if(textView0 != null) {
                textView0.setVisibility(8);
            }
            ImageView imageView0 = this.d;
            if(imageView0 != null) {
                imageView0.setVisibility(8);
                this.d.setImageDrawable(null);
            }
            TextView textView1 = (TextView)view0.findViewById(0x1020014);
            this.h = textView1;
            if(textView1 != null) {
                this.k = K.getMaxLines(textView1);
            }
            this.i = (ImageView)view0.findViewById(0x1020006);
        }
        if(this.g == null) {
            if(this.d == null) {
                if(i.USE_COMPAT_PARENT) {
                    frameLayout0 = new FrameLayout(this.getContext());
                    frameLayout0.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
                    this.addView(frameLayout0, 0);
                }
                else {
                    frameLayout0 = this;
                }
                ImageView imageView1 = (ImageView)LayoutInflater.from(this.getContext()).inflate(h.design_layout_tab_icon, frameLayout0, false);
                this.d = imageView1;
                frameLayout0.addView(imageView1, 0);
            }
            if(this.c == null) {
                if(i.USE_COMPAT_PARENT) {
                    frameLayout1 = new FrameLayout(this.getContext());
                    frameLayout1.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
                    this.addView(frameLayout1);
                }
                else {
                    frameLayout1 = this;
                }
                TextView textView2 = (TextView)LayoutInflater.from(this.getContext()).inflate(h.design_layout_tab_text, frameLayout1, false);
                this.c = textView2;
                frameLayout1.addView(textView2);
                this.k = K.getMaxLines(this.c);
            }
            TabLayout tabLayout0 = this.l;
            K.setTextAppearance(this.c, tabLayout0.j);
            if(this.isSelected()) {
                int v = tabLayout0.l;
                if(v == -1) {
                    K.setTextAppearance(this.c, tabLayout0.k);
                }
                else {
                    K.setTextAppearance(this.c, v);
                }
            }
            else {
                K.setTextAppearance(this.c, tabLayout0.k);
            }
            ColorStateList colorStateList0 = tabLayout0.m;
            if(colorStateList0 != null) {
                this.c.setTextColor(colorStateList0);
            }
            this.i(this.c, this.d, true);
            this.e();
            ImageView imageView2 = this.d;
            if(imageView2 != null) {
                imageView2.addOnLayoutChangeListener(new l(this, imageView2));
            }
            TextView textView3 = this.c;
            if(textView3 != null) {
                textView3.addOnLayoutChangeListener(new l(this, textView3));
            }
        }
        else {
            TextView textView4 = this.h;
            if(textView4 != null || this.i != null) {
                this.i(textView4, this.i, false);
            }
        }
        if(j0 != null && !TextUtils.isEmpty(j0.d)) {
            this.setContentDescription(j0.d);
        }
    }

    public final void i(TextView textView0, ImageView imageView0, boolean z) {
        CharSequence charSequence0 = null;
        Drawable drawable0 = this.b == null || this.b.getIcon() == null ? null : c.wrap(this.b.getIcon()).mutate();
        TabLayout tabLayout0 = this.l;
        if(drawable0 != null) {
            c.setTintList(drawable0, tabLayout0.n);
            PorterDuff.Mode porterDuff$Mode0 = tabLayout0.r;
            if(porterDuff$Mode0 != null) {
                c.setTintMode(drawable0, porterDuff$Mode0);
            }
        }
        CharSequence charSequence1 = this.b == null ? null : this.b.getText();
        if(imageView0 != null) {
            if(drawable0 == null) {
                imageView0.setVisibility(8);
                imageView0.setImageDrawable(null);
            }
            else {
                imageView0.setImageDrawable(drawable0);
                imageView0.setVisibility(0);
                this.setVisibility(0);
            }
        }
        boolean z1 = true;
        boolean z2 = TextUtils.isEmpty(charSequence1);
        if(textView0 == null) {
            z1 = false;
        }
        else {
            if(z2 || this.b.g != 1) {
                z1 = false;
            }
            textView0.setText((z2 ? null : charSequence1));
            textView0.setVisibility((z1 ? 0 : 8));
            if(!z2) {
                this.setVisibility(0);
            }
        }
        if(z && imageView0 != null) {
            ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)imageView0.getLayoutParams();
            int v = !z1 || imageView0.getVisibility() != 0 ? 0 : ((int)V.dpToPx(this.getContext(), 8));
            if(!tabLayout0.E) {
                if(v != viewGroup$MarginLayoutParams0.bottomMargin) {
                    viewGroup$MarginLayoutParams0.bottomMargin = v;
                    G.setMarginEnd(viewGroup$MarginLayoutParams0, 0);
                    imageView0.setLayoutParams(viewGroup$MarginLayoutParams0);
                    imageView0.requestLayout();
                }
            }
            else if(v != G.getMarginEnd(viewGroup$MarginLayoutParams0)) {
                G.setMarginEnd(viewGroup$MarginLayoutParams0, v);
                viewGroup$MarginLayoutParams0.bottomMargin = 0;
                imageView0.setLayoutParams(viewGroup$MarginLayoutParams0);
                imageView0.requestLayout();
            }
        }
        j j0 = this.b;
        if(j0 != null) {
            charSequence0 = j0.d;
        }
        if(z2) {
            charSequence1 = charSequence0;
        }
        h2.setTooltipText(this, charSequence1);
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo0);
        if(this.f != null && this.f.isVisible()) {
            accessibilityNodeInfo0.setContentDescription(this.getContentDescription() + ", " + this.f.getContentDescription());
        }
        u u0 = u.wrap(accessibilityNodeInfo0);
        u0.setCollectionItemInfo(r.obtain(0, 1, this.b.getPosition(), 1, false, this.isSelected()));
        if(this.isSelected()) {
            u0.setClickable(false);
            u0.removeAction(G0.m.ACTION_CLICK);
        }
        u0.setRoleDescription(this.getResources().getString(O4.j.item_view_role_description));
    }

    @Override  // android.widget.LinearLayout
    public void onMeasure(int v, int v1) {
        int v2 = View.MeasureSpec.getSize(v);
        int v3 = View.MeasureSpec.getMode(v);
        TabLayout tabLayout0 = this.l;
        int v4 = tabLayout0.getTabMaxWidth();
        if(v4 > 0 && (v3 == 0 || v2 > v4)) {
            v = View.MeasureSpec.makeMeasureSpec(tabLayout0.v, 0x80000000);
        }
        super.onMeasure(v, v1);
        if(this.c != null) {
            float f = tabLayout0.s;
            int v5 = this.k;
            if(this.d != null && this.d.getVisibility() == 0) {
                v5 = 1;
            }
            else if(this.c != null && this.c.getLineCount() > 1) {
                f = tabLayout0.t;
            }
            float f1 = this.c.getTextSize();
            int v6 = this.c.getLineCount();
            int v7 = K.getMaxLines(this.c);
            int v8 = Float.compare(f, f1);
            if(v8 != 0 || v7 >= 0 && v5 != v7) {
                if(tabLayout0.D != 1 || v8 <= 0 || v6 != 1) {
                    this.c.setTextSize(0, f);
                    this.c.setMaxLines(v5);
                    super.onMeasure(v, v1);
                }
                else {
                    Layout layout0 = this.c.getLayout();
                    if(layout0 != null) {
                        float f2 = layout0.getLineWidth(0);
                        if(f / layout0.getPaint().getTextSize() * f2 <= ((float)(this.getMeasuredWidth() - this.getPaddingLeft() - this.getPaddingRight()))) {
                            this.c.setTextSize(0, f);
                            this.c.setMaxLines(v5);
                            super.onMeasure(v, v1);
                        }
                    }
                }
            }
        }
    }

    @Override  // android.view.View
    public boolean performClick() {
        boolean z = super.performClick();
        if(this.b != null) {
            if(!z) {
                this.playSoundEffect(0);
            }
            this.b.select();
            return true;
        }
        return z;
    }

    @Override  // android.view.View
    public void setSelected(boolean z) {
        this.isSelected();
        super.setSelected(z);
        TextView textView0 = this.c;
        if(textView0 != null) {
            textView0.setSelected(z);
        }
        ImageView imageView0 = this.d;
        if(imageView0 != null) {
            imageView0.setSelected(z);
        }
        View view0 = this.g;
        if(view0 != null) {
            view0.setSelected(z);
        }
    }

    public void setTab(j j0) {
        if(j0 != this.b) {
            this.b = j0;
            this.h();
            this.setSelected(this.b != null && this.b.isSelected());
        }
    }
}

