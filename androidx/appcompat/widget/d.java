package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources.Theme;
import android.content.res.TypedArray;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewTreeObserver;
import android.widget.Adapter;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.core.view.l0;
import k.a;
import k.g;
import k.j;
import p.e;
import r.A;
import r.O1;
import r.T1;
import r.T;
import r.U;
import r.W;
import r.X;
import r.b0;
import r.c0;

public final class d extends Spinner implements l0 {
    public final A b;
    public final Context c;
    public final T d;
    public SpinnerAdapter e;
    public final boolean f;
    public final c0 g;
    public int h;
    public final Rect i;
    public static final int[] j;

    static {
        d.j = new int[]{0x10102F1};
    }

    public d(Context context0) {
        this(context0, null);
    }

    public d(Context context0, int v) {
        this(context0, null, a.spinnerStyle, v);
    }

    public d(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, a.spinnerStyle);
    }

    public d(Context context0, AttributeSet attributeSet0, int v) {
        this(context0, attributeSet0, v, -1);
    }

    public d(Context context0, AttributeSet attributeSet0, int v, int v1) {
        this(context0, attributeSet0, v, v1, null);
    }

    public d(Context context0, AttributeSet attributeSet0, int v, int v1, Resources.Theme resources$Theme0) {
        super(context0, attributeSet0, v);
        TypedArray typedArray1;
        this.i = new Rect();
        O1.checkAppCompatTheme(this, this.getContext());
        T1 t10 = T1.obtainStyledAttributes(context0, attributeSet0, j.Spinner, v, 0);
        this.b = new A(this);
        if(resources$Theme0 == null) {
            int v2 = t10.getResourceId(j.Spinner_popupTheme, 0);
            this.c = v2 == 0 ? context0 : new e(context0, v2);
        }
        else {
            this.c = new e(context0, resources$Theme0);
        }
        TypedArray typedArray0 = null;
        if(v1 == -1) {
            try {
                typedArray1 = null;
                typedArray1 = context0.obtainStyledAttributes(attributeSet0, d.j, v, 0);
                goto label_20;
            }
            catch(Exception exception0) {
                goto label_24;
            }
            catch(Throwable throwable0) {
            }
            goto label_29;
            try {
                try {
                label_20:
                    if(typedArray1.hasValue(0)) {
                        v1 = typedArray1.getInt(0, 0);
                        goto label_32;
                    }
                    else {
                        goto label_34;
                    }
                }
                catch(Exception exception0) {
                label_24:
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", exception0);
                    if(typedArray1 != null) {
                        goto label_32;
                    }
                }
                goto label_35;
            }
            catch(Throwable throwable0) {
                typedArray0 = typedArray1;
            }
        label_29:
            if(typedArray0 != null) {
                typedArray0.recycle();
            }
            throw throwable0;
        label_32:
            typedArray1.recycle();
            goto label_35;
        label_34:
            typedArray1.recycle();
        }
    label_35:
        switch(v1) {
            case 0: {
                W w0 = new W(this);
                this.g = w0;
                w0.setPromptText(t10.getString(j.Spinner_android_prompt));
                break;
            }
            case 1: {
                b0 b00 = new b0(this, this.c, attributeSet0, v);
                T1 t11 = T1.obtainStyledAttributes(this.c, attributeSet0, j.Spinner, v, 0);
                this.h = t11.getLayoutDimension(j.Spinner_android_dropDownWidth, -2);
                b00.setBackgroundDrawable(t11.getDrawable(j.Spinner_android_popupBackground));
                b00.setPromptText(t10.getString(j.Spinner_android_prompt));
                t11.recycle();
                this.g = b00;
                this.d = new T(this, this, b00);
            }
        }
        CharSequence[] arr_charSequence = t10.getTextArray(j.Spinner_android_entries);
        if(arr_charSequence != null) {
            ArrayAdapter arrayAdapter0 = new ArrayAdapter(context0, 0x1090008, arr_charSequence);
            arrayAdapter0.setDropDownViewResource(g.support_simple_spinner_dropdown_item);
            this.setAdapter(arrayAdapter0);
        }
        t10.recycle();
        this.f = true;
        SpinnerAdapter spinnerAdapter0 = this.e;
        if(spinnerAdapter0 != null) {
            this.setAdapter(spinnerAdapter0);
            this.e = null;
        }
        this.b.d(attributeSet0, v);
    }

    public final int a(SpinnerAdapter spinnerAdapter0, Drawable drawable0) {
        int v = 0;
        if(spinnerAdapter0 == null) {
            return 0;
        }
        int v1 = View.MeasureSpec.makeMeasureSpec(this.getMeasuredWidth(), 0);
        int v2 = View.MeasureSpec.makeMeasureSpec(this.getMeasuredHeight(), 0);
        int v3 = Math.max(0, this.getSelectedItemPosition());
        int v4 = Math.min(spinnerAdapter0.getCount(), v3 + 15);
        int v5 = Math.max(0, v4 - 15);
        View view0 = null;
        int v6 = 0;
        while(v5 < v4) {
            int v7 = spinnerAdapter0.getItemViewType(v5);
            if(v7 != v) {
                view0 = null;
                v = v7;
            }
            view0 = spinnerAdapter0.getView(v5, view0, this);
            if(view0.getLayoutParams() == null) {
                view0.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view0.measure(v1, v2);
            v6 = Math.max(v6, view0.getMeasuredWidth());
            ++v5;
        }
        if(drawable0 != null) {
            drawable0.getPadding(this.i);
            return v6 + (this.i.left + this.i.right);
        }
        return v6;
    }

    @Override  // android.view.ViewGroup
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        A a0 = this.b;
        if(a0 != null) {
            a0.a();
        }
    }

    @Override  // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        return this.g == null ? super.getDropDownHorizontalOffset() : this.g.getHorizontalOffset();
    }

    @Override  // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        return this.g == null ? super.getDropDownVerticalOffset() : this.g.getVerticalOffset();
    }

    @Override  // android.widget.Spinner
    public int getDropDownWidth() {
        return this.g == null ? super.getDropDownWidth() : this.h;
    }

    public final c0 getInternalPopup() {
        return this.g;
    }

    @Override  // android.widget.Spinner
    public Drawable getPopupBackground() {
        return this.g == null ? super.getPopupBackground() : this.g.getBackground();
    }

    @Override  // android.widget.Spinner
    public Context getPopupContext() {
        return this.c;
    }

    @Override  // android.widget.Spinner
    public CharSequence getPrompt() {
        return this.g == null ? super.getPrompt() : this.g.getHintText();
    }

    @Override  // androidx.core.view.l0
    public ColorStateList getSupportBackgroundTintList() {
        return this.b == null ? null : this.b.b();
    }

    @Override  // androidx.core.view.l0
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return this.b == null ? null : this.b.c();
    }

    @Override  // android.widget.Spinner
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c0 c00 = this.g;
        if(c00 != null && c00.isShowing()) {
            c00.dismiss();
        }
    }

    @Override  // android.widget.Spinner
    public final void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        if(this.g != null && View.MeasureSpec.getMode(v) == 0x80000000) {
            this.setMeasuredDimension(Math.min(Math.max(this.getMeasuredWidth(), this.a(this.getAdapter(), this.getBackground())), View.MeasureSpec.getSize(v)), this.getMeasuredHeight());
        }
    }

    @Override  // android.widget.Spinner
    public void onRestoreInstanceState(Parcelable parcelable0) {
        super.onRestoreInstanceState(((AppCompatSpinner.SavedState)parcelable0).getSuperState());
        if(((AppCompatSpinner.SavedState)parcelable0).b) {
            ViewTreeObserver viewTreeObserver0 = this.getViewTreeObserver();
            if(viewTreeObserver0 != null) {
                viewTreeObserver0.addOnGlobalLayoutListener(new U(this));
            }
        }
    }

    @Override  // android.widget.Spinner
    public Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new AppCompatSpinner.SavedState(super.onSaveInstanceState());  // 初始化器: Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcelable;)V
        parcelable0.b = this.g != null && this.g.isShowing();
        return parcelable0;
    }

    @Override  // android.widget.Spinner
    public boolean onTouchEvent(MotionEvent motionEvent0) {
        return this.d == null || !this.d.onTouch(this, motionEvent0) ? super.onTouchEvent(motionEvent0) : true;
    }

    @Override  // android.widget.Spinner
    public boolean performClick() {
        c0 c00 = this.g;
        if(c00 != null) {
            if(!c00.isShowing()) {
                int v = this.getTextDirection();
                int v1 = this.getTextAlignment();
                this.g.show(v, v1);
            }
            return true;
        }
        return super.performClick();
    }

    @Override  // android.widget.Spinner
    public void setAdapter(Adapter adapter0) {
        this.setAdapter(((SpinnerAdapter)adapter0));
    }

    @Override  // android.widget.Spinner
    public void setAdapter(SpinnerAdapter spinnerAdapter0) {
        if(!this.f) {
            this.e = spinnerAdapter0;
            return;
        }
        super.setAdapter(spinnerAdapter0);
        c0 c00 = this.g;
        if(c00 != null) {
            c00.setAdapter(new X(spinnerAdapter0, (this.c == null ? this.getContext() : this.c).getTheme()));
        }
    }

    @Override  // android.view.View
    public void setBackgroundDrawable(Drawable drawable0) {
        super.setBackgroundDrawable(drawable0);
        A a0 = this.b;
        if(a0 != null) {
            a0.e();
        }
    }

    @Override  // android.view.View
    public void setBackgroundResource(int v) {
        super.setBackgroundResource(v);
        A a0 = this.b;
        if(a0 != null) {
            a0.f(v);
        }
    }

    @Override  // android.widget.Spinner
    public void setDropDownHorizontalOffset(int v) {
        c0 c00 = this.g;
        if(c00 != null) {
            c00.setHorizontalOriginalOffset(v);
            c00.setHorizontalOffset(v);
            return;
        }
        super.setDropDownHorizontalOffset(v);
    }

    @Override  // android.widget.Spinner
    public void setDropDownVerticalOffset(int v) {
        c0 c00 = this.g;
        if(c00 != null) {
            c00.setVerticalOffset(v);
            return;
        }
        super.setDropDownVerticalOffset(v);
    }

    @Override  // android.widget.Spinner
    public void setDropDownWidth(int v) {
        if(this.g != null) {
            this.h = v;
            return;
        }
        super.setDropDownWidth(v);
    }

    @Override  // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable0) {
        c0 c00 = this.g;
        if(c00 != null) {
            c00.setBackgroundDrawable(drawable0);
            return;
        }
        super.setPopupBackgroundDrawable(drawable0);
    }

    @Override  // android.widget.Spinner
    public void setPopupBackgroundResource(int v) {
        this.setPopupBackgroundDrawable(m.a.getDrawable(this.getPopupContext(), v));
    }

    @Override  // android.widget.Spinner
    public void setPrompt(CharSequence charSequence0) {
        c0 c00 = this.g;
        if(c00 != null) {
            c00.setPromptText(charSequence0);
            return;
        }
        super.setPrompt(charSequence0);
    }

    @Override  // androidx.core.view.l0
    public void setSupportBackgroundTintList(ColorStateList colorStateList0) {
        A a0 = this.b;
        if(a0 != null) {
            a0.h(colorStateList0);
        }
    }

    @Override  // androidx.core.view.l0
    public void setSupportBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
        A a0 = this.b;
        if(a0 != null) {
            a0.i(porterDuff$Mode0);
        }
    }
}

