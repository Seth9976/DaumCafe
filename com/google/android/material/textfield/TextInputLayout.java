package com.google.android.material.textfield;

import B.e;
import H1.M;
import O4.b;
import O4.c;
import O4.d;
import O4.f;
import O4.k;
import O4.l;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build.VERSION;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView.ScaleType;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.G0;
import androidx.customview.view.AbsSavedState;
import androidx.glance.session.m;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.K;
import com.google.android.material.internal.V;
import com.google.android.material.internal.h;
import java.util.LinkedHashSet;
import k5.o;
import q5.j;
import q5.n;
import q5.p;
import r.T1;
import v5.A;
import v5.B;
import v5.C;
import v5.D;
import v5.E;
import v5.F;
import v5.G;
import v5.g;
import v5.i;
import v5.q;
import v5.t;
import v5.u;
import v5.x;
import v5.z;

public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR;
        public CharSequence c;
        public boolean d;

        static {
            SavedState.CREATOR = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        }

        public SavedState(Parcel parcel0, ClassLoader classLoader0) {
            super(parcel0, classLoader0);
            this.c = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel0);
            this.d = parcel0.readInt() == 1;
        }

        @Override
        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + this.c + "}";
        }

        @Override  // androidx.customview.view.AbsSavedState
        public void writeToParcel(Parcel parcel0, int v) {
            super.writeToParcel(parcel0, v);
            TextUtils.writeToParcel(this.c, parcel0, v);
            parcel0.writeInt(((int)this.d));
        }
    }

    public ColorStateList A;
    public boolean A0;
    public ColorStateList B;
    public boolean B0;
    public static final int BOX_BACKGROUND_FILLED = 1;
    public static final int BOX_BACKGROUND_NONE = 0;
    public static final int BOX_BACKGROUND_OUTLINE = 2;
    public ColorStateList C;
    public static final int C0 = 0;
    public boolean D;
    public static final int[][] D0 = null;
    public CharSequence E;
    public static final int END_ICON_CLEAR_TEXT = 2;
    public static final int END_ICON_CUSTOM = -1;
    public static final int END_ICON_DROPDOWN_MENU = 3;
    public static final int END_ICON_NONE = 0;
    public static final int END_ICON_PASSWORD_TOGGLE = 1;
    public boolean F;
    public j G;
    public j H;
    public StateListDrawable I;
    public boolean J;
    public j K;
    public j L;
    public p M;
    public boolean N;
    public final int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public int V;
    public final Rect W;
    public final Rect a0;
    public final FrameLayout b;
    public final RectF b0;
    public final z c;
    public Typeface c0;
    public final q d;
    public ColorDrawable d0;
    public EditText e;
    public int e0;
    public CharSequence f;
    public final LinkedHashSet f0;
    public int g;
    public ColorDrawable g0;
    public int h;
    public int h0;
    public int i;
    public Drawable i0;
    public int j;
    public ColorStateList j0;
    public final u k;
    public ColorStateList k0;
    public boolean l;
    public int l0;
    public int m;
    public int m0;
    public boolean n;
    public int n0;
    public E o;
    public ColorStateList o0;
    public AppCompatTextView p;
    public int p0;
    public int q;
    public int q0;
    public int r;
    public int r0;
    public CharSequence s;
    public int s0;
    public boolean t;
    public int t0;
    public AppCompatTextView u;
    public boolean u0;
    public ColorStateList v;
    public final h v0;
    public int w;
    public boolean w0;
    public H1.p x;
    public boolean x0;
    public H1.p y;
    public ValueAnimator y0;
    public ColorStateList z;
    public boolean z0;

    static {
        TextInputLayout.C0 = k.Widget_Design_TextInputLayout;
        TextInputLayout.D0 = new int[][]{new int[]{0x10100A7}, new int[0]};
    }

    public TextInputLayout(Context context0) {
        this(context0, null);
    }

    public TextInputLayout(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, b.textInputStyle);
    }

    public TextInputLayout(Context context0, AttributeSet attributeSet0, int v) {
        int v1 = TextInputLayout.C0;
        super(x5.a.wrap(context0, attributeSet0, v, v1), attributeSet0, v);
        this.g = -1;
        this.h = -1;
        this.i = -1;
        this.j = -1;
        this.k = new u(this);
        this.o = new m(25);
        this.W = new Rect();
        this.a0 = new Rect();
        this.b0 = new RectF();
        this.f0 = new LinkedHashSet();
        h h0 = new h(this);
        this.v0 = h0;
        this.B0 = false;
        Context context1 = this.getContext();
        this.setOrientation(1);
        this.setWillNotDraw(false);
        this.setAddStatesFromChildren(true);
        FrameLayout frameLayout0 = new FrameLayout(context1);
        this.b = frameLayout0;
        frameLayout0.setAddStatesFromChildren(true);
        h0.setTextSizeInterpolator(P4.a.LINEAR_INTERPOLATOR);
        h0.setPositionInterpolator(P4.a.LINEAR_INTERPOLATOR);
        h0.setCollapsedTextGravity(0x800033);
        T1 t10 = K.obtainTintedStyledAttributes(context1, attributeSet0, l.TextInputLayout, v, v1, new int[]{l.TextInputLayout_counterTextAppearance, l.TextInputLayout_counterOverflowTextAppearance, l.TextInputLayout_errorTextAppearance, l.TextInputLayout_helperTextTextAppearance, l.TextInputLayout_hintTextAppearance});
        z z0 = new z(this, t10);
        this.c = z0;
        this.D = t10.getBoolean(l.TextInputLayout_hintEnabled, true);
        this.setHint(t10.getText(l.TextInputLayout_android_hint));
        this.x0 = t10.getBoolean(l.TextInputLayout_hintAnimationEnabled, true);
        this.w0 = t10.getBoolean(l.TextInputLayout_expandedHintEnabled, true);
        if(t10.hasValue(l.TextInputLayout_android_minEms)) {
            this.setMinEms(t10.getInt(l.TextInputLayout_android_minEms, -1));
        }
        else if(t10.hasValue(l.TextInputLayout_android_minWidth)) {
            this.setMinWidth(t10.getDimensionPixelSize(l.TextInputLayout_android_minWidth, -1));
        }
        if(t10.hasValue(l.TextInputLayout_android_maxEms)) {
            this.setMaxEms(t10.getInt(l.TextInputLayout_android_maxEms, -1));
        }
        else if(t10.hasValue(l.TextInputLayout_android_maxWidth)) {
            this.setMaxWidth(t10.getDimensionPixelSize(l.TextInputLayout_android_maxWidth, -1));
        }
        this.M = p.builder(context1, attributeSet0, v, v1).build();
        this.O = context1.getResources().getDimensionPixelOffset(d.mtrl_textinput_box_label_cutout_padding);
        this.Q = t10.getDimensionPixelOffset(l.TextInputLayout_boxCollapsedPaddingTop, 0);
        this.S = t10.getDimensionPixelSize(l.TextInputLayout_boxStrokeWidth, context1.getResources().getDimensionPixelSize(d.mtrl_textinput_box_stroke_width_default));
        this.T = t10.getDimensionPixelSize(l.TextInputLayout_boxStrokeWidthFocused, context1.getResources().getDimensionPixelSize(d.mtrl_textinput_box_stroke_width_focused));
        this.R = this.S;
        float f = t10.getDimension(l.TextInputLayout_boxCornerRadiusTopStart, -1.0f);
        float f1 = t10.getDimension(l.TextInputLayout_boxCornerRadiusTopEnd, -1.0f);
        float f2 = t10.getDimension(l.TextInputLayout_boxCornerRadiusBottomEnd, -1.0f);
        float f3 = t10.getDimension(l.TextInputLayout_boxCornerRadiusBottomStart, -1.0f);
        n n0 = this.M.toBuilder();
        if(f >= 0.0f) {
            n0.setTopLeftCornerSize(f);
        }
        if(f1 >= 0.0f) {
            n0.setTopRightCornerSize(f1);
        }
        if(f2 >= 0.0f) {
            n0.setBottomRightCornerSize(f2);
        }
        if(f3 >= 0.0f) {
            n0.setBottomLeftCornerSize(f3);
        }
        this.M = n0.build();
        ColorStateList colorStateList0 = m5.d.getColorStateList(context1, t10, l.TextInputLayout_boxBackgroundColor);
        if(colorStateList0 == null) {
            this.V = 0;
            this.p0 = 0;
            this.q0 = 0;
            this.r0 = 0;
            this.s0 = 0;
        }
        else {
            int v2 = colorStateList0.getDefaultColor();
            this.p0 = v2;
            this.V = v2;
            if(colorStateList0.isStateful()) {
                this.q0 = colorStateList0.getColorForState(new int[]{0xFEFEFF62}, -1);
                this.r0 = colorStateList0.getColorForState(new int[]{0x101009C, 0x101009E}, -1);
                this.s0 = colorStateList0.getColorForState(new int[]{0x1010367, 0x101009E}, -1);
            }
            else {
                this.r0 = this.p0;
                ColorStateList colorStateList1 = m.a.getColorStateList(context1, c.mtrl_filled_background_color);
                this.q0 = colorStateList1.getColorForState(new int[]{0xFEFEFF62}, -1);
                this.s0 = colorStateList1.getColorForState(new int[]{0x1010367}, -1);
            }
        }
        if(t10.hasValue(l.TextInputLayout_android_textColorHint)) {
            ColorStateList colorStateList2 = t10.getColorStateList(l.TextInputLayout_android_textColorHint);
            this.k0 = colorStateList2;
            this.j0 = colorStateList2;
        }
        ColorStateList colorStateList3 = m5.d.getColorStateList(context1, t10, l.TextInputLayout_boxStrokeColor);
        this.n0 = t10.getColor(l.TextInputLayout_boxStrokeColor, 0);
        this.l0 = u0.h.getColor(context1, c.mtrl_textinput_default_box_stroke_color);
        this.t0 = u0.h.getColor(context1, c.mtrl_textinput_disabled_color);
        this.m0 = u0.h.getColor(context1, c.mtrl_textinput_hovered_box_stroke_color);
        if(colorStateList3 != null) {
            this.setBoxStrokeColorStateList(colorStateList3);
        }
        if(t10.hasValue(l.TextInputLayout_boxStrokeErrorColor)) {
            this.setBoxStrokeErrorColor(m5.d.getColorStateList(context1, t10, l.TextInputLayout_boxStrokeErrorColor));
        }
        if(t10.getResourceId(l.TextInputLayout_hintTextAppearance, -1) != -1) {
            this.setHintTextAppearance(t10.getResourceId(l.TextInputLayout_hintTextAppearance, 0));
        }
        this.B = t10.getColorStateList(l.TextInputLayout_cursorColor);
        this.C = t10.getColorStateList(l.TextInputLayout_cursorErrorColor);
        int v3 = t10.getResourceId(l.TextInputLayout_errorTextAppearance, 0);
        CharSequence charSequence0 = t10.getText(l.TextInputLayout_errorContentDescription);
        int v4 = t10.getInt(l.TextInputLayout_errorAccessibilityLiveRegion, 1);
        boolean z1 = t10.getBoolean(l.TextInputLayout_errorEnabled, false);
        int v5 = t10.getResourceId(l.TextInputLayout_helperTextTextAppearance, 0);
        boolean z2 = t10.getBoolean(l.TextInputLayout_helperTextEnabled, false);
        CharSequence charSequence1 = t10.getText(l.TextInputLayout_helperText);
        int v6 = t10.getResourceId(l.TextInputLayout_placeholderTextAppearance, 0);
        CharSequence charSequence2 = t10.getText(l.TextInputLayout_placeholderText);
        boolean z3 = t10.getBoolean(l.TextInputLayout_counterEnabled, false);
        this.setCounterMaxLength(t10.getInt(l.TextInputLayout_counterMaxLength, -1));
        this.r = t10.getResourceId(l.TextInputLayout_counterTextAppearance, 0);
        this.q = t10.getResourceId(l.TextInputLayout_counterOverflowTextAppearance, 0);
        this.setBoxBackgroundMode(t10.getInt(l.TextInputLayout_boxBackgroundMode, 0));
        this.setErrorContentDescription(charSequence0);
        this.setErrorAccessibilityLiveRegion(v4);
        this.setCounterOverflowTextAppearance(this.q);
        this.setHelperTextTextAppearance(v5);
        this.setErrorTextAppearance(v3);
        this.setCounterTextAppearance(this.r);
        this.setPlaceholderText(charSequence2);
        this.setPlaceholderTextAppearance(v6);
        if(t10.hasValue(l.TextInputLayout_errorTextColor)) {
            this.setErrorTextColor(t10.getColorStateList(l.TextInputLayout_errorTextColor));
        }
        if(t10.hasValue(l.TextInputLayout_helperTextTextColor)) {
            this.setHelperTextColor(t10.getColorStateList(l.TextInputLayout_helperTextTextColor));
        }
        if(t10.hasValue(l.TextInputLayout_hintTextColor)) {
            this.setHintTextColor(t10.getColorStateList(l.TextInputLayout_hintTextColor));
        }
        if(t10.hasValue(l.TextInputLayout_counterTextColor)) {
            this.setCounterTextColor(t10.getColorStateList(l.TextInputLayout_counterTextColor));
        }
        if(t10.hasValue(l.TextInputLayout_counterOverflowTextColor)) {
            this.setCounterOverflowTextColor(t10.getColorStateList(l.TextInputLayout_counterOverflowTextColor));
        }
        if(t10.hasValue(l.TextInputLayout_placeholderTextColor)) {
            this.setPlaceholderTextColor(t10.getColorStateList(l.TextInputLayout_placeholderTextColor));
        }
        q q0 = new q(this, t10);
        this.d = q0;
        boolean z4 = t10.getBoolean(l.TextInputLayout_android_enabled, true);
        t10.recycle();
        G0.setImportantForAccessibility(this, 2);
        G0.setImportantForAutofill(this, 1);
        frameLayout0.addView(z0);
        frameLayout0.addView(q0);
        this.addView(frameLayout0);
        this.setEnabled(z4);
        this.setHelperTextEnabled(z2);
        this.setErrorEnabled(z1);
        this.setCounterEnabled(z3);
        this.setHelperText(charSequence1);
    }

    public final void a(float f) {
        h h0 = this.v0;
        if(h0.getExpansionFraction() == f) {
            return;
        }
        if(this.y0 == null) {
            ValueAnimator valueAnimator0 = new ValueAnimator();
            this.y0 = valueAnimator0;
            valueAnimator0.setInterpolator(o.resolveThemeInterpolator(this.getContext(), b.motionEasingEmphasizedInterpolator, P4.a.FAST_OUT_SLOW_IN_INTERPOLATOR));
            this.y0.setDuration(((long)o.resolveThemeDuration(this.getContext(), b.motionDurationMedium4, 0xA7)));
            this.y0.addUpdateListener(new C(this));
        }
        this.y0.setFloatValues(new float[]{h0.getExpansionFraction(), f});
        this.y0.start();
    }

    public void addOnEditTextAttachedListener(F f0) {
        this.f0.add(f0);
        if(this.e != null) {
            ((v5.n)f0).onEditTextAttached(this);
        }
    }

    public void addOnEndIconChangedListener(G g0) {
        this.d.k.add(g0);
    }

    @Override  // android.view.ViewGroup
    public void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        if(view0 instanceof EditText) {
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = new FrameLayout.LayoutParams(viewGroup$LayoutParams0);
            frameLayout$LayoutParams0.gravity = frameLayout$LayoutParams0.gravity & 0xFFFFFF8F | 16;
            this.b.addView(view0, frameLayout$LayoutParams0);
            this.b.setLayoutParams(viewGroup$LayoutParams0);
            this.t();
            this.setEditText(((EditText)view0));
            return;
        }
        super.addView(view0, v, viewGroup$LayoutParams0);
    }

    public final void b() {
        j j0 = this.G;
        if(j0 == null) {
            return;
        }
        p p0 = this.M;
        if(j0.getShapeAppearanceModel() != p0) {
            this.G.setShapeAppearanceModel(p0);
        }
        if(this.P == 2) {
            int v = this.R;
            if(v > -1) {
                int v1 = this.U;
                if(v1 != 0) {
                    this.G.setStroke(((float)v), v1);
                }
            }
        }
        int v2 = this.P == 1 ? d5.b.layer(d5.b.getColor(this, b.colorSurface, 0), this.V) : this.V;
        this.V = v2;
        this.G.setFillColor(ColorStateList.valueOf(v2));
        j j1 = this.K;
        if(j1 != null && this.L != null) {
            if(this.R > -1 && this.U != 0) {
                j1.setFillColor((this.e.isFocused() ? ColorStateList.valueOf(this.l0) : ColorStateList.valueOf(this.U)));
                this.L.setFillColor(ColorStateList.valueOf(this.U));
            }
            this.invalidate();
        }
        this.s();
    }

    public final int c() {
        if(!this.D) {
            return 0;
        }
        h h0 = this.v0;
        switch(this.P) {
            case 0: {
                return (int)h0.getCollapsedTextHeight();
            }
            case 2: {
                return (int)(h0.getCollapsedTextHeight() / 2.0f);
            }
            default: {
                return 0;
            }
        }
    }

    public void clearOnEditTextAttachedListeners() {
        this.f0.clear();
    }

    public void clearOnEndIconChangedListeners() {
        this.d.k.clear();
    }

    public final H1.p d() {
        H1.p p0 = new H1.p();
        p0.setDuration(((long)o.resolveThemeDuration(this.getContext(), b.motionDurationShort2, 87)));
        p0.setInterpolator(o.resolveThemeInterpolator(this.getContext(), b.motionEasingLinearInterpolator, P4.a.LINEAR_INTERPOLATOR));
        return p0;
    }

    @Override  // android.view.ViewGroup
    @TargetApi(26)
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure0, int v) {
        EditText editText0 = this.e;
        if(editText0 == null) {
            super.dispatchProvideAutofillStructure(viewStructure0, v);
            return;
        }
        if(this.f != null) {
            boolean z = this.F;
            this.F = false;
            CharSequence charSequence0 = editText0.getHint();
            this.e.setHint(this.f);
            try {
                super.dispatchProvideAutofillStructure(viewStructure0, v);
            }
            catch(Throwable throwable0) {
                this.e.setHint(charSequence0);
                this.F = z;
                throw throwable0;
            }
            this.e.setHint(charSequence0);
            this.F = z;
            return;
        }
        viewStructure0.setAutofillId(this.getAutofillId());
        this.onProvideAutofillStructure(viewStructure0, v);
        this.onProvideAutofillVirtualStructure(viewStructure0, v);
        FrameLayout frameLayout0 = this.b;
        viewStructure0.setChildCount(frameLayout0.getChildCount());
        for(int v1 = 0; v1 < frameLayout0.getChildCount(); ++v1) {
            View view0 = frameLayout0.getChildAt(v1);
            ViewStructure viewStructure1 = viewStructure0.newChild(v1);
            view0.dispatchProvideAutofillStructure(viewStructure1, v);
            if(view0 == this.e) {
                viewStructure1.setHint(this.getHint());
            }
        }
    }

    @Override  // android.view.ViewGroup
    public final void dispatchRestoreInstanceState(SparseArray sparseArray0) {
        this.A0 = true;
        super.dispatchRestoreInstanceState(sparseArray0);
        this.A0 = false;
    }

    @Override  // android.view.View
    public void draw(Canvas canvas0) {
        super.draw(canvas0);
        h h0 = this.v0;
        if(this.D) {
            h0.draw(canvas0);
        }
        if(this.L != null) {
            j j0 = this.K;
            if(j0 != null) {
                j0.draw(canvas0);
                if(this.e.isFocused()) {
                    Rect rect0 = this.L.getBounds();
                    Rect rect1 = this.K.getBounds();
                    float f = h0.getExpansionFraction();
                    int v = rect1.centerX();
                    rect0.left = P4.a.lerp(v, rect1.left, f);
                    rect0.right = P4.a.lerp(v, rect1.right, f);
                    this.L.draw(canvas0);
                }
            }
        }
    }

    @Override  // android.view.ViewGroup
    public final void drawableStateChanged() {
        if(this.z0) {
            return;
        }
        boolean z = true;
        this.z0 = true;
        super.drawableStateChanged();
        int[] arr_v = this.getDrawableState();
        boolean z1 = this.v0 == null ? false : this.v0.setState(arr_v);
        if(this.e != null) {
            if(!G0.isLaidOut(this) || !this.isEnabled()) {
                z = false;
            }
            this.u(z, false);
        }
        this.r();
        this.x();
        if(z1) {
            this.invalidate();
        }
        this.z0 = false;
    }

    // 去混淆评级： 低(30)
    public final boolean e() {
        return this.D && !TextUtils.isEmpty(this.E) && this.G instanceof i;
    }

    public final j f(boolean z) {
        float f = (float)this.getResources().getDimensionPixelOffset(d.mtrl_shape_corner_size_small_component);
        float f1 = this.e instanceof x ? ((x)this.e).getPopupElevation() : ((float)this.getResources().getDimensionPixelOffset(d.m3_comp_outlined_autocomplete_menu_container_elevation));
        int v = this.getResources().getDimensionPixelOffset(d.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        p p0 = p.builder().setTopLeftCornerSize((z ? f : 0.0f)).setTopRightCornerSize((z ? f : 0.0f)).setBottomLeftCornerSize(f).setBottomRightCornerSize(f).build();
        ColorStateList colorStateList0 = this.e instanceof x ? ((x)this.e).getDropDownBackgroundTintList() : null;
        j j0 = j.createWithElevationOverlay(this.getContext(), f1, colorStateList0);
        j0.setShapeAppearanceModel(p0);
        j0.setPadding(0, v, 0, v);
        return j0;
    }

    public final int g(int v, boolean z) {
        if(!z && this.getPrefixText() != null) {
            return this.c.a() + v;
        }
        return !z || this.getSuffixText() == null ? this.e.getCompoundPaddingLeft() + v : this.d.c() + v;
    }

    @Override  // android.widget.LinearLayout
    public int getBaseline() {
        EditText editText0 = this.e;
        if(editText0 != null) {
            int v = editText0.getBaseline();
            int v1 = this.getPaddingTop();
            return this.c() + (v1 + v);
        }
        return super.getBaseline();
    }

    public j getBoxBackground() {
        if(this.P != 1 && this.P != 2) {
            throw new IllegalStateException();
        }
        return this.G;
    }

    public int getBoxBackgroundColor() {
        return this.V;
    }

    public int getBoxBackgroundMode() {
        return this.P;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.Q;
    }

    // 去混淆评级： 低(20)
    public float getBoxCornerRadiusBottomEnd() {
        return V.isLayoutRtl(this) ? this.M.getBottomLeftCornerSize().getCornerSize(this.b0) : this.M.getBottomRightCornerSize().getCornerSize(this.b0);
    }

    // 去混淆评级： 低(20)
    public float getBoxCornerRadiusBottomStart() {
        return V.isLayoutRtl(this) ? this.M.getBottomRightCornerSize().getCornerSize(this.b0) : this.M.getBottomLeftCornerSize().getCornerSize(this.b0);
    }

    // 去混淆评级： 低(20)
    public float getBoxCornerRadiusTopEnd() {
        return V.isLayoutRtl(this) ? this.M.getTopLeftCornerSize().getCornerSize(this.b0) : this.M.getTopRightCornerSize().getCornerSize(this.b0);
    }

    // 去混淆评级： 低(20)
    public float getBoxCornerRadiusTopStart() {
        return V.isLayoutRtl(this) ? this.M.getTopRightCornerSize().getCornerSize(this.b0) : this.M.getTopLeftCornerSize().getCornerSize(this.b0);
    }

    public int getBoxStrokeColor() {
        return this.n0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.o0;
    }

    public int getBoxStrokeWidth() {
        return this.S;
    }

    public int getBoxStrokeWidthFocused() {
        return this.T;
    }

    public int getCounterMaxLength() {
        return this.m;
    }

    public CharSequence getCounterOverflowDescription() {
        if(this.l && this.n) {
            return this.p == null ? null : this.p.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.A;
    }

    public ColorStateList getCounterTextColor() {
        return this.z;
    }

    public ColorStateList getCursorColor() {
        return this.B;
    }

    public ColorStateList getCursorErrorColor() {
        return this.C;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.j0;
    }

    public EditText getEditText() {
        return this.e;
    }

    private Drawable getEditTextBoxBackground() {
        if(this.e instanceof AutoCompleteTextView && !kotlin.jvm.internal.z.u(this.e)) {
            int v = d5.b.getColor(this.e, b.colorControlHighlight);
            int v1 = this.P;
            int[][] arr2_v = TextInputLayout.D0;
            if(v1 == 2) {
                Context context0 = this.getContext();
                j j0 = this.G;
                int v2 = d5.b.getColor(context0, b.colorSurface, "TextInputLayout");
                j j1 = new j(j0.getShapeAppearanceModel());
                int v3 = d5.b.layer(v, v2, 0.1f);
                j1.setFillColor(new ColorStateList(arr2_v, new int[]{v3, 0}));
                j1.setTint(v2);
                ColorStateList colorStateList0 = new ColorStateList(arr2_v, new int[]{v3, v2});
                j j2 = new j(j0.getShapeAppearanceModel());
                j2.setTint(-1);
                return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList0, j1, j2), j0});
            }
            if(v1 == 1) {
                j j3 = this.G;
                int v4 = this.V;
                return new RippleDrawable(new ColorStateList(arr2_v, new int[]{d5.b.layer(v, v4, 0.1f), v4}), j3, j3);
            }
            return null;
        }
        return this.G;
    }

    public CharSequence getEndIconContentDescription() {
        return this.d.h.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.d.h.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.d.n;
    }

    public int getEndIconMode() {
        return this.d.j;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.d.o;
    }

    public CheckableImageButton getEndIconView() {
        return this.d.h;
    }

    // 去混淆评级： 低(20)
    public CharSequence getError() {
        return this.k.q ? this.k.p : null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.k.t;
    }

    public CharSequence getErrorContentDescription() {
        return this.k.s;
    }

    public int getErrorCurrentTextColors() {
        AppCompatTextView appCompatTextView0 = this.k.r;
        return appCompatTextView0 == null ? -1 : appCompatTextView0.getCurrentTextColor();
    }

    public Drawable getErrorIconDrawable() {
        return this.d.d.getDrawable();
    }

    // 去混淆评级： 低(20)
    public CharSequence getHelperText() {
        return this.k.x ? this.k.w : null;
    }

    public int getHelperTextCurrentTextColor() {
        AppCompatTextView appCompatTextView0 = this.k.y;
        return appCompatTextView0 == null ? -1 : appCompatTextView0.getCurrentTextColor();
    }

    // 去混淆评级： 低(20)
    public CharSequence getHint() {
        return this.D ? this.E : null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.v0.getCollapsedTextHeight();
    }

    public final int getHintCurrentCollapsedTextColor() {
        return this.v0.getCurrentCollapsedTextColor();
    }

    public ColorStateList getHintTextColor() {
        return this.k0;
    }

    public E getLengthCounter() {
        return this.o;
    }

    public int getMaxEms() {
        return this.h;
    }

    public int getMaxWidth() {
        return this.j;
    }

    public int getMinEms() {
        return this.g;
    }

    public int getMinWidth() {
        return this.i;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if(this.I == null) {
            StateListDrawable stateListDrawable0 = new StateListDrawable();
            this.I = stateListDrawable0;
            Drawable drawable0 = this.getOrCreateOutlinedDropDownMenuBackground();
            stateListDrawable0.addState(new int[]{0x10100AA}, drawable0);
            StateListDrawable stateListDrawable1 = this.I;
            j j0 = this.f(false);
            stateListDrawable1.addState(new int[0], j0);
        }
        return this.I;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if(this.H == null) {
            this.H = this.f(true);
        }
        return this.H;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.d.h.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.d.h.getDrawable();
    }

    // 去混淆评级： 低(20)
    public CharSequence getPlaceholderText() {
        return this.t ? this.s : null;
    }

    public int getPlaceholderTextAppearance() {
        return this.w;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.v;
    }

    public CharSequence getPrefixText() {
        return this.c.d;
    }

    public ColorStateList getPrefixTextColor() {
        return this.c.c.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.c.c;
    }

    public p getShapeAppearanceModel() {
        return this.M;
    }

    public CharSequence getStartIconContentDescription() {
        return this.c.e.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.c.e.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.c.h;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.c.i;
    }

    public CharSequence getSuffixText() {
        return this.d.q;
    }

    public ColorStateList getSuffixTextColor() {
        return this.d.r.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.d.r;
    }

    public Typeface getTypeface() {
        return this.c0;
    }

    public final int h(int v, boolean z) {
        if(!z && this.getSuffixText() != null) {
            return v - this.d.c();
        }
        return !z || this.getPrefixText() == null ? v - this.e.getCompoundPaddingRight() : v - this.c.a();
    }

    public final void i() {
        switch(this.P) {
            case 0: {
                this.G = null;
                this.K = null;
                this.L = null;
                break;
            }
            case 1: {
                this.G = new j(this.M);
                this.K = new j();
                this.L = new j();
                break;
            }
            case 2: {
                if(!this.D || this.G instanceof i) {
                    this.G = new j(this.M);
                }
                else {
                    g g0 = new g((this.M == null ? new p() : this.M), new RectF());
                    v5.h h0 = new v5.h(g0);  // 初始化器: Lq5/j;-><init>(Lq5/i;)V
                    h0.z = g0;
                    this.G = h0;
                }
                this.K = null;
                this.L = null;
                break;
            }
            default: {
                StringBuilder stringBuilder0 = new StringBuilder();
                throw new IllegalArgumentException(e.l(this.P, " is illegal; only @BoxBackgroundMode constants are supported.", stringBuilder0));
            }
        }
        this.s();
        this.x();
        if(this.P == 1) {
            if(m5.d.isFontScaleAtLeast2_0(this.getContext())) {
                this.Q = this.getResources().getDimensionPixelSize(d.material_font_2_0_box_collapsed_padding_top);
            }
            else if(m5.d.isFontScaleAtLeast1_3(this.getContext())) {
                this.Q = this.getResources().getDimensionPixelSize(d.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if(this.e != null && this.P == 1) {
            if(m5.d.isFontScaleAtLeast2_0(this.getContext())) {
                G0.setPaddingRelative(this.e, G0.getPaddingStart(this.e), this.getResources().getDimensionPixelSize(d.material_filled_edittext_font_2_0_padding_top), G0.getPaddingEnd(this.e), this.getResources().getDimensionPixelSize(d.material_filled_edittext_font_2_0_padding_bottom));
            }
            else if(m5.d.isFontScaleAtLeast1_3(this.getContext())) {
                G0.setPaddingRelative(this.e, G0.getPaddingStart(this.e), this.getResources().getDimensionPixelSize(d.material_filled_edittext_font_1_3_padding_top), G0.getPaddingEnd(this.e), this.getResources().getDimensionPixelSize(d.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if(this.P != 0) {
            this.t();
        }
        EditText editText0 = this.e;
        if(editText0 instanceof AutoCompleteTextView && ((AutoCompleteTextView)editText0).getDropDownBackground() == null) {
            int v = this.P;
            if(v == 2) {
                ((AutoCompleteTextView)editText0).setDropDownBackgroundDrawable(this.getOrCreateOutlinedDropDownMenuBackground());
                return;
            }
            if(v == 1) {
                ((AutoCompleteTextView)editText0).setDropDownBackgroundDrawable(this.getOrCreateFilledDropDownMenuBackground());
            }
        }
    }

    public boolean isCounterEnabled() {
        return this.l;
    }

    public boolean isEndIconCheckable() {
        return this.d.h.isCheckable();
    }

    public boolean isEndIconVisible() {
        return this.d.d();
    }

    public boolean isErrorEnabled() {
        return this.k.q;
    }

    public boolean isExpandedHintEnabled() {
        return this.w0;
    }

    public boolean isHelperTextEnabled() {
        return this.k.x;
    }

    public boolean isHintAnimationEnabled() {
        return this.x0;
    }

    public boolean isHintEnabled() {
        return this.D;
    }

    @Deprecated
    public boolean isPasswordVisibilityToggleEnabled() {
        return this.d.j == 1;
    }

    public boolean isProvidingHint() {
        return this.F;
    }

    public boolean isStartIconCheckable() {
        return this.c.e.isCheckable();
    }

    public boolean isStartIconVisible() {
        return this.c.e.getVisibility() == 0;
    }

    public final void j() {
        if(!this.e()) {
            return;
        }
        int v = this.e.getWidth();
        int v1 = this.e.getGravity();
        RectF rectF0 = this.b0;
        this.v0.getCollapsedTextActualBounds(rectF0, v, v1);
        if(rectF0.width() > 0.0f && rectF0.height() > 0.0f) {
            rectF0.left -= (float)this.O;
            rectF0.right += (float)this.O;
            rectF0.offset(((float)(-this.getPaddingLeft())), ((float)(-this.getPaddingTop())) - rectF0.height() / 2.0f + ((float)this.R));
            i i0 = (i)this.G;
            i0.getClass();
            i0.l(rectF0.left, rectF0.top, rectF0.right, rectF0.bottom);
        }
    }

    public static void k(ViewGroup viewGroup0, boolean z) {
        int v = viewGroup0.getChildCount();
        for(int v1 = 0; v1 < v; ++v1) {
            View view0 = viewGroup0.getChildAt(v1);
            view0.setEnabled(z);
            if(view0 instanceof ViewGroup) {
                TextInputLayout.k(((ViewGroup)view0), z);
            }
        }
    }

    public final void l(AppCompatTextView appCompatTextView0, int v) {
        try {
            androidx.core.widget.K.setTextAppearance(appCompatTextView0, v);
            if(appCompatTextView0.getTextColors().getDefaultColor() == 0xFFFF00FF) {
                goto label_2;
            }
            return;
        }
        catch(Exception unused_ex) {
        }
    label_2:
        androidx.core.widget.K.setTextAppearance(appCompatTextView0, k.TextAppearance_AppCompat_Caption);
        appCompatTextView0.setTextColor(u0.h.getColor(this.getContext(), c.design_error));
    }

    // 去混淆评级： 低(20)
    public final boolean m() {
        return this.k.o == 1 && this.k.r != null && !TextUtils.isEmpty(this.k.p);
    }

    public final void n(Editable editable0) {
        int v = ((m)this.o).countLength(editable0);
        boolean z = this.n;
        int v1 = this.m;
        if(v1 == -1) {
            this.p.setText(String.valueOf(v));
            this.p.setContentDescription(null);
            this.n = false;
        }
        else {
            this.n = v > v1;
            Context context0 = this.getContext();
            this.p.setContentDescription(context0.getString((this.n ? O4.j.character_counter_overflowed_content_description : O4.j.character_counter_content_description), new Object[]{v, this.m}));
            if(z != this.n) {
                this.o();
            }
            F0.c c0 = F0.c.getInstance();
            this.p.setText(c0.unicodeWrap(this.getContext().getString(O4.j.character_counter_pattern, new Object[]{v, this.m})));
        }
        if(this.e != null && z != this.n) {
            this.u(false, false);
            this.x();
            this.r();
        }
    }

    public final void o() {
        AppCompatTextView appCompatTextView0 = this.p;
        if(appCompatTextView0 != null) {
            this.l(appCompatTextView0, (this.n ? this.q : this.r));
            if(!this.n) {
                ColorStateList colorStateList0 = this.z;
                if(colorStateList0 != null) {
                    this.p.setTextColor(colorStateList0);
                }
            }
            if(this.n) {
                ColorStateList colorStateList1 = this.A;
                if(colorStateList1 != null) {
                    this.p.setTextColor(colorStateList1);
                }
            }
        }
    }

    @Override  // android.view.View
    public final void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
        this.v0.maybeUpdateFontWeightAdjustment(configuration0);
    }

    @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
    public void onGlobalLayout() {
        q q0 = this.d;
        q0.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z = false;
        this.B0 = false;
        if(this.e != null) {
            int v = Math.max(q0.getMeasuredHeight(), this.c.getMeasuredHeight());
            if(this.e.getMeasuredHeight() < v) {
                this.e.setMinimumHeight(v);
                z = true;
            }
        }
        if(z || this.q()) {
            this.e.post(new gb.m(this, 24));
        }
    }

    @Override  // android.widget.LinearLayout
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        EditText editText0 = this.e;
        if(editText0 != null) {
            Rect rect0 = this.W;
            com.google.android.material.internal.j.getDescendantRect(this, editText0, rect0);
            j j0 = this.K;
            if(j0 != null) {
                j0.setBounds(rect0.left, rect0.bottom - this.S, rect0.right, rect0.bottom);
            }
            j j1 = this.L;
            if(j1 != null) {
                j1.setBounds(rect0.left, rect0.bottom - this.T, rect0.right, rect0.bottom);
            }
            if(this.D) {
                float f = this.e.getTextSize();
                h h0 = this.v0;
                h0.setExpandedTextSize(f);
                int v4 = this.e.getGravity();
                h0.setCollapsedTextGravity(v4 & 0xFFFFFF8F | 0x30);
                h0.setExpandedTextGravity(v4);
                if(this.e == null) {
                    throw new IllegalStateException();
                }
                boolean z1 = V.isLayoutRtl(this);
                Rect rect1 = this.a0;
                rect1.bottom = rect0.bottom;
                switch(this.P) {
                    case 1: {
                        rect1.left = this.g(rect0.left, z1);
                        rect1.top = rect0.top + this.Q;
                        rect1.right = this.h(rect0.right, z1);
                        break;
                    }
                    case 2: {
                        int v5 = rect0.left;
                        rect1.left = this.e.getPaddingLeft() + v5;
                        rect1.top = rect0.top - this.c();
                        rect1.right = rect0.right - this.e.getPaddingRight();
                        break;
                    }
                    default: {
                        rect1.left = this.g(rect0.left, z1);
                        rect1.top = this.getPaddingTop();
                        rect1.right = this.h(rect0.right, z1);
                    }
                }
                h0.setCollapsedBounds(rect1);
                if(this.e == null) {
                    throw new IllegalStateException();
                }
                float f1 = h0.getExpandedTextHeight();
                int v6 = rect0.left;
                rect1.left = this.e.getCompoundPaddingLeft() + v6;
                rect1.top = this.P != 1 || this.e.getMinLines() > 1 ? rect0.top + this.e.getCompoundPaddingTop() : ((int)(((float)rect0.centerY()) - f1 / 2.0f));
                rect1.right = rect0.right - this.e.getCompoundPaddingRight();
                rect1.bottom = this.P != 1 || this.e.getMinLines() > 1 ? rect0.bottom - this.e.getCompoundPaddingBottom() : ((int)(((float)rect1.top) + f1));
                h0.setExpandedBounds(rect1);
                h0.recalculate();
                if(this.e() && !this.u0) {
                    this.j();
                }
            }
        }
    }

    @Override  // android.widget.LinearLayout
    public final void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        q q0 = this.d;
        if(!this.B0) {
            q0.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.B0 = true;
        }
        if(this.u != null) {
            EditText editText0 = this.e;
            if(editText0 != null) {
                int v2 = editText0.getGravity();
                this.u.setGravity(v2);
                this.u.setPadding(this.e.getCompoundPaddingLeft(), this.e.getCompoundPaddingTop(), this.e.getCompoundPaddingRight(), this.e.getCompoundPaddingBottom());
            }
        }
        q0.m();
    }

    @Override  // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((SavedState)parcelable0).getSuperState());
        this.setError(((SavedState)parcelable0).c);
        if(((SavedState)parcelable0).d) {
            this.post(new B(this));
        }
        this.requestLayout();
    }

    @Override  // android.widget.LinearLayout
    public void onRtlPropertiesChanged(int v) {
        super.onRtlPropertiesChanged(v);
        if(v == 1 != this.N) {
            float f = this.M.getTopLeftCornerSize().getCornerSize(this.b0);
            float f1 = this.M.getTopRightCornerSize().getCornerSize(this.b0);
            float f2 = this.M.getBottomLeftCornerSize().getCornerSize(this.b0);
            float f3 = this.M.getBottomRightCornerSize().getCornerSize(this.b0);
            q5.d d0 = this.M.getTopLeftCorner();
            q5.d d1 = this.M.getTopRightCorner();
            q5.d d2 = this.M.getBottomLeftCorner();
            q5.d d3 = this.M.getBottomRightCorner();
            p p0 = p.builder().setTopLeftCorner(d1).setTopRightCorner(d0).setBottomLeftCorner(d3).setBottomRightCorner(d2).setTopLeftCornerSize(f1).setTopRightCornerSize(f).setBottomLeftCornerSize(f3).setBottomRightCornerSize(f2).build();
            this.N = v == 1;
            this.setShapeAppearanceModel(p0);
        }
    }

    @Override  // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new SavedState(super.onSaveInstanceState());  // 初始化器: Landroidx/customview/view/AbsSavedState;-><init>(Landroid/os/Parcelable;)V
        if(this.m()) {
            parcelable0.c = this.getError();
        }
        parcelable0.d = this.d.j != 0 && this.d.h.isChecked();
        return parcelable0;
    }

    public final void p() {
        ColorStateList colorStateList0 = this.B == null ? d5.b.getColorStateListOrNull(this.getContext(), b.colorControlActivated) : this.B;
        if(this.e != null && this.e.getTextCursorDrawable() != null) {
            Drawable drawable0 = y0.c.wrap(this.e.getTextCursorDrawable()).mutate();
            if(this.m() || this.p != null && this.n) {
                ColorStateList colorStateList1 = this.C;
                if(colorStateList1 != null) {
                    colorStateList0 = colorStateList1;
                }
            }
            y0.c.setTintList(drawable0, colorStateList0);
        }
    }

    @Deprecated
    public void passwordVisibilityToggleRequested(boolean z) {
        q q0 = this.d;
        if(q0.j == 1) {
            CheckableImageButton checkableImageButton0 = q0.h;
            checkableImageButton0.performClick();
            if(z) {
                checkableImageButton0.jumpDrawablesToCurrentState();
            }
        }
    }

    public final boolean q() {
        boolean z2;
        if(this.e == null) {
            return false;
        }
        CheckableImageButton checkableImageButton0 = null;
        boolean z = true;
        if(this.getStartIconDrawable() == null && (this.getPrefixText() == null || this.getPrefixTextView().getVisibility() != 0)) {
        label_21:
            if(this.d0 == null) {
                z2 = false;
            }
            else {
                Drawable[] arr_drawable1 = androidx.core.widget.K.getCompoundDrawablesRelative(this.e);
                androidx.core.widget.K.setCompoundDrawablesRelative(this.e, null, arr_drawable1[1], arr_drawable1[2], arr_drawable1[3]);
                this.d0 = null;
                z2 = true;
            }
        }
        else {
            z z1 = this.c;
            if(z1.getMeasuredWidth() > 0) {
                int v = z1.getMeasuredWidth() - this.e.getPaddingLeft();
                if(this.d0 == null || this.e0 != v) {
                    ColorDrawable colorDrawable0 = new ColorDrawable();
                    this.d0 = colorDrawable0;
                    this.e0 = v;
                    colorDrawable0.setBounds(0, 0, v, 1);
                }
                Drawable[] arr_drawable = androidx.core.widget.K.getCompoundDrawablesRelative(this.e);
                ColorDrawable colorDrawable1 = this.d0;
                if(arr_drawable[0] == colorDrawable1) {
                    z2 = false;
                }
                else {
                    androidx.core.widget.K.setCompoundDrawablesRelative(this.e, colorDrawable1, arr_drawable[1], arr_drawable[2], arr_drawable[3]);
                    z2 = true;
                }
            }
            else {
                goto label_21;
            }
        }
        q q0 = this.d;
        if((q0.e() || q0.j != 0 && this.isEndIconVisible() || q0.q != null) && q0.getMeasuredWidth() > 0) {
            int v1 = q0.r.getMeasuredWidth() - this.e.getPaddingRight();
            if(q0.e()) {
                checkableImageButton0 = q0.d;
            }
            else if(q0.j != 0 && q0.d()) {
                checkableImageButton0 = q0.h;
            }
            if(checkableImageButton0 != null) {
                int v2 = checkableImageButton0.getMeasuredWidth();
                v1 = androidx.core.view.G.getMarginStart(((ViewGroup.MarginLayoutParams)checkableImageButton0.getLayoutParams())) + (v2 + v1);
            }
            Drawable[] arr_drawable2 = androidx.core.widget.K.getCompoundDrawablesRelative(this.e);
            ColorDrawable colorDrawable2 = this.g0;
            if(colorDrawable2 != null && this.h0 != v1) {
                this.h0 = v1;
                colorDrawable2.setBounds(0, 0, v1, 1);
                androidx.core.widget.K.setCompoundDrawablesRelative(this.e, arr_drawable2[0], arr_drawable2[1], this.g0, arr_drawable2[3]);
                return true;
            }
            if(colorDrawable2 == null) {
                ColorDrawable colorDrawable3 = new ColorDrawable();
                this.g0 = colorDrawable3;
                this.h0 = v1;
                colorDrawable3.setBounds(0, 0, v1, 1);
            }
            Drawable drawable0 = arr_drawable2[2];
            ColorDrawable colorDrawable4 = this.g0;
            if(drawable0 != colorDrawable4) {
                this.i0 = drawable0;
                androidx.core.widget.K.setCompoundDrawablesRelative(this.e, arr_drawable2[0], arr_drawable2[1], colorDrawable4, arr_drawable2[3]);
                return true;
            }
            return z2;
        }
        if(this.g0 != null) {
            Drawable[] arr_drawable3 = androidx.core.widget.K.getCompoundDrawablesRelative(this.e);
            if(arr_drawable3[2] == this.g0) {
                androidx.core.widget.K.setCompoundDrawablesRelative(this.e, arr_drawable3[0], arr_drawable3[1], this.i0, arr_drawable3[3]);
            }
            else {
                z = z2;
            }
            this.g0 = null;
            return z;
        }
        return z2;
    }

    public final void r() {
        EditText editText0 = this.e;
        if(editText0 != null && this.P == 0) {
            Drawable drawable0 = editText0.getBackground();
            if(drawable0 == null) {
                return;
            }
            drawable0 = drawable0.mutate();
            if(this.m()) {
                drawable0.setColorFilter(r.E.getPorterDuffColorFilter(this.getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
                return;
            }
            if(this.n) {
                AppCompatTextView appCompatTextView0 = this.p;
                if(appCompatTextView0 != null) {
                    drawable0.setColorFilter(r.E.getPorterDuffColorFilter(appCompatTextView0.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
                    return;
                }
            }
            y0.c.clearColorFilter(drawable0);
            this.e.refreshDrawableState();
        }
    }

    public void refreshEndIconDrawableState() {
        com.bumptech.glide.h.a0(this.d.b, this.d.h, this.d.l);
    }

    public void refreshErrorIconDrawableState() {
        com.bumptech.glide.h.a0(this.d.b, this.d.d, this.d.e);
    }

    public void refreshStartIconDrawableState() {
        com.bumptech.glide.h.a0(this.c.b, this.c.e, this.c.f);
    }

    public void removeOnEditTextAttachedListener(F f0) {
        this.f0.remove(f0);
    }

    public void removeOnEndIconChangedListener(G g0) {
        this.d.k.remove(g0);
    }

    public final void s() {
        if(this.e != null && this.G != null && (this.J || this.e.getBackground() == null) && this.P != 0) {
            Drawable drawable0 = this.getEditTextBoxBackground();
            G0.setBackground(this.e, drawable0);
            this.J = true;
        }
    }

    public void setBoxBackgroundColor(int v) {
        if(this.V != v) {
            this.V = v;
            this.p0 = v;
            this.r0 = v;
            this.s0 = v;
            this.b();
        }
    }

    public void setBoxBackgroundColorResource(int v) {
        this.setBoxBackgroundColor(u0.h.getColor(this.getContext(), v));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList0) {
        int v = colorStateList0.getDefaultColor();
        this.p0 = v;
        this.V = v;
        this.q0 = colorStateList0.getColorForState(new int[]{0xFEFEFF62}, -1);
        this.r0 = colorStateList0.getColorForState(new int[]{0x101009C, 0x101009E}, -1);
        this.s0 = colorStateList0.getColorForState(new int[]{0x1010367, 0x101009E}, -1);
        this.b();
    }

    public void setBoxBackgroundMode(int v) {
        if(v == this.P) {
            return;
        }
        this.P = v;
        if(this.e != null) {
            this.i();
        }
    }

    public void setBoxCollapsedPaddingTop(int v) {
        this.Q = v;
    }

    public void setBoxCornerFamily(int v) {
        this.M = this.M.toBuilder().setTopLeftCorner(v, this.M.getTopLeftCornerSize()).setTopRightCorner(v, this.M.getTopRightCornerSize()).setBottomLeftCorner(v, this.M.getBottomLeftCornerSize()).setBottomRightCorner(v, this.M.getBottomRightCornerSize()).build();
        this.b();
    }

    public void setBoxCornerRadii(float f, float f1, float f2, float f3) {
        boolean z = V.isLayoutRtl(this);
        this.N = z;
        float f4 = z ? f1 : f;
        if(!z) {
            f = f1;
        }
        float f5 = z ? f3 : f2;
        if(!z) {
            f2 = f3;
        }
        if(this.G == null || this.G.getTopLeftCornerResolvedSize() != f4 || this.G.getTopRightCornerResolvedSize() != f || this.G.getBottomLeftCornerResolvedSize() != f5 || this.G.getBottomRightCornerResolvedSize() != f2) {
            this.M = this.M.toBuilder().setTopLeftCornerSize(f4).setTopRightCornerSize(f).setBottomLeftCornerSize(f5).setBottomRightCornerSize(f2).build();
            this.b();
        }
    }

    public void setBoxCornerRadiiResources(int v, int v1, int v2, int v3) {
        this.setBoxCornerRadii(this.getContext().getResources().getDimension(v), this.getContext().getResources().getDimension(v1), this.getContext().getResources().getDimension(v3), this.getContext().getResources().getDimension(v2));
    }

    public void setBoxStrokeColor(int v) {
        if(this.n0 != v) {
            this.n0 = v;
            this.x();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList0) {
        if(colorStateList0.isStateful()) {
            this.l0 = colorStateList0.getDefaultColor();
            this.t0 = colorStateList0.getColorForState(new int[]{0xFEFEFF62}, -1);
            this.m0 = colorStateList0.getColorForState(new int[]{0x1010367, 0x101009E}, -1);
            this.n0 = colorStateList0.getColorForState(new int[]{0x101009C, 0x101009E}, -1);
        }
        else if(this.n0 != colorStateList0.getDefaultColor()) {
            this.n0 = colorStateList0.getDefaultColor();
        }
        this.x();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList0) {
        if(this.o0 != colorStateList0) {
            this.o0 = colorStateList0;
            this.x();
        }
    }

    public void setBoxStrokeWidth(int v) {
        this.S = v;
        this.x();
    }

    public void setBoxStrokeWidthFocused(int v) {
        this.T = v;
        this.x();
    }

    public void setBoxStrokeWidthFocusedResource(int v) {
        this.setBoxStrokeWidthFocused(this.getResources().getDimensionPixelSize(v));
    }

    public void setBoxStrokeWidthResource(int v) {
        this.setBoxStrokeWidth(this.getResources().getDimensionPixelSize(v));
    }

    public void setCounterEnabled(boolean z) {
        if(this.l != z) {
            Editable editable0 = null;
            u u0 = this.k;
            if(z) {
                AppCompatTextView appCompatTextView0 = new AppCompatTextView(this.getContext());
                this.p = appCompatTextView0;
                appCompatTextView0.setId(f.textinput_counter);
                Typeface typeface0 = this.c0;
                if(typeface0 != null) {
                    this.p.setTypeface(typeface0);
                }
                this.p.setMaxLines(1);
                u0.a(this.p, 2);
                androidx.core.view.G.setMarginStart(((ViewGroup.MarginLayoutParams)this.p.getLayoutParams()), this.getResources().getDimensionPixelOffset(d.mtrl_textinput_counter_margin_start));
                this.o();
                if(this.p != null) {
                    EditText editText0 = this.e;
                    if(editText0 != null) {
                        editable0 = editText0.getText();
                    }
                    this.n(editable0);
                }
            }
            else {
                u0.g(this.p, 2);
                this.p = null;
            }
            this.l = z;
        }
    }

    public void setCounterMaxLength(int v) {
        if(this.m != v) {
            this.m = v > 0 ? v : -1;
            if(this.l && this.p != null) {
                this.n((this.e == null ? null : this.e.getText()));
            }
        }
    }

    public void setCounterOverflowTextAppearance(int v) {
        if(this.q != v) {
            this.q = v;
            this.o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList0) {
        if(this.A != colorStateList0) {
            this.A = colorStateList0;
            this.o();
        }
    }

    public void setCounterTextAppearance(int v) {
        if(this.r != v) {
            this.r = v;
            this.o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList0) {
        if(this.z != colorStateList0) {
            this.z = colorStateList0;
            this.o();
        }
    }

    public void setCursorColor(ColorStateList colorStateList0) {
        if(this.B != colorStateList0) {
            this.B = colorStateList0;
            this.p();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList0) {
        if(this.C != colorStateList0) {
            this.C = colorStateList0;
            if(this.m() || this.p != null && this.n) {
                this.p();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList0) {
        this.j0 = colorStateList0;
        this.k0 = colorStateList0;
        if(this.e != null) {
            this.u(false, false);
        }
    }

    private void setEditText(EditText editText0) {
        if(this.e != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if(this.getEndIconMode() != 3 && !(editText0 instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.e = editText0;
        int v = this.g;
        if(v == -1) {
            this.setMinWidth(this.i);
        }
        else {
            this.setMinEms(v);
        }
        int v1 = this.h;
        if(v1 == -1) {
            this.setMaxWidth(this.j);
        }
        else {
            this.setMaxEms(v1);
        }
        this.J = false;
        this.i();
        this.setTextInputAccessibilityDelegate(new D(this));
        Typeface typeface0 = this.e.getTypeface();
        this.v0.setTypefaces(typeface0);
        float f = this.e.getTextSize();
        this.v0.setExpandedTextSize(f);
        int v2 = Build.VERSION.SDK_INT;
        float f1 = this.e.getLetterSpacing();
        this.v0.setExpandedLetterSpacing(f1);
        int v3 = this.e.getGravity();
        this.v0.setCollapsedTextGravity(v3 & 0xFFFFFF8F | 0x30);
        this.v0.setExpandedTextGravity(v3);
        this.e.addTextChangedListener(new A(this));
        if(this.j0 == null) {
            this.j0 = this.e.getHintTextColors();
        }
        if(this.D) {
            if(TextUtils.isEmpty(this.E)) {
                CharSequence charSequence0 = this.e.getHint();
                this.f = charSequence0;
                this.setHint(charSequence0);
                this.e.setHint(null);
            }
            this.F = true;
        }
        if(v2 >= 29) {
            this.p();
        }
        if(this.p != null) {
            this.n(this.e.getText());
        }
        this.r();
        this.k.b();
        this.c.bringToFront();
        q q0 = this.d;
        q0.bringToFront();
        for(Object object0: this.f0) {
            ((v5.n)(((F)object0))).onEditTextAttached(this);
        }
        q0.m();
        if(!this.isEnabled()) {
            editText0.setEnabled(false);
        }
        this.u(false, true);
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
        TextInputLayout.k(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.d.h.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.d.h.setCheckable(z);
    }

    public void setEndIconContentDescription(int v) {
        CharSequence charSequence0 = v == 0 ? null : this.d.getResources().getText(v);
        CheckableImageButton checkableImageButton0 = this.d.h;
        if(checkableImageButton0.getContentDescription() != charSequence0) {
            checkableImageButton0.setContentDescription(charSequence0);
        }
    }

    public void setEndIconContentDescription(CharSequence charSequence0) {
        CheckableImageButton checkableImageButton0 = this.d.h;
        if(checkableImageButton0.getContentDescription() != charSequence0) {
            checkableImageButton0.setContentDescription(charSequence0);
        }
    }

    public void setEndIconDrawable(int v) {
        q q0 = this.d;
        Drawable drawable0 = v == 0 ? null : m.a.getDrawable(q0.getContext(), v);
        CheckableImageButton checkableImageButton0 = q0.h;
        checkableImageButton0.setImageDrawable(drawable0);
        if(drawable0 != null) {
            com.bumptech.glide.h.d(q0.b, checkableImageButton0, q0.l, q0.m);
            com.bumptech.glide.h.a0(q0.b, checkableImageButton0, q0.l);
        }
    }

    public void setEndIconDrawable(Drawable drawable0) {
        q q0 = this.d;
        CheckableImageButton checkableImageButton0 = q0.h;
        checkableImageButton0.setImageDrawable(drawable0);
        if(drawable0 != null) {
            com.bumptech.glide.h.d(q0.b, checkableImageButton0, q0.l, q0.m);
            com.bumptech.glide.h.a0(q0.b, checkableImageButton0, q0.l);
        }
    }

    public void setEndIconMinSize(int v) {
        q q0 = this.d;
        if(v >= 0) {
            if(v != q0.n) {
                q0.n = v;
                q0.h.setMinimumWidth(v);
                q0.h.setMinimumHeight(v);
                q0.d.setMinimumWidth(v);
                q0.d.setMinimumHeight(v);
            }
            return;
        }
        q0.getClass();
        throw new IllegalArgumentException("endIconSize cannot be less than 0");
    }

    public void setEndIconMode(int v) {
        this.d.g(v);
    }

    public void setEndIconOnClickListener(View.OnClickListener view$OnClickListener0) {
        View.OnLongClickListener view$OnLongClickListener0 = this.d.p;
        this.d.h.setOnClickListener(view$OnClickListener0);
        com.bumptech.glide.h.b0(this.d.h, view$OnLongClickListener0);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener view$OnLongClickListener0) {
        this.d.p = view$OnLongClickListener0;
        this.d.h.setOnLongClickListener(view$OnLongClickListener0);
        com.bumptech.glide.h.b0(this.d.h, view$OnLongClickListener0);
    }

    public void setEndIconScaleType(ImageView.ScaleType imageView$ScaleType0) {
        this.d.o = imageView$ScaleType0;
        this.d.h.setScaleType(imageView$ScaleType0);
        this.d.d.setScaleType(imageView$ScaleType0);
    }

    public void setEndIconTintList(ColorStateList colorStateList0) {
        q q0 = this.d;
        if(q0.l != colorStateList0) {
            q0.l = colorStateList0;
            com.bumptech.glide.h.d(q0.b, q0.h, colorStateList0, q0.m);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode porterDuff$Mode0) {
        q q0 = this.d;
        if(q0.m != porterDuff$Mode0) {
            q0.m = porterDuff$Mode0;
            com.bumptech.glide.h.d(q0.b, q0.h, q0.l, porterDuff$Mode0);
        }
    }

    public void setEndIconVisible(boolean z) {
        this.d.h(z);
    }

    public void setError(CharSequence charSequence0) {
        u u0 = this.k;
        if(!u0.q) {
            if(TextUtils.isEmpty(charSequence0)) {
                return;
            }
            this.setErrorEnabled(true);
        }
        if(!TextUtils.isEmpty(charSequence0)) {
            u0.c();
            u0.p = charSequence0;
            u0.r.setText(charSequence0);
            int v = u0.n;
            if(v != 1) {
                u0.o = 1;
            }
            u0.i(v, u0.o, u0.h(u0.r, charSequence0));
            return;
        }
        u0.f();
    }

    public void setErrorAccessibilityLiveRegion(int v) {
        this.k.t = v;
        AppCompatTextView appCompatTextView0 = this.k.r;
        if(appCompatTextView0 != null) {
            G0.setAccessibilityLiveRegion(appCompatTextView0, v);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence0) {
        this.k.s = charSequence0;
        AppCompatTextView appCompatTextView0 = this.k.r;
        if(appCompatTextView0 != null) {
            appCompatTextView0.setContentDescription(charSequence0);
        }
    }

    public void setErrorEnabled(boolean z) {
        u u0 = this.k;
        if(u0.q != z) {
            u0.c();
            TextInputLayout textInputLayout0 = u0.h;
            if(z) {
                AppCompatTextView appCompatTextView0 = new AppCompatTextView(u0.g);
                u0.r = appCompatTextView0;
                appCompatTextView0.setId(f.textinput_error);
                u0.r.setTextAlignment(5);
                Typeface typeface0 = u0.B;
                if(typeface0 != null) {
                    u0.r.setTypeface(typeface0);
                }
                int v = u0.u;
                u0.u = v;
                AppCompatTextView appCompatTextView1 = u0.r;
                if(appCompatTextView1 != null) {
                    textInputLayout0.l(appCompatTextView1, v);
                }
                ColorStateList colorStateList0 = u0.v;
                u0.v = colorStateList0;
                AppCompatTextView appCompatTextView2 = u0.r;
                if(appCompatTextView2 != null && colorStateList0 != null) {
                    appCompatTextView2.setTextColor(colorStateList0);
                }
                CharSequence charSequence0 = u0.s;
                u0.s = charSequence0;
                AppCompatTextView appCompatTextView3 = u0.r;
                if(appCompatTextView3 != null) {
                    appCompatTextView3.setContentDescription(charSequence0);
                }
                int v1 = u0.t;
                u0.t = v1;
                AppCompatTextView appCompatTextView4 = u0.r;
                if(appCompatTextView4 != null) {
                    G0.setAccessibilityLiveRegion(appCompatTextView4, v1);
                }
                u0.r.setVisibility(4);
                u0.a(u0.r, 0);
            }
            else {
                u0.f();
                u0.g(u0.r, 0);
                u0.r = null;
                textInputLayout0.r();
                textInputLayout0.x();
            }
            u0.q = z;
        }
    }

    public void setErrorIconDrawable(int v) {
        Drawable drawable0 = v == 0 ? null : m.a.getDrawable(this.d.getContext(), v);
        this.d.i(drawable0);
        com.bumptech.glide.h.a0(this.d.b, this.d.d, this.d.e);
    }

    public void setErrorIconDrawable(Drawable drawable0) {
        this.d.i(drawable0);
    }

    public void setErrorIconOnClickListener(View.OnClickListener view$OnClickListener0) {
        View.OnLongClickListener view$OnLongClickListener0 = this.d.g;
        this.d.d.setOnClickListener(view$OnClickListener0);
        com.bumptech.glide.h.b0(this.d.d, view$OnLongClickListener0);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener view$OnLongClickListener0) {
        this.d.g = view$OnLongClickListener0;
        this.d.d.setOnLongClickListener(view$OnLongClickListener0);
        com.bumptech.glide.h.b0(this.d.d, view$OnLongClickListener0);
    }

    public void setErrorIconTintList(ColorStateList colorStateList0) {
        q q0 = this.d;
        if(q0.e != colorStateList0) {
            q0.e = colorStateList0;
            com.bumptech.glide.h.d(q0.b, q0.d, colorStateList0, q0.f);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode porterDuff$Mode0) {
        q q0 = this.d;
        if(q0.f != porterDuff$Mode0) {
            q0.f = porterDuff$Mode0;
            com.bumptech.glide.h.d(q0.b, q0.d, q0.e, porterDuff$Mode0);
        }
    }

    public void setErrorTextAppearance(int v) {
        u u0 = this.k;
        u0.u = v;
        AppCompatTextView appCompatTextView0 = u0.r;
        if(appCompatTextView0 != null) {
            u0.h.l(appCompatTextView0, v);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList0) {
        this.k.v = colorStateList0;
        AppCompatTextView appCompatTextView0 = this.k.r;
        if(appCompatTextView0 != null && colorStateList0 != null) {
            appCompatTextView0.setTextColor(colorStateList0);
        }
    }

    public void setExpandedHintEnabled(boolean z) {
        if(this.w0 != z) {
            this.w0 = z;
            this.u(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence0) {
        if(!TextUtils.isEmpty(charSequence0)) {
            if(!this.isHelperTextEnabled()) {
                this.setHelperTextEnabled(true);
            }
            u u0 = this.k;
            u0.c();
            u0.w = charSequence0;
            u0.y.setText(charSequence0);
            int v = u0.n;
            if(v != 2) {
                u0.o = 2;
            }
            u0.i(v, u0.o, u0.h(u0.y, charSequence0));
        }
        else if(this.isHelperTextEnabled()) {
            this.setHelperTextEnabled(false);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList0) {
        this.k.A = colorStateList0;
        AppCompatTextView appCompatTextView0 = this.k.y;
        if(appCompatTextView0 != null && colorStateList0 != null) {
            appCompatTextView0.setTextColor(colorStateList0);
        }
    }

    public void setHelperTextEnabled(boolean z) {
        u u0 = this.k;
        if(u0.x != z) {
            u0.c();
            if(z) {
                AppCompatTextView appCompatTextView0 = new AppCompatTextView(u0.g);
                u0.y = appCompatTextView0;
                appCompatTextView0.setId(f.textinput_helper_text);
                u0.y.setTextAlignment(5);
                Typeface typeface0 = u0.B;
                if(typeface0 != null) {
                    u0.y.setTypeface(typeface0);
                }
                u0.y.setVisibility(4);
                G0.setAccessibilityLiveRegion(u0.y, 1);
                int v = u0.z;
                u0.z = v;
                AppCompatTextView appCompatTextView1 = u0.y;
                if(appCompatTextView1 != null) {
                    androidx.core.widget.K.setTextAppearance(appCompatTextView1, v);
                }
                ColorStateList colorStateList0 = u0.A;
                u0.A = colorStateList0;
                AppCompatTextView appCompatTextView2 = u0.y;
                if(appCompatTextView2 != null && colorStateList0 != null) {
                    appCompatTextView2.setTextColor(colorStateList0);
                }
                u0.a(u0.y, 1);
                u0.y.setAccessibilityDelegate(new t(u0));
            }
            else {
                u0.c();
                int v1 = u0.n;
                if(v1 == 2) {
                    u0.o = 0;
                }
                u0.i(v1, u0.o, u0.h(u0.y, ""));
                u0.g(u0.y, 1);
                u0.y = null;
                u0.h.r();
                u0.h.x();
            }
            u0.x = z;
        }
    }

    public void setHelperTextTextAppearance(int v) {
        this.k.z = v;
        AppCompatTextView appCompatTextView0 = this.k.y;
        if(appCompatTextView0 != null) {
            androidx.core.widget.K.setTextAppearance(appCompatTextView0, v);
        }
    }

    public void setHint(int v) {
        this.setHint((v == 0 ? null : this.getResources().getText(v)));
    }

    public void setHint(CharSequence charSequence0) {
        if(this.D) {
            this.setHintInternal(charSequence0);
            this.sendAccessibilityEvent(0x800);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.x0 = z;
    }

    public void setHintEnabled(boolean z) {
        if(z != this.D) {
            this.D = z;
            if(z) {
                CharSequence charSequence0 = this.e.getHint();
                if(!TextUtils.isEmpty(charSequence0)) {
                    if(TextUtils.isEmpty(this.E)) {
                        this.setHint(charSequence0);
                    }
                    this.e.setHint(null);
                }
                this.F = true;
            }
            else {
                this.F = false;
                if(!TextUtils.isEmpty(this.E) && TextUtils.isEmpty(this.e.getHint())) {
                    this.e.setHint(this.E);
                }
                this.setHintInternal(null);
            }
            if(this.e != null) {
                this.t();
            }
        }
    }

    private void setHintInternal(CharSequence charSequence0) {
        if(!TextUtils.equals(charSequence0, this.E)) {
            this.E = charSequence0;
            this.v0.setText(charSequence0);
            if(!this.u0) {
                this.j();
            }
        }
    }

    public void setHintTextAppearance(int v) {
        this.v0.setCollapsedTextAppearance(v);
        this.k0 = this.v0.getCollapsedTextColor();
        if(this.e != null) {
            this.u(false, false);
            this.t();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList0) {
        if(this.k0 != colorStateList0) {
            if(this.j0 == null) {
                this.v0.setCollapsedTextColor(colorStateList0);
            }
            this.k0 = colorStateList0;
            if(this.e != null) {
                this.u(false, false);
            }
        }
    }

    public void setLengthCounter(E e0) {
        this.o = e0;
    }

    public void setMaxEms(int v) {
        this.h = v;
        EditText editText0 = this.e;
        if(editText0 != null && v != -1) {
            editText0.setMaxEms(v);
        }
    }

    public void setMaxWidth(int v) {
        this.j = v;
        EditText editText0 = this.e;
        if(editText0 != null && v != -1) {
            editText0.setMaxWidth(v);
        }
    }

    public void setMaxWidthResource(int v) {
        this.setMaxWidth(this.getContext().getResources().getDimensionPixelSize(v));
    }

    public void setMinEms(int v) {
        this.g = v;
        EditText editText0 = this.e;
        if(editText0 != null && v != -1) {
            editText0.setMinEms(v);
        }
    }

    public void setMinWidth(int v) {
        this.i = v;
        EditText editText0 = this.e;
        if(editText0 != null && v != -1) {
            editText0.setMinWidth(v);
        }
    }

    public void setMinWidthResource(int v) {
        this.setMinWidth(this.getContext().getResources().getDimensionPixelSize(v));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int v) {
        CharSequence charSequence0 = v == 0 ? null : this.d.getResources().getText(v);
        this.d.h.setContentDescription(charSequence0);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence0) {
        this.d.h.setContentDescription(charSequence0);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int v) {
        Drawable drawable0 = v == 0 ? null : m.a.getDrawable(this.d.getContext(), v);
        this.d.h.setImageDrawable(drawable0);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable0) {
        this.d.h.setImageDrawable(drawable0);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        q q0 = this.d;
        if(z && q0.j != 1) {
            q0.g(1);
            return;
        }
        if(!z) {
            q0.g(0);
            return;
        }
        q0.getClass();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList0) {
        this.d.l = colorStateList0;
        com.bumptech.glide.h.d(this.d.b, this.d.h, colorStateList0, this.d.m);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode porterDuff$Mode0) {
        this.d.m = porterDuff$Mode0;
        com.bumptech.glide.h.d(this.d.b, this.d.h, this.d.l, porterDuff$Mode0);
    }

    public void setPlaceholderText(CharSequence charSequence0) {
        if(this.u == null) {
            AppCompatTextView appCompatTextView0 = new AppCompatTextView(this.getContext());
            this.u = appCompatTextView0;
            appCompatTextView0.setId(f.textinput_placeholder);
            G0.setImportantForAccessibility(this.u, 2);
            H1.p p0 = this.d();
            this.x = p0;
            p0.setStartDelay(67L);
            this.y = this.d();
            this.setPlaceholderTextAppearance(this.w);
            this.setPlaceholderTextColor(this.v);
        }
        if(TextUtils.isEmpty(charSequence0)) {
            this.setPlaceholderTextEnabled(false);
        }
        else {
            if(!this.t) {
                this.setPlaceholderTextEnabled(true);
            }
            this.s = charSequence0;
        }
        this.v((this.e == null ? null : this.e.getText()));
    }

    public void setPlaceholderTextAppearance(int v) {
        this.w = v;
        AppCompatTextView appCompatTextView0 = this.u;
        if(appCompatTextView0 != null) {
            androidx.core.widget.K.setTextAppearance(appCompatTextView0, v);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList0) {
        if(this.v != colorStateList0) {
            this.v = colorStateList0;
            AppCompatTextView appCompatTextView0 = this.u;
            if(appCompatTextView0 != null && colorStateList0 != null) {
                appCompatTextView0.setTextColor(colorStateList0);
            }
        }
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if(this.t == z) {
            return;
        }
        if(z) {
            AppCompatTextView appCompatTextView0 = this.u;
            if(appCompatTextView0 != null) {
                this.b.addView(appCompatTextView0);
                this.u.setVisibility(0);
            }
        }
        else {
            AppCompatTextView appCompatTextView1 = this.u;
            if(appCompatTextView1 != null) {
                appCompatTextView1.setVisibility(8);
            }
            this.u = null;
        }
        this.t = z;
    }

    public void setPrefixText(CharSequence charSequence0) {
        this.c.getClass();
        this.c.d = TextUtils.isEmpty(charSequence0) ? null : charSequence0;
        this.c.c.setText(charSequence0);
        this.c.e();
    }

    public void setPrefixTextAppearance(int v) {
        androidx.core.widget.K.setTextAppearance(this.c.c, v);
    }

    public void setPrefixTextColor(ColorStateList colorStateList0) {
        this.c.c.setTextColor(colorStateList0);
    }

    public void setShapeAppearanceModel(p p0) {
        if(this.G != null && this.G.getShapeAppearanceModel() != p0) {
            this.M = p0;
            this.b();
        }
    }

    public void setStartIconCheckable(boolean z) {
        this.c.e.setCheckable(z);
    }

    public void setStartIconContentDescription(int v) {
        this.setStartIconContentDescription((v == 0 ? null : this.getResources().getText(v)));
    }

    public void setStartIconContentDescription(CharSequence charSequence0) {
        CheckableImageButton checkableImageButton0 = this.c.e;
        if(checkableImageButton0.getContentDescription() != charSequence0) {
            checkableImageButton0.setContentDescription(charSequence0);
        }
    }

    public void setStartIconDrawable(int v) {
        this.setStartIconDrawable((v == 0 ? null : m.a.getDrawable(this.getContext(), v)));
    }

    public void setStartIconDrawable(Drawable drawable0) {
        this.c.b(drawable0);
    }

    public void setStartIconMinSize(int v) {
        z z0 = this.c;
        if(v >= 0) {
            if(v != z0.h) {
                z0.h = v;
                z0.e.setMinimumWidth(v);
                z0.e.setMinimumHeight(v);
            }
            return;
        }
        z0.getClass();
        throw new IllegalArgumentException("startIconSize cannot be less than 0");
    }

    public void setStartIconOnClickListener(View.OnClickListener view$OnClickListener0) {
        View.OnLongClickListener view$OnLongClickListener0 = this.c.j;
        this.c.e.setOnClickListener(view$OnClickListener0);
        com.bumptech.glide.h.b0(this.c.e, view$OnLongClickListener0);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener view$OnLongClickListener0) {
        this.c.j = view$OnLongClickListener0;
        this.c.e.setOnLongClickListener(view$OnLongClickListener0);
        com.bumptech.glide.h.b0(this.c.e, view$OnLongClickListener0);
    }

    public void setStartIconScaleType(ImageView.ScaleType imageView$ScaleType0) {
        this.c.i = imageView$ScaleType0;
        this.c.e.setScaleType(imageView$ScaleType0);
    }

    public void setStartIconTintList(ColorStateList colorStateList0) {
        z z0 = this.c;
        if(z0.f != colorStateList0) {
            z0.f = colorStateList0;
            com.bumptech.glide.h.d(z0.b, z0.e, colorStateList0, z0.g);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode porterDuff$Mode0) {
        z z0 = this.c;
        if(z0.g != porterDuff$Mode0) {
            z0.g = porterDuff$Mode0;
            com.bumptech.glide.h.d(z0.b, z0.e, z0.f, porterDuff$Mode0);
        }
    }

    public void setStartIconVisible(boolean z) {
        this.c.c(z);
    }

    public void setSuffixText(CharSequence charSequence0) {
        this.d.getClass();
        this.d.q = TextUtils.isEmpty(charSequence0) ? null : charSequence0;
        this.d.r.setText(charSequence0);
        this.d.n();
    }

    public void setSuffixTextAppearance(int v) {
        androidx.core.widget.K.setTextAppearance(this.d.r, v);
    }

    public void setSuffixTextColor(ColorStateList colorStateList0) {
        this.d.r.setTextColor(colorStateList0);
    }

    public void setTextInputAccessibilityDelegate(D d0) {
        EditText editText0 = this.e;
        if(editText0 != null) {
            G0.setAccessibilityDelegate(editText0, d0);
        }
    }

    public void setTypeface(Typeface typeface0) {
        if(typeface0 != this.c0) {
            this.c0 = typeface0;
            this.v0.setTypefaces(typeface0);
            u u0 = this.k;
            if(typeface0 != u0.B) {
                u0.B = typeface0;
                AppCompatTextView appCompatTextView0 = u0.r;
                if(appCompatTextView0 != null) {
                    appCompatTextView0.setTypeface(typeface0);
                }
                AppCompatTextView appCompatTextView1 = u0.y;
                if(appCompatTextView1 != null) {
                    appCompatTextView1.setTypeface(typeface0);
                }
            }
            AppCompatTextView appCompatTextView2 = this.p;
            if(appCompatTextView2 != null) {
                appCompatTextView2.setTypeface(typeface0);
            }
        }
    }

    public final void t() {
        if(this.P != 1) {
            FrameLayout frameLayout0 = this.b;
            LinearLayout.LayoutParams linearLayout$LayoutParams0 = (LinearLayout.LayoutParams)frameLayout0.getLayoutParams();
            int v = this.c();
            if(v != linearLayout$LayoutParams0.topMargin) {
                linearLayout$LayoutParams0.topMargin = v;
                frameLayout0.requestLayout();
            }
        }
    }

    public final void u(boolean z, boolean z1) {
        boolean z2 = this.isEnabled();
        boolean z3 = this.e != null && !TextUtils.isEmpty(this.e.getText());
        boolean z4 = this.e != null && this.e.hasFocus();
        ColorStateList colorStateList0 = this.j0;
        h h0 = this.v0;
        if(colorStateList0 != null) {
            h0.setCollapsedAndExpandedTextColor(colorStateList0);
        }
        Editable editable0 = null;
        if(!z2) {
            h0.setCollapsedAndExpandedTextColor(ColorStateList.valueOf((this.j0 == null ? this.t0 : this.j0.getColorForState(new int[]{0xFEFEFF62}, this.t0))));
        }
        else if(this.m()) {
            AppCompatTextView appCompatTextView0 = this.k.r;
            h0.setCollapsedAndExpandedTextColor((appCompatTextView0 == null ? null : appCompatTextView0.getTextColors()));
        }
        else if(this.n) {
            AppCompatTextView appCompatTextView1 = this.p;
            if(appCompatTextView1 != null) {
                h0.setCollapsedAndExpandedTextColor(appCompatTextView1.getTextColors());
                goto label_24;
            }
            goto label_20;
        }
        else {
        label_20:
            if(z4) {
                ColorStateList colorStateList1 = this.k0;
                if(colorStateList1 != null) {
                    h0.setCollapsedTextColor(colorStateList1);
                }
            }
        }
    label_24:
        q q0 = this.d;
        z z5 = this.c;
        if(!z3 && this.w0 && (!this.isEnabled() || !z4)) {
            if(z1 || !this.u0) {
                if(this.y0 != null && this.y0.isRunning()) {
                    this.y0.cancel();
                }
                if(!z || !this.x0) {
                    h0.setExpansionFraction(0.0f);
                }
                else {
                    this.a(0.0f);
                }
                if(this.e() && !((i)this.G).z.v.isEmpty() && this.e()) {
                    ((i)this.G).l(0.0f, 0.0f, 0.0f, 0.0f);
                }
                this.u0 = true;
                AppCompatTextView appCompatTextView2 = this.u;
                if(appCompatTextView2 != null && this.t) {
                    appCompatTextView2.setText(null);
                    M.beginDelayedTransition(this.b, this.y);
                    this.u.setVisibility(4);
                }
                z5.k = true;
                z5.e();
                q0.s = true;
                q0.n();
            }
        }
        else if(z1 || this.u0) {
            if(this.y0 != null && this.y0.isRunning()) {
                this.y0.cancel();
            }
            if(!z || !this.x0) {
                h0.setExpansionFraction(1.0f);
            }
            else {
                this.a(1.0f);
            }
            this.u0 = false;
            if(this.e()) {
                this.j();
            }
            EditText editText0 = this.e;
            if(editText0 != null) {
                editable0 = editText0.getText();
            }
            this.v(editable0);
            z5.k = false;
            z5.e();
            q0.s = false;
            q0.n();
        }
    }

    public final void v(Editable editable0) {
        int v = ((m)this.o).countLength(editable0);
        FrameLayout frameLayout0 = this.b;
        if(v != 0 || this.u0) {
            AppCompatTextView appCompatTextView0 = this.u;
            if(appCompatTextView0 != null && this.t) {
                appCompatTextView0.setText(null);
                M.beginDelayedTransition(frameLayout0, this.y);
                this.u.setVisibility(4);
            }
        }
        else if(this.u != null && this.t && !TextUtils.isEmpty(this.s)) {
            this.u.setText(this.s);
            M.beginDelayedTransition(frameLayout0, this.x);
            this.u.setVisibility(0);
            this.u.bringToFront();
            this.announceForAccessibility(this.s);
        }
    }

    public final void w(boolean z, boolean z1) {
        int v = this.o0.getDefaultColor();
        int v1 = this.o0.getColorForState(new int[]{0x1010367, 0x101009E}, v);
        int v2 = this.o0.getColorForState(new int[]{0x10102FE, 0x101009E}, v);
        if(z) {
            this.U = v2;
            return;
        }
        if(z1) {
            this.U = v1;
            return;
        }
        this.U = v;
    }

    public final void x() {
        boolean z = false;
        if(this.G != null && this.P != 0) {
            boolean z1 = this.isFocused() || this.e != null && this.e.hasFocus();
            if(this.isHovered() || this.e != null && this.e.isHovered()) {
                z = true;
            }
            if(!this.isEnabled()) {
                this.U = this.t0;
            }
            else if(!this.m()) {
                if(this.n) {
                    AppCompatTextView appCompatTextView0 = this.p;
                    if(appCompatTextView0 == null) {
                        goto label_22;
                    }
                    else if(this.o0 != null) {
                        this.w(z1, z);
                    }
                    else {
                        this.U = appCompatTextView0.getCurrentTextColor();
                    }
                }
                else {
                label_22:
                    if(z1) {
                        this.U = this.n0;
                    }
                    else if(z) {
                        this.U = this.m0;
                    }
                    else {
                        this.U = this.l0;
                    }
                }
            }
            else if(this.o0 != null) {
                this.w(z1, z);
            }
            else {
                this.U = this.getErrorCurrentTextColors();
            }
            if(Build.VERSION.SDK_INT >= 29) {
                this.p();
            }
            q q0 = this.d;
            q0.l();
            TextInputLayout textInputLayout0 = q0.b;
            com.bumptech.glide.h.a0(textInputLayout0, q0.d, q0.e);
            CheckableImageButton checkableImageButton0 = q0.h;
            com.bumptech.glide.h.a0(textInputLayout0, checkableImageButton0, q0.l);
            if(q0.b() instanceof v5.l) {
                if(!textInputLayout0.m() || checkableImageButton0.getDrawable() == null) {
                    com.bumptech.glide.h.d(textInputLayout0, checkableImageButton0, q0.l, q0.m);
                }
                else {
                    Drawable drawable0 = y0.c.wrap(checkableImageButton0.getDrawable()).mutate();
                    y0.c.setTint(drawable0, textInputLayout0.getErrorCurrentTextColors());
                    checkableImageButton0.setImageDrawable(drawable0);
                }
            }
            this.refreshStartIconDrawableState();
            if(this.P == 2) {
                int v = this.R;
                this.R = !z1 || !this.isEnabled() ? this.S : this.T;
                if(this.R != v && this.e() && !this.u0) {
                    if(this.e()) {
                        ((i)this.G).l(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    this.j();
                }
            }
            if(this.P == 1) {
                if(!this.isEnabled()) {
                    this.V = this.q0;
                }
                else if(z && !z1) {
                    this.V = this.s0;
                }
                else if(z1) {
                    this.V = this.r0;
                }
                else {
                    this.V = this.p0;
                }
            }
            this.b();
        }
    }
}

