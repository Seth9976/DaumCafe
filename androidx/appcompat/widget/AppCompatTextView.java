package androidx.appcompat.widget;

import F0.i;
import F0.l;
import K0.b;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff.Mode;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode.Callback;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.core.view.l0;
import androidx.core.widget.K;
import androidx.core.widget.O;
import androidx.core.widget.d;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import kotlin.jvm.internal.z;
import m.a;
import r.A;
import r.I0;
import r.I;
import r.O1;
import r.P1;
import r.e0;
import r.k0;
import r.m0;
import r.n0;
import r.o0;
import x0.n;

public class AppCompatTextView extends TextView implements l0, O, d, I0 {
    private final A mBackgroundTintHelper;
    private I mEmojiTextViewHelper;
    private boolean mIsSetTypefaceProcessing;
    private Future mPrecomputedTextFuture;
    private r.l0 mSuperCaller;
    private final e0 mTextClassifierHelper;
    private final k0 mTextHelper;

    public AppCompatTextView(Context context0) {
        this(context0, null);
    }

    public AppCompatTextView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0x1010084);
    }

    public AppCompatTextView(Context context0, AttributeSet attributeSet0, int v) {
        super(P1.wrap(context0), attributeSet0, v);
        this.mIsSetTypefaceProcessing = false;
        this.mSuperCaller = null;
        O1.checkAppCompatTheme(this, this.getContext());
        A a0 = new A(this);
        this.mBackgroundTintHelper = a0;
        a0.d(attributeSet0, v);
        k0 k00 = new k0(this);
        this.mTextHelper = k00;
        k00.f(attributeSet0, v);
        k00.b();
        this.mTextClassifierHelper = new e0(this);
        this.getEmojiTextViewHelper().a(attributeSet0, v);
    }

    public final void a() {
        Future future0 = this.mPrecomputedTextFuture;
        if(future0 != null) {
            try {
                this.mPrecomputedTextFuture = null;
                K.setPrecomputedText(this, ((l)future0.get()));
            }
            catch(InterruptedException | ExecutionException unused_ex) {
            }
        }
    }

    @Override  // android.widget.TextView
    public void drawableStateChanged() {
        super.drawableStateChanged();
        A a0 = this.mBackgroundTintHelper;
        if(a0 != null) {
            a0.a();
        }
        k0 k00 = this.mTextHelper;
        if(k00 != null) {
            k00.b();
        }
    }

    @Override  // android.widget.TextView, androidx.core.widget.d
    public int getAutoSizeMaxTextSize() {
        return ((m0)this.getSuperCaller()).getAutoSizeMaxTextSize();
    }

    @Override  // android.widget.TextView, androidx.core.widget.d
    public int getAutoSizeMinTextSize() {
        return ((m0)this.getSuperCaller()).getAutoSizeMinTextSize();
    }

    @Override  // android.widget.TextView, androidx.core.widget.d
    public int getAutoSizeStepGranularity() {
        return ((m0)this.getSuperCaller()).getAutoSizeStepGranularity();
    }

    @Override  // android.widget.TextView, androidx.core.widget.d
    public int[] getAutoSizeTextAvailableSizes() {
        return ((m0)this.getSuperCaller()).getAutoSizeTextAvailableSizes();
    }

    @Override  // android.widget.TextView, androidx.core.widget.d
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        return ((m0)this.getSuperCaller()).getAutoSizeTextType() == 1 ? 1 : 0;
    }

    @Override  // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return K.unwrapCustomSelectionActionModeCallback(super.getCustomSelectionActionModeCallback());
    }

    private I getEmojiTextViewHelper() {
        if(this.mEmojiTextViewHelper == null) {
            this.mEmojiTextViewHelper = new I(this);
        }
        return this.mEmojiTextViewHelper;
    }

    @Override  // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return K.getFirstBaselineToTopHeight(this);
    }

    @Override  // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return K.getLastBaselineToBottomHeight(this);
    }

    public r.l0 getSuperCaller() {
        if(this.mSuperCaller == null) {
            if(Build.VERSION.SDK_INT >= 34) {
                this.mSuperCaller = new o0(this);
                return this.mSuperCaller;
            }
            this.mSuperCaller = new n0(this);
        }
        return this.mSuperCaller;
    }

    @Override  // androidx.core.view.l0
    public ColorStateList getSupportBackgroundTintList() {
        return this.mBackgroundTintHelper == null ? null : this.mBackgroundTintHelper.b();
    }

    @Override  // androidx.core.view.l0
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return this.mBackgroundTintHelper == null ? null : this.mBackgroundTintHelper.c();
    }

    @Override  // androidx.core.widget.O
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.d();
    }

    @Override  // androidx.core.widget.O
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.e();
    }

    @Override  // android.widget.TextView
    public CharSequence getText() {
        this.a();
        return super.getText();
    }

    @Override  // android.widget.TextView
    public TextClassifier getTextClassifier() {
        return ((m0)this.getSuperCaller()).getTextClassifier();
    }

    public i getTextMetricsParamsCompat() {
        return K.getTextMetricsParams(this);
    }

    @Override  // r.I0
    public boolean isEmojiCompatEnabled() {
        return this.getEmojiTextViewHelper().isEnabled();
    }

    @Override  // android.widget.TextView
    public InputConnection onCreateInputConnection(EditorInfo editorInfo0) {
        InputConnection inputConnection0 = super.onCreateInputConnection(editorInfo0);
        this.mTextHelper.getClass();
        if(Build.VERSION.SDK_INT < 30 && inputConnection0 != null) {
            b.setInitialSurroundingText(editorInfo0, this.getText());
        }
        z.v(inputConnection0, editorInfo0, this);
        return inputConnection0;
    }

    @Override  // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if(Build.VERSION.SDK_INT >= 30 && Build.VERSION.SDK_INT < 33 && this.onCheckIsTextEditor()) {
            ((InputMethodManager)this.getContext().getSystemService("input_method")).isActive(this);
        }
    }

    @Override  // android.widget.TextView
    public void onLayout(boolean z, int v, int v1, int v2, int v3) {
        super.onLayout(z, v, v1, v2, v3);
        k0 k00 = this.mTextHelper;
        if(k00 != null) {
            k00.getClass();
        }
    }

    @Override  // android.widget.TextView
    public void onMeasure(int v, int v1) {
        this.a();
        super.onMeasure(v, v1);
    }

    @Override  // android.widget.TextView
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        super.onTextChanged(charSequence0, v, v1, v2);
    }

    @Override  // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        this.getEmojiTextViewHelper().b(z);
    }

    @Override  // android.widget.TextView, androidx.core.widget.d
    public void setAutoSizeTextTypeUniformWithConfiguration(int v, int v1, int v2, int v3) {
        ((m0)this.getSuperCaller()).setAutoSizeTextTypeUniformWithConfiguration(v, v1, v2, v3);
    }

    @Override  // android.widget.TextView, androidx.core.widget.d
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] arr_v, int v) {
        ((m0)this.getSuperCaller()).setAutoSizeTextTypeUniformWithPresetSizes(arr_v, v);
    }

    @Override  // android.widget.TextView, androidx.core.widget.d
    public void setAutoSizeTextTypeWithDefaults(int v) {
        ((m0)this.getSuperCaller()).setAutoSizeTextTypeWithDefaults(v);
    }

    @Override  // android.view.View
    public void setBackgroundDrawable(Drawable drawable0) {
        super.setBackgroundDrawable(drawable0);
        A a0 = this.mBackgroundTintHelper;
        if(a0 != null) {
            a0.e();
        }
    }

    @Override  // android.view.View
    public void setBackgroundResource(int v) {
        super.setBackgroundResource(v);
        A a0 = this.mBackgroundTintHelper;
        if(a0 != null) {
            a0.f(v);
        }
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
        super.setCompoundDrawables(drawable0, drawable1, drawable2, drawable3);
        k0 k00 = this.mTextHelper;
        if(k00 != null) {
            k00.b();
        }
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
        super.setCompoundDrawablesRelative(drawable0, drawable1, drawable2, drawable3);
        k0 k00 = this.mTextHelper;
        if(k00 != null) {
            k00.b();
        }
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int v, int v1, int v2, int v3) {
        Context context0 = this.getContext();
        Drawable drawable0 = null;
        Drawable drawable1 = v == 0 ? null : a.getDrawable(context0, v);
        Drawable drawable2 = v1 == 0 ? null : a.getDrawable(context0, v1);
        Drawable drawable3 = v2 == 0 ? null : a.getDrawable(context0, v2);
        if(v3 != 0) {
            drawable0 = a.getDrawable(context0, v3);
        }
        this.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable1, drawable2, drawable3, drawable0);
        k0 k00 = this.mTextHelper;
        if(k00 != null) {
            k00.b();
        }
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable0, drawable1, drawable2, drawable3);
        k0 k00 = this.mTextHelper;
        if(k00 != null) {
            k00.b();
        }
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int v, int v1, int v2, int v3) {
        Context context0 = this.getContext();
        Drawable drawable0 = null;
        Drawable drawable1 = v == 0 ? null : a.getDrawable(context0, v);
        Drawable drawable2 = v1 == 0 ? null : a.getDrawable(context0, v1);
        Drawable drawable3 = v2 == 0 ? null : a.getDrawable(context0, v2);
        if(v3 != 0) {
            drawable0 = a.getDrawable(context0, v3);
        }
        this.setCompoundDrawablesWithIntrinsicBounds(drawable1, drawable2, drawable3, drawable0);
        k0 k00 = this.mTextHelper;
        if(k00 != null) {
            k00.b();
        }
    }

    @Override  // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable0, Drawable drawable1, Drawable drawable2, Drawable drawable3) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable0, drawable1, drawable2, drawable3);
        k0 k00 = this.mTextHelper;
        if(k00 != null) {
            k00.b();
        }
    }

    @Override  // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback actionMode$Callback0) {
        super.setCustomSelectionActionModeCallback(actionMode$Callback0);
    }

    @Override  // r.I0
    public void setEmojiCompatEnabled(boolean z) {
        this.getEmojiTextViewHelper().c(z);
    }

    @Override  // android.widget.TextView
    public void setFilters(InputFilter[] arr_inputFilter) {
        super.setFilters(this.getEmojiTextViewHelper().b.getFilters(arr_inputFilter));
    }

    @Override  // android.widget.TextView
    public void setFirstBaselineToTopHeight(int v) {
        this.getSuperCaller().setFirstBaselineToTopHeight(v);
    }

    @Override  // android.widget.TextView
    public void setLastBaselineToBottomHeight(int v) {
        this.getSuperCaller().setLastBaselineToBottomHeight(v);
    }

    @Override  // android.widget.TextView
    public void setLineHeight(int v) {
        K.setLineHeight(this, v);
    }

    @Override  // android.widget.TextView
    public void setLineHeight(int v, float f) {
        if(Build.VERSION.SDK_INT >= 34) {
            this.getSuperCaller().setLineHeight(v, f);
            return;
        }
        K.setLineHeight(this, v, f);
    }

    public void setPrecomputedText(l l0) {
        K.setPrecomputedText(this, l0);
    }

    @Override  // androidx.core.view.l0
    public void setSupportBackgroundTintList(ColorStateList colorStateList0) {
        A a0 = this.mBackgroundTintHelper;
        if(a0 != null) {
            a0.h(colorStateList0);
        }
    }

    @Override  // androidx.core.view.l0
    public void setSupportBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
        A a0 = this.mBackgroundTintHelper;
        if(a0 != null) {
            a0.i(porterDuff$Mode0);
        }
    }

    @Override  // androidx.core.widget.O
    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList0) {
        this.mTextHelper.h(colorStateList0);
        this.mTextHelper.b();
    }

    @Override  // androidx.core.widget.O
    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode porterDuff$Mode0) {
        this.mTextHelper.i(porterDuff$Mode0);
        this.mTextHelper.b();
    }

    @Override  // android.widget.TextView
    public void setTextAppearance(Context context0, int v) {
        super.setTextAppearance(context0, v);
        k0 k00 = this.mTextHelper;
        if(k00 != null) {
            k00.g(context0, v);
        }
    }

    @Override  // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier0) {
        ((m0)this.getSuperCaller()).setTextClassifier(textClassifier0);
    }

    public void setTextFuture(Future future0) {
        this.mPrecomputedTextFuture = future0;
        if(future0 != null) {
            this.requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(i i0) {
        K.setTextMetricsParams(this, i0);
    }

    @Override  // android.widget.TextView
    public void setTextSize(int v, float f) {
        super.setTextSize(v, f);
    }

    @Override  // android.widget.TextView
    public void setTypeface(Typeface typeface0, int v) {
        if(this.mIsSetTypefaceProcessing) {
            return;
        }
        Typeface typeface1 = typeface0 == null || v <= 0 ? null : n.create(this.getContext(), typeface0, v);
        this.mIsSetTypefaceProcessing = true;
        if(typeface1 != null) {
            typeface0 = typeface1;
        }
        try {
            super.setTypeface(typeface0, v);
            this.mIsSetTypefaceProcessing = false;
        }
        catch(Throwable throwable0) {
            this.mIsSetTypefaceProcessing = false;
            throw throwable0;
        }
    }
}

