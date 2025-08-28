package com.google.android.material.search;

import O4.e;
import O4.f;
import O4.h;
import O4.k;
import O4.l;
import Q4.g;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.G0;
import androidx.core.view.G;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.K;
import com.google.android.material.internal.M;
import com.google.android.material.internal.V;
import com.google.android.material.internal.w;
import gb.m;
import java.util.List;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d;
import o5.c;
import o5.i;
import o5.j;
import q5.p;
import x5.a;

public final class b extends Toolbar {
    public final TextView V;
    public final boolean W;
    public final boolean a0;
    public final j b0;
    public final Drawable c0;
    public final boolean d0;
    public final boolean e0;
    public View f0;
    public final Integer g0;
    public Drawable h0;
    public int i0;
    public boolean j0;
    public final q5.j k0;
    public final AccessibilityManager l0;
    public final d m0;
    public static final int n0;

    static {
        b.n0 = k.Widget_Material3_SearchBar;
    }

    public b(Context context0) {
        this(context0, null);
    }

    public b(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, O4.b.materialSearchBarStyle);
    }

    public b(Context context0, AttributeSet attributeSet0, int v) {
        int v1 = b.n0;
        super(a.wrap(context0, attributeSet0, v, v1), attributeSet0, v);
        this.i0 = -1;
        this.m0 = new d(this, 5);
        Context context1 = this.getContext();
        if(attributeSet0 != null) {
            if(attributeSet0.getAttributeValue("http://schemas.android.com/apk/res-auto", "title") != null) {
                throw new UnsupportedOperationException("SearchBar does not support title. Use hint or text instead.");
            }
            if(attributeSet0.getAttributeValue("http://schemas.android.com/apk/res-auto", "subtitle") != null) {
                throw new UnsupportedOperationException("SearchBar does not support subtitle. Use hint or text instead.");
            }
        }
        Drawable drawable0 = m.a.getDrawable(context1, this.getDefaultNavigationIconResource());
        this.c0 = drawable0;
        this.b0 = new j();
        TypedArray typedArray0 = K.obtainStyledAttributes(context1, attributeSet0, l.SearchBar, v, v1, new int[0]);
        p p0 = p.builder(context1, attributeSet0, v, v1).build();
        int v2 = typedArray0.getColor(l.SearchBar_backgroundTint, 0);
        float f = typedArray0.getDimension(l.SearchBar_elevation, 0.0f);
        this.a0 = typedArray0.getBoolean(l.SearchBar_defaultMarginsEnabled, true);
        this.j0 = typedArray0.getBoolean(l.SearchBar_defaultScrollFlagsEnabled, true);
        boolean z = typedArray0.getBoolean(l.SearchBar_hideNavigationIcon, false);
        this.e0 = typedArray0.getBoolean(l.SearchBar_forceDefaultNavigationOnClickListener, false);
        this.d0 = typedArray0.getBoolean(l.SearchBar_tintNavigationIcon, true);
        if(typedArray0.hasValue(l.SearchBar_navigationIconTint)) {
            this.g0 = typedArray0.getColor(l.SearchBar_navigationIconTint, -1);
        }
        int v3 = typedArray0.getResourceId(l.SearchBar_android_textAppearance, -1);
        String s = typedArray0.getString(l.SearchBar_android_text);
        String s1 = typedArray0.getString(l.SearchBar_android_hint);
        float f1 = typedArray0.getDimension(l.SearchBar_strokeWidth, -1.0f);
        int v4 = typedArray0.getColor(l.SearchBar_strokeColor, 0);
        typedArray0.recycle();
        if(!z) {
            if(this.getNavigationIcon() != null) {
                drawable0 = this.getNavigationIcon();
            }
            this.setNavigationIcon(drawable0);
            this.setNavigationIconDecorative(true);
        }
        this.setClickable(true);
        this.setFocusable(true);
        LayoutInflater.from(context1).inflate(h.mtrl_search_bar, this);
        this.W = true;
        TextView textView0 = (TextView)this.findViewById(f.open_search_bar_text_view);
        this.V = textView0;
        G0.setElevation(this, f);
        if(v3 != -1) {
            androidx.core.widget.K.setTextAppearance(textView0, v3);
        }
        this.setText(s);
        this.setHint(s1);
        if(this.getNavigationIcon() == null) {
            G.setMarginStart(((ViewGroup.MarginLayoutParams)textView0.getLayoutParams()), this.getResources().getDimensionPixelSize(O4.d.m3_searchbar_text_margin_start_no_navigation_icon));
        }
        q5.j j0 = new q5.j(p0);
        this.k0 = j0;
        j0.initializeElevationOverlay(this.getContext());
        this.k0.setElevation(f);
        if(f1 >= 0.0f) {
            this.k0.setStroke(f1, v4);
        }
        int v5 = d5.b.getColor(this, O4.b.colorControlHighlight);
        ColorStateList colorStateList0 = ColorStateList.valueOf(v2);
        this.k0.setFillColor(colorStateList0);
        G0.setBackground(this, new RippleDrawable(ColorStateList.valueOf(v5), this.k0, this.k0));
        AccessibilityManager accessibilityManager0 = (AccessibilityManager)this.getContext().getSystemService("accessibility");
        this.l0 = accessibilityManager0;
        if(accessibilityManager0 != null) {
            if(accessibilityManager0.isEnabled() && accessibilityManager0.isTouchExplorationEnabled()) {
                this.setFocusableInTouchMode(true);
            }
            this.addOnAttachStateChangeListener(new o5.a(this));
        }
    }

    public void addCollapseAnimationListener(AnimatorListenerAdapter animatorListenerAdapter0) {
        this.b0.c.add(animatorListenerAdapter0);
    }

    public void addExpandAnimationListener(AnimatorListenerAdapter animatorListenerAdapter0) {
        this.b0.b.add(animatorListenerAdapter0);
    }

    public void addOnLoadAnimationCallback(o5.b b0) {
        this.b0.a.add(b0);
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        if(this.W && this.f0 == null && !(view0 instanceof ActionMenuView)) {
            this.f0 = view0;
            view0.setAlpha(0.0f);
        }
        super.addView(view0, v, viewGroup$LayoutParams0);
    }

    public void clearText() {
        this.V.setText("");
    }

    public boolean collapse(View view0) {
        return this.collapse(view0, null);
    }

    public boolean collapse(View view0, AppBarLayout appBarLayout0) {
        return this.collapse(view0, appBarLayout0, false);
    }

    public boolean collapse(View view0, AppBarLayout appBarLayout0, boolean z) {
        if(view0.getVisibility() == 0 && !this.isCollapsing() || this.isExpanding()) {
            j j0 = this.b0;
            if(j0.f) {
                AnimatorSet animatorSet0 = j0.i;
                if(animatorSet0 != null) {
                    animatorSet0.cancel();
                }
            }
            j0.g = true;
            AnimatorSet animatorSet1 = new AnimatorSet();
            Animator animator0 = j.a(this, view0, appBarLayout0).setDuration(0xFAL).addListener(new i(j0, this)).getCollapseAnimator();
            List list0 = V.getChildren(this);
            if(this.getCenterView() != null) {
                list0.remove(this.getCenterView());
            }
            ValueAnimator valueAnimator0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
            valueAnimator0.addUpdateListener(w.alphaListener(list0));
            valueAnimator0.setDuration(100L);
            valueAnimator0.setInterpolator(P4.a.LINEAR_INTERPOLATOR);
            animatorSet1.playSequentially(new Animator[]{animator0, valueAnimator0});
            animatorSet1.addListener(new o5.h(j0));
            for(Object object0: j0.c) {
                animatorSet1.addListener(((AnimatorListenerAdapter)object0));
            }
            if(z) {
                animatorSet1.setDuration(0L);
            }
            animatorSet1.start();
            j0.i = animatorSet1;
            return true;
        }
        return false;
    }

    public boolean expand(View view0) {
        return this.expand(view0, null);
    }

    public boolean expand(View view0, AppBarLayout appBarLayout0) {
        return this.expand(view0, appBarLayout0, false);
    }

    public boolean expand(View view0, AppBarLayout appBarLayout0, boolean z) {
        if(view0.getVisibility() != 0 && !this.isExpanding() || this.isCollapsing()) {
            j j0 = this.b0;
            if(j0.g) {
                AnimatorSet animatorSet0 = j0.i;
                if(animatorSet0 != null) {
                    animatorSet0.cancel();
                }
            }
            j0.f = true;
            view0.setVisibility(4);
            view0.post(new c(j0, this, view0, appBarLayout0, z));
            return true;
        }
        return false;
    }

    public View getCenterView() {
        return this.f0;
    }

    public float getCompatElevation() {
        return this.k0 == null ? G0.getElevation(this) : this.k0.getElevation();
    }

    public float getCornerSize() {
        return this.k0.getTopLeftCornerResolvedSize();
    }

    public int getDefaultMarginVerticalResource() {
        return O4.d.m3_searchbar_margin_vertical;
    }

    public int getDefaultNavigationIconResource() {
        return e.ic_search_black_24;
    }

    public CharSequence getHint() {
        return this.V.getHint();
    }

    public int getMenuResId() {
        return this.i0;
    }

    public int getStrokeColor() {
        return this.k0.getStrokeColor().getDefaultColor();
    }

    public float getStrokeWidth() {
        return this.k0.getStrokeWidth();
    }

    public CharSequence getText() {
        return this.V.getText();
    }

    public TextView getTextView() {
        return this.V;
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public void inflateMenu(int v) {
        Menu menu0 = this.getMenu();
        if(menu0 instanceof q.p) {
            ((q.p)menu0).stopDispatchingItemsChanged();
        }
        super.inflateMenu(v);
        this.i0 = v;
        if(menu0 instanceof q.p) {
            ((q.p)menu0).startDispatchingItemsChanged();
        }
    }

    public boolean isCollapsing() {
        return this.b0.g;
    }

    public boolean isDefaultScrollFlagsEnabled() {
        return this.j0;
    }

    public boolean isExpanding() {
        return this.b0.f;
    }

    public boolean isOnLoadAnimationFadeInEnabled() {
        return this.b0.h;
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        q5.k.setParentAbsoluteElevation(this, this.k0);
        if(this.a0 && this.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            Resources resources0 = this.getResources();
            int v = resources0.getDimensionPixelSize(O4.d.m3_searchbar_margin_horizontal);
            int v1 = resources0.getDimensionPixelSize(this.getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)this.getLayoutParams();
            viewGroup$MarginLayoutParams0.leftMargin = viewGroup$MarginLayoutParams0.leftMargin == 0 ? v : viewGroup$MarginLayoutParams0.leftMargin;
            viewGroup$MarginLayoutParams0.topMargin = viewGroup$MarginLayoutParams0.topMargin == 0 ? v1 : viewGroup$MarginLayoutParams0.topMargin;
            int v2 = viewGroup$MarginLayoutParams0.rightMargin;
            if(v2 != 0) {
                v = v2;
            }
            viewGroup$MarginLayoutParams0.rightMargin = v;
            int v3 = viewGroup$MarginLayoutParams0.bottomMargin;
            if(v3 != 0) {
                v1 = v3;
            }
            viewGroup$MarginLayoutParams0.bottomMargin = v1;
        }
        this.t();
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo0);
        accessibilityNodeInfo0.setClassName(EditText.class.getCanonicalName());
        accessibilityNodeInfo0.setEditable(this.isEnabled());
        CharSequence charSequence0 = this.getText();
        boolean z = TextUtils.isEmpty(charSequence0);
        accessibilityNodeInfo0.setHintText(this.getHint());
        accessibilityNodeInfo0.setShowingHintText(z);
        if(z) {
            charSequence0 = this.getHint();
        }
        accessibilityNodeInfo0.setText(charSequence0);
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        View view0 = this.f0;
        if(view0 != null) {
            int v4 = view0.getMeasuredWidth();
            int v5 = this.getMeasuredWidth() / 2 - v4 / 2;
            int v6 = v4 + v5;
            int v7 = this.f0.getMeasuredHeight();
            int v8 = this.getMeasuredHeight() / 2 - v7 / 2;
            int v9 = v7 + v8;
            View view1 = this.f0;
            if(G0.getLayoutDirection(this) == 1) {
                view1.layout(this.getMeasuredWidth() - v6, v8, this.getMeasuredWidth() - v5, v9);
                return;
            }
            view1.layout(v5, v8, v6, v9);
        }
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public final void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        View view0 = this.f0;
        if(view0 != null) {
            view0.measure(v, v1);
        }
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public final void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof SearchBar.SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((SearchBar.SavedState)parcelable0).getSuperState());
        this.setText(((SearchBar.SavedState)parcelable0).c);
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new SearchBar.SavedState(super.onSaveInstanceState());
        CharSequence charSequence0 = this.getText();
        parcelable0.c = charSequence0 == null ? null : charSequence0.toString();
        return parcelable0;
    }

    public boolean removeCollapseAnimationListener(AnimatorListenerAdapter animatorListenerAdapter0) {
        return this.b0.c.remove(animatorListenerAdapter0);
    }

    public boolean removeExpandAnimationListener(AnimatorListenerAdapter animatorListenerAdapter0) {
        return this.b0.b.remove(animatorListenerAdapter0);
    }

    public boolean removeOnLoadAnimationCallback(o5.b b0) {
        return this.b0.a.remove(b0);
    }

    public void setCenterView(View view0) {
        View view1 = this.f0;
        if(view1 != null) {
            this.removeView(view1);
            this.f0 = null;
        }
        if(view0 != null) {
            this.addView(view0);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z) {
        this.j0 = z;
        this.t();
    }

    @Override  // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        q5.j j0 = this.k0;
        if(j0 != null) {
            j0.setElevation(f);
        }
    }

    public void setHint(int v) {
        this.V.setHint(v);
    }

    public void setHint(CharSequence charSequence0) {
        this.V.setHint(charSequence0);
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable0) {
        if(this.d0 && drawable0 != null) {
            int v = this.g0 == null ? d5.b.getColor(this, (drawable0 == this.c0 ? O4.b.colorOnSurfaceVariant : O4.b.colorOnSurface)) : ((int)this.g0);
            drawable0 = y0.c.wrap(drawable0.mutate());
            y0.c.setTint(drawable0, v);
        }
        super.setNavigationIcon(drawable0);
    }

    private void setNavigationIconDecorative(boolean z) {
        ImageButton imageButton0 = M.getNavigationIconButton(this);
        if(imageButton0 == null) {
            return;
        }
        imageButton0.setClickable(!z);
        imageButton0.setFocusable(!z);
        Drawable drawable0 = imageButton0.getBackground();
        if(drawable0 != null) {
            this.h0 = drawable0;
        }
        imageButton0.setBackgroundDrawable((z ? null : this.h0));
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener view$OnClickListener0) {
        if(this.e0) {
            return;
        }
        super.setNavigationOnClickListener(view$OnClickListener0);
        this.setNavigationIconDecorative(view$OnClickListener0 == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z) {
        this.b0.h = z;
    }

    public void setStrokeColor(int v) {
        if(this.getStrokeColor() != v) {
            ColorStateList colorStateList0 = ColorStateList.valueOf(v);
            this.k0.setStrokeColor(colorStateList0);
        }
    }

    public void setStrokeWidth(float f) {
        if(this.getStrokeWidth() != f) {
            this.k0.setStrokeWidth(f);
        }
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence0) {
    }

    public void setText(int v) {
        this.V.setText(v);
    }

    public void setText(CharSequence charSequence0) {
        this.V.setText(charSequence0);
    }

    @Override  // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence0) {
    }

    public void startOnLoadAnimation() {
        this.post(new m(this, 16));
    }

    public void stopOnLoadAnimation() {
        j j0 = this.b0;
        AnimatorSet animatorSet0 = j0.d;
        if(animatorSet0 != null) {
            animatorSet0.end();
        }
        AnimatorSet animatorSet1 = j0.e;
        if(animatorSet1 != null) {
            animatorSet1.end();
        }
        View view0 = this.getCenterView();
        if(view0 != null) {
            view0.setAlpha(0.0f);
        }
    }

    public final void t() {
        if(this.getLayoutParams() instanceof g) {
            g g0 = (g)this.getLayoutParams();
            if(this.j0) {
                if(g0.getScrollFlags() == 0) {
                    g0.setScrollFlags(53);
                }
            }
            else if(g0.getScrollFlags() == 53) {
                g0.setScrollFlags(0);
            }
        }
    }
}

