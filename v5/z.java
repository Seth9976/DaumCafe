package v5;

import O4.f;
import O4.h;
import O4.l;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View.OnLongClickListener;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.EditText;
import android.widget.FrameLayout.LayoutParams;
import android.widget.ImageView.ScaleType;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.G0;
import androidx.core.view.G;
import androidx.core.widget.K;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.internal.V;
import com.google.android.material.textfield.TextInputLayout;
import m5.d;
import r.T1;

public final class z extends LinearLayout {
    public final TextInputLayout b;
    public final AppCompatTextView c;
    public CharSequence d;
    public final CheckableImageButton e;
    public ColorStateList f;
    public PorterDuff.Mode g;
    public int h;
    public ImageView.ScaleType i;
    public View.OnLongClickListener j;
    public boolean k;

    public z(TextInputLayout textInputLayout0, T1 t10) {
        super(textInputLayout0.getContext());
        this.b = textInputLayout0;
        this.setVisibility(8);
        this.setOrientation(0);
        this.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 0x800003));
        CheckableImageButton checkableImageButton0 = (CheckableImageButton)LayoutInflater.from(this.getContext()).inflate(h.design_text_input_start_icon, this, false);
        this.e = checkableImageButton0;
        AppCompatTextView appCompatTextView0 = new AppCompatTextView(this.getContext());
        this.c = appCompatTextView0;
        if(d.isFontScaleAtLeast1_3(this.getContext())) {
            G.setMarginEnd(((ViewGroup.MarginLayoutParams)checkableImageButton0.getLayoutParams()), 0);
        }
        View.OnLongClickListener view$OnLongClickListener0 = this.j;
        CharSequence charSequence0 = null;
        checkableImageButton0.setOnClickListener(null);
        com.bumptech.glide.h.b0(checkableImageButton0, view$OnLongClickListener0);
        this.j = null;
        checkableImageButton0.setOnLongClickListener(null);
        com.bumptech.glide.h.b0(checkableImageButton0, null);
        if(t10.hasValue(l.TextInputLayout_startIconTint)) {
            this.f = d.getColorStateList(this.getContext(), t10, l.TextInputLayout_startIconTint);
        }
        if(t10.hasValue(l.TextInputLayout_startIconTintMode)) {
            this.g = V.parseTintMode(t10.getInt(l.TextInputLayout_startIconTintMode, -1), null);
        }
        if(t10.hasValue(l.TextInputLayout_startIconDrawable)) {
            this.b(t10.getDrawable(l.TextInputLayout_startIconDrawable));
            if(t10.hasValue(l.TextInputLayout_startIconContentDescription)) {
                CharSequence charSequence1 = t10.getText(l.TextInputLayout_startIconContentDescription);
                if(checkableImageButton0.getContentDescription() != charSequence1) {
                    checkableImageButton0.setContentDescription(charSequence1);
                }
            }
            checkableImageButton0.setCheckable(t10.getBoolean(l.TextInputLayout_startIconCheckable, true));
        }
        int v = t10.getDimensionPixelSize(l.TextInputLayout_startIconMinSize, this.getResources().getDimensionPixelSize(O4.d.mtrl_min_touch_target_size));
        if(v < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if(v != this.h) {
            this.h = v;
            checkableImageButton0.setMinimumWidth(v);
            checkableImageButton0.setMinimumHeight(v);
        }
        if(t10.hasValue(l.TextInputLayout_startIconScaleType)) {
            ImageView.ScaleType imageView$ScaleType0 = com.bumptech.glide.h.u(t10.getInt(l.TextInputLayout_startIconScaleType, -1));
            this.i = imageView$ScaleType0;
            checkableImageButton0.setScaleType(imageView$ScaleType0);
        }
        appCompatTextView0.setVisibility(8);
        appCompatTextView0.setId(f.textinput_prefix_text);
        appCompatTextView0.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        G0.setAccessibilityLiveRegion(appCompatTextView0, 1);
        K.setTextAppearance(appCompatTextView0, t10.getResourceId(l.TextInputLayout_prefixTextAppearance, 0));
        if(t10.hasValue(l.TextInputLayout_prefixTextColor)) {
            appCompatTextView0.setTextColor(t10.getColorStateList(l.TextInputLayout_prefixTextColor));
        }
        CharSequence charSequence2 = t10.getText(l.TextInputLayout_prefixText);
        if(!TextUtils.isEmpty(charSequence2)) {
            charSequence0 = charSequence2;
        }
        this.d = charSequence0;
        appCompatTextView0.setText(charSequence2);
        this.e();
        this.addView(checkableImageButton0);
        this.addView(appCompatTextView0);
    }

    public final int a() {
        int v1;
        CheckableImageButton checkableImageButton0 = this.e;
        if(checkableImageButton0.getVisibility() == 0) {
            int v = checkableImageButton0.getMeasuredWidth();
            v1 = G.getMarginEnd(((ViewGroup.MarginLayoutParams)checkableImageButton0.getLayoutParams())) + v;
        }
        else {
            v1 = 0;
        }
        int v2 = G0.getPaddingStart(this);
        return G0.getPaddingStart(this.c) + v2 + v1;
    }

    public final void b(Drawable drawable0) {
        CheckableImageButton checkableImageButton0 = this.e;
        checkableImageButton0.setImageDrawable(drawable0);
        if(drawable0 != null) {
            com.bumptech.glide.h.d(this.b, checkableImageButton0, this.f, this.g);
            this.c(true);
            com.bumptech.glide.h.a0(this.b, checkableImageButton0, this.f);
            return;
        }
        this.c(false);
        View.OnLongClickListener view$OnLongClickListener0 = this.j;
        checkableImageButton0.setOnClickListener(null);
        com.bumptech.glide.h.b0(checkableImageButton0, view$OnLongClickListener0);
        this.j = null;
        checkableImageButton0.setOnLongClickListener(null);
        com.bumptech.glide.h.b0(checkableImageButton0, null);
        if(checkableImageButton0.getContentDescription() != null) {
            checkableImageButton0.setContentDescription(null);
        }
    }

    public final void c(boolean z) {
        CheckableImageButton checkableImageButton0 = this.e;
        int v = 0;
        if(checkableImageButton0.getVisibility() == 0 != z) {
            if(!z) {
                v = 8;
            }
            checkableImageButton0.setVisibility(v);
            this.d();
            this.e();
        }
    }

    public final void d() {
        EditText editText0 = this.b.e;
        if(editText0 == null) {
            return;
        }
        int v = this.e.getVisibility() == 0 ? 0 : G0.getPaddingStart(editText0);
        int v1 = editText0.getCompoundPaddingTop();
        int v2 = this.getContext().getResources().getDimensionPixelSize(O4.d.material_input_text_to_prefix_suffix_padding);
        int v3 = editText0.getCompoundPaddingBottom();
        G0.setPaddingRelative(this.c, v, v1, v2, v3);
    }

    public final void e() {
        int v = 8;
        int v1 = this.d == null || this.k ? 8 : 0;
        if(this.e.getVisibility() == 0 || v1 == 0) {
            v = 0;
        }
        this.setVisibility(v);
        this.c.setVisibility(v1);
        this.b.q();
    }

    @Override  // android.widget.LinearLayout
    public final void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        this.d();
    }
}

