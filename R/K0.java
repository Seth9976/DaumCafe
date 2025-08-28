package r;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources.NotFoundException;
import android.content.res.TypedArray;
import android.graphics.PorterDuff.Mode;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.core.view.G0;
import androidx.core.widget.K;
import java.lang.ref.WeakReference;
import k.j;

public final class k0 {
    public final TextView a;
    public Q1 b;
    public Q1 c;
    public Q1 d;
    public Q1 e;
    public Q1 f;
    public Q1 g;
    public Q1 h;
    public final s0 i;
    public int j;
    public int k;
    public Typeface l;
    public boolean m;

    public k0(TextView textView0) {
        super();
        this.j = 0;
        this.k = -1;
        this.a = textView0;
        this.i = new s0(textView0);
    }

    public final void a(Drawable drawable0, Q1 q10) {
        if(drawable0 != null && q10 != null) {
            E.a(drawable0, q10, this.a.getDrawableState());
        }
    }

    public final void b() {
        TextView textView0 = this.a;
        if(this.b != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] arr_drawable = textView0.getCompoundDrawables();
            this.a(arr_drawable[0], this.b);
            this.a(arr_drawable[1], this.c);
            this.a(arr_drawable[2], this.d);
            this.a(arr_drawable[3], this.e);
        }
        if(this.f != null || this.g != null) {
            Drawable[] arr_drawable1 = textView0.getCompoundDrawablesRelative();
            this.a(arr_drawable1[0], this.f);
            this.a(arr_drawable1[2], this.g);
        }
    }

    public static Q1 c(Context context0, E e0, int v) {
        ColorStateList colorStateList0;
        __monitor_enter(e0);
        try {
            colorStateList0 = e0.a.c(context0, v);
        }
        catch(Throwable throwable0) {
            __monitor_exit(e0);
            throw throwable0;
        }
        __monitor_exit(e0);
        if(colorStateList0 != null) {
            Q1 q10 = new Q1();
            q10.mHasTintList = true;
            q10.mTintList = colorStateList0;
            return q10;
        }
        return null;
    }

    public final ColorStateList d() {
        return this.h == null ? null : this.h.mTintList;
    }

    public final PorterDuff.Mode e() {
        return this.h == null ? null : this.h.mTintMode;
    }

    public final void f(AttributeSet attributeSet0, int v) {
        int v16;
        float f3;
        String s1;
        String s;
        boolean z1;
        boolean z;
        TextView textView0 = this.a;
        Context context0 = textView0.getContext();
        E e0 = E.get();
        T1 t10 = T1.obtainStyledAttributes(context0, attributeSet0, j.AppCompatTextHelper, v, 0);
        G0.saveAttributeDataForStyleable(textView0, textView0.getContext(), j.AppCompatTextHelper, attributeSet0, t10.getWrappedTypeArray(), v, 0);
        int v1 = t10.getResourceId(j.AppCompatTextHelper_android_textAppearance, -1);
        if(t10.hasValue(j.AppCompatTextHelper_android_drawableLeft)) {
            this.b = k0.c(context0, e0, t10.getResourceId(j.AppCompatTextHelper_android_drawableLeft, 0));
        }
        if(t10.hasValue(j.AppCompatTextHelper_android_drawableTop)) {
            this.c = k0.c(context0, e0, t10.getResourceId(j.AppCompatTextHelper_android_drawableTop, 0));
        }
        if(t10.hasValue(j.AppCompatTextHelper_android_drawableRight)) {
            this.d = k0.c(context0, e0, t10.getResourceId(j.AppCompatTextHelper_android_drawableRight, 0));
        }
        if(t10.hasValue(j.AppCompatTextHelper_android_drawableBottom)) {
            this.e = k0.c(context0, e0, t10.getResourceId(j.AppCompatTextHelper_android_drawableBottom, 0));
        }
        if(t10.hasValue(j.AppCompatTextHelper_android_drawableStart)) {
            this.f = k0.c(context0, e0, t10.getResourceId(j.AppCompatTextHelper_android_drawableStart, 0));
        }
        if(t10.hasValue(j.AppCompatTextHelper_android_drawableEnd)) {
            this.g = k0.c(context0, e0, t10.getResourceId(j.AppCompatTextHelper_android_drawableEnd, 0));
        }
        t10.recycle();
        TransformationMethod transformationMethod0 = textView0.getTransformationMethod();
        if(v1 == -1) {
            z = false;
            z1 = false;
            s = null;
            s1 = null;
        }
        else {
            T1 t11 = T1.obtainStyledAttributes(context0, v1, j.TextAppearance);
            if(transformationMethod0 instanceof PasswordTransformationMethod || !t11.hasValue(j.TextAppearance_textAllCaps)) {
                z = false;
                z1 = false;
            }
            else {
                z = t11.getBoolean(j.TextAppearance_textAllCaps, false);
                z1 = true;
            }
            this.j(context0, t11);
            s = t11.hasValue(j.TextAppearance_textLocale) ? t11.getString(j.TextAppearance_textLocale) : null;
            s1 = t11.hasValue(j.TextAppearance_fontVariationSettings) ? t11.getString(j.TextAppearance_fontVariationSettings) : null;
            t11.recycle();
        }
        T1 t12 = T1.obtainStyledAttributes(context0, attributeSet0, j.TextAppearance, v, 0);
        if(!(transformationMethod0 instanceof PasswordTransformationMethod) && t12.hasValue(j.TextAppearance_textAllCaps)) {
            z = t12.getBoolean(j.TextAppearance_textAllCaps, false);
            z1 = true;
        }
        if(t12.hasValue(j.TextAppearance_textLocale)) {
            s = t12.getString(j.TextAppearance_textLocale);
        }
        if(t12.hasValue(j.TextAppearance_fontVariationSettings)) {
            s1 = t12.getString(j.TextAppearance_fontVariationSettings);
        }
        if(t12.hasValue(j.TextAppearance_android_textSize) && t12.getDimensionPixelSize(j.TextAppearance_android_textSize, -1) == 0) {
            textView0.setTextSize(0, 0.0f);
        }
        this.j(context0, t12);
        t12.recycle();
        if(!(transformationMethod0 instanceof PasswordTransformationMethod) && z1) {
            textView0.setAllCaps(z);
        }
        Typeface typeface0 = this.l;
        if(typeface0 != null) {
            if(this.k == -1) {
                textView0.setTypeface(typeface0, this.j);
            }
            else {
                textView0.setTypeface(typeface0);
            }
        }
        if(s1 != null) {
            i0.d(textView0, s1);
        }
        if(s != null) {
            h0.b(textView0, h0.a(s));
        }
        TypedArray typedArray0 = this.i.h.obtainStyledAttributes(attributeSet0, j.AppCompatTextView, v, 0);
        Context context1 = this.i.g.getContext();
        Context context2 = this.i.h;
        s0 s00 = this.i;
        G0.saveAttributeDataForStyleable(this.i.g, context1, j.AppCompatTextView, attributeSet0, typedArray0, v, 0);
        if(typedArray0.hasValue(j.AppCompatTextView_autoSizeTextType)) {
            s00.a = typedArray0.getInt(j.AppCompatTextView_autoSizeTextType, 0);
        }
        float f = typedArray0.hasValue(j.AppCompatTextView_autoSizeStepGranularity) ? typedArray0.getDimension(j.AppCompatTextView_autoSizeStepGranularity, -1.0f) : -1.0f;
        float f1 = typedArray0.hasValue(j.AppCompatTextView_autoSizeMinTextSize) ? typedArray0.getDimension(j.AppCompatTextView_autoSizeMinTextSize, -1.0f) : -1.0f;
        float f2 = typedArray0.hasValue(j.AppCompatTextView_autoSizeMaxTextSize) ? typedArray0.getDimension(j.AppCompatTextView_autoSizeMaxTextSize, -1.0f) : -1.0f;
        if(typedArray0.hasValue(j.AppCompatTextView_autoSizePresetSizes)) {
            int v2 = typedArray0.getResourceId(j.AppCompatTextView_autoSizePresetSizes, 0);
            if(v2 > 0) {
                TypedArray typedArray1 = typedArray0.getResources().obtainTypedArray(v2);
                int v3 = typedArray1.length();
                int[] arr_v = new int[v3];
                if(v3 > 0) {
                    for(int v4 = 0; v4 < v3; ++v4) {
                        arr_v[v4] = typedArray1.getDimensionPixelSize(v4, -1);
                    }
                    int[] arr_v1 = s0.a(arr_v);
                    s00.e = arr_v1;
                    s00.f = arr_v1.length > 0;
                    if(arr_v1.length > 0) {
                        s00.a = 1;
                        s00.c = (float)arr_v1[0];
                        s00.d = (float)arr_v1[arr_v1.length - 1];
                        s00.b = -1.0f;
                    }
                }
                typedArray1.recycle();
            }
        }
        typedArray0.recycle();
        if(!s00.b()) {
            s00.a = 0;
        }
        else if(s00.a == 1) {
            if(!s00.f) {
                DisplayMetrics displayMetrics0 = context2.getResources().getDisplayMetrics();
                if(f1 == -1.0f) {
                    f1 = TypedValue.applyDimension(2, 12.0f, displayMetrics0);
                }
                if(f2 == -1.0f) {
                    f2 = TypedValue.applyDimension(2, 112.0f, displayMetrics0);
                }
                if(f == -1.0f) {
                    f = 1.0f;
                }
                if(Float.compare(f1, 0.0f) <= 0) {
                    throw new IllegalArgumentException("Minimum auto-size text size (" + f1 + "px) is less or equal to (0px)");
                }
                if(f2 <= f1) {
                    throw new IllegalArgumentException("Maximum auto-size text size (" + f2 + "px) is less or equal to minimum auto-size text size (" + f1 + "px)");
                }
                if(f <= 0.0f) {
                    throw new IllegalArgumentException("The auto-size step granularity (" + f + "px) is less or equal to (0px)");
                }
                s00.a = 1;
                s00.c = f1;
                s00.d = f2;
                s00.b = f;
                s00.f = false;
            }
            if(s00.b() && s00.a == 1 && (!s00.f || s00.e.length == 0)) {
                int v5 = ((int)Math.floor((s00.d - s00.c) / s00.b)) + 1;
                int[] arr_v2 = new int[v5];
                for(int v6 = 0; v6 < v5; ++v6) {
                    arr_v2[v6] = Math.round(((float)v6) * s00.b + s00.c);
                }
                s00.e = s0.a(arr_v2);
            }
        }
        if(s00.a != 0) {
            int[] arr_v3 = s00.e;
            if(arr_v3.length > 0) {
                if(((float)i0.a(textView0)) == -1.0f) {
                    i0.c(textView0, arr_v3, 0);
                }
                else {
                    i0.b(textView0, Math.round(s00.c), Math.round(s00.d), Math.round(s00.b), 0);
                }
            }
        }
        T1 t13 = T1.obtainStyledAttributes(context0, attributeSet0, j.AppCompatTextView);
        int v7 = t13.getResourceId(j.AppCompatTextView_drawableLeftCompat, -1);
        Drawable drawable0 = v7 == -1 ? null : e0.getDrawable(context0, v7);
        int v8 = t13.getResourceId(j.AppCompatTextView_drawableTopCompat, -1);
        Drawable drawable1 = v8 == -1 ? null : e0.getDrawable(context0, v8);
        int v9 = t13.getResourceId(j.AppCompatTextView_drawableRightCompat, -1);
        Drawable drawable2 = v9 == -1 ? null : e0.getDrawable(context0, v9);
        int v10 = t13.getResourceId(j.AppCompatTextView_drawableBottomCompat, -1);
        Drawable drawable3 = v10 == -1 ? null : e0.getDrawable(context0, v10);
        int v11 = t13.getResourceId(j.AppCompatTextView_drawableStartCompat, -1);
        Drawable drawable4 = v11 == -1 ? null : e0.getDrawable(context0, v11);
        int v12 = t13.getResourceId(j.AppCompatTextView_drawableEndCompat, -1);
        Drawable drawable5 = v12 == -1 ? null : e0.getDrawable(context0, v12);
        if(drawable4 != null || drawable5 != null) {
            Drawable[] arr_drawable2 = textView0.getCompoundDrawablesRelative();
            if(drawable4 == null) {
                drawable4 = arr_drawable2[0];
            }
            if(drawable1 == null) {
                drawable1 = arr_drawable2[1];
            }
            if(drawable5 == null) {
                drawable5 = arr_drawable2[2];
            }
            if(drawable3 == null) {
                drawable3 = arr_drawable2[3];
            }
            textView0.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable4, drawable1, drawable5, drawable3);
        }
        else if(drawable0 != null || drawable1 != null || drawable2 != null || drawable3 != null) {
            Drawable[] arr_drawable = textView0.getCompoundDrawablesRelative();
            Drawable drawable6 = arr_drawable[0];
            if(drawable6 != null || arr_drawable[2] != null) {
                if(drawable1 == null) {
                    drawable1 = arr_drawable[1];
                }
                if(drawable3 == null) {
                    drawable3 = arr_drawable[3];
                }
                textView0.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable6, drawable1, arr_drawable[2], drawable3);
            }
            else {
                Drawable[] arr_drawable1 = textView0.getCompoundDrawables();
                if(drawable0 == null) {
                    drawable0 = arr_drawable1[0];
                }
                if(drawable1 == null) {
                    drawable1 = arr_drawable1[1];
                }
                if(drawable2 == null) {
                    drawable2 = arr_drawable1[2];
                }
                if(drawable3 == null) {
                    drawable3 = arr_drawable1[3];
                }
                textView0.setCompoundDrawablesWithIntrinsicBounds(drawable0, drawable1, drawable2, drawable3);
            }
        }
        if(t13.hasValue(j.AppCompatTextView_drawableTint)) {
            K.setCompoundDrawableTintList(textView0, t13.getColorStateList(j.AppCompatTextView_drawableTint));
        }
        if(t13.hasValue(j.AppCompatTextView_drawableTintMode)) {
            K.setCompoundDrawableTintMode(textView0, A0.parseTintMode(t13.getInt(j.AppCompatTextView_drawableTintMode, -1), null));
        }
        int v13 = t13.getDimensionPixelSize(j.AppCompatTextView_firstBaselineToTopHeight, -1);
        int v14 = t13.getDimensionPixelSize(j.AppCompatTextView_lastBaselineToBottomHeight, -1);
        if(t13.hasValue(j.AppCompatTextView_lineHeight)) {
            TypedValue typedValue0 = t13.peekValue(j.AppCompatTextView_lineHeight);
            if(typedValue0 == null || typedValue0.type != 5) {
                f3 = (float)t13.getDimensionPixelSize(j.AppCompatTextView_lineHeight, -1);
                v16 = -1;
            }
            else {
                int v15 = typedValue0.data & 15;
                f3 = TypedValue.complexToFloat(typedValue0.data);
                v16 = v15;
            }
        }
        else {
            v16 = -1;
            f3 = -1.0f;
        }
        t13.recycle();
        if(v13 != -1) {
            K.setFirstBaselineToTopHeight(textView0, v13);
        }
        if(v14 != -1) {
            K.setLastBaselineToBottomHeight(textView0, v14);
        }
        if(f3 != -1.0f) {
            if(v16 == -1) {
                K.setLineHeight(textView0, ((int)f3));
                return;
            }
            K.setLineHeight(textView0, v16, f3);
        }
    }

    public final void g(Context context0, int v) {
        T1 t10 = T1.obtainStyledAttributes(context0, v, j.TextAppearance);
        boolean z = t10.hasValue(j.TextAppearance_textAllCaps);
        TextView textView0 = this.a;
        if(z) {
            textView0.setAllCaps(t10.getBoolean(j.TextAppearance_textAllCaps, false));
        }
        if(t10.hasValue(j.TextAppearance_android_textSize) && t10.getDimensionPixelSize(j.TextAppearance_android_textSize, -1) == 0) {
            textView0.setTextSize(0, 0.0f);
        }
        this.j(context0, t10);
        if(t10.hasValue(j.TextAppearance_fontVariationSettings)) {
            String s = t10.getString(j.TextAppearance_fontVariationSettings);
            if(s != null) {
                i0.d(textView0, s);
            }
        }
        t10.recycle();
        Typeface typeface0 = this.l;
        if(typeface0 != null) {
            textView0.setTypeface(typeface0, this.j);
        }
    }

    public final void h(ColorStateList colorStateList0) {
        if(this.h == null) {
            this.h = new Q1();
        }
        this.h.mTintList = colorStateList0;
        this.h.mHasTintList = colorStateList0 != null;
        this.b = this.h;
        this.c = this.h;
        this.d = this.h;
        this.e = this.h;
        this.f = this.h;
        this.g = this.h;
    }

    public final void i(PorterDuff.Mode porterDuff$Mode0) {
        if(this.h == null) {
            this.h = new Q1();
        }
        this.h.mTintMode = porterDuff$Mode0;
        this.h.mHasTintMode = porterDuff$Mode0 != null;
        this.b = this.h;
        this.c = this.h;
        this.d = this.h;
        this.e = this.h;
        this.f = this.h;
        this.g = this.h;
    }

    public final void j(Context context0, T1 t10) {
        this.j = t10.getInt(j.TextAppearance_android_textStyle, this.j);
        int v = t10.getInt(j.TextAppearance_android_textFontWeight, -1);
        this.k = v;
        if(v != -1) {
            this.j &= 2;
        }
        boolean z = true;
        if(!t10.hasValue(j.TextAppearance_android_fontFamily) && !t10.hasValue(j.TextAppearance_fontFamily)) {
            if(t10.hasValue(j.TextAppearance_android_typeface)) {
                this.m = false;
                int v1 = t10.getInt(j.TextAppearance_android_typeface, 1);
                switch(v1) {
                    case 1: {
                        this.l = Typeface.SANS_SERIF;
                        break;
                    }
                    case 2: {
                        this.l = Typeface.SERIF;
                        return;
                    label_14:
                        if(v1 == 3) {
                            this.l = Typeface.MONOSPACE;
                            return;
                        }
                        break;
                    }
                    default: {
                        goto label_14;
                    }
                }
            }
            return;
        }
        this.l = null;
        int v2 = t10.hasValue(j.TextAppearance_fontFamily) ? j.TextAppearance_fontFamily : j.TextAppearance_android_fontFamily;
        int v3 = this.k;
        int v4 = this.j;
        if(!context0.isRestricted()) {
            f0 f00 = new f0(this, v3, v4, new WeakReference(this.a));
            try {
                Typeface typeface0 = t10.getFont(v2, this.j, f00);
                if(typeface0 != null) {
                    this.l = this.k == -1 ? typeface0 : j0.a(Typeface.create(typeface0, 0), this.k, (this.j & 2) != 0);
                }
                this.m = this.l == null;
            }
            catch(UnsupportedOperationException | Resources.NotFoundException unused_ex) {
            }
        }
        if(this.l == null) {
            String s = t10.getString(v2);
            if(s != null) {
                if(this.k != -1) {
                    Typeface typeface1 = Typeface.create(s, 0);
                    int v5 = this.k;
                    if((this.j & 2) == 0) {
                        z = false;
                    }
                    this.l = j0.a(typeface1, v5, z);
                    return;
                }
                this.l = Typeface.create(s, this.j);
            }
        }
    }
}

