package com.google.android.material.textfield;

import O4.b;
import O4.k;
import O4.l;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.google.android.material.internal.K;
import com.google.android.material.internal.s;
import r.G;
import x5.a;

public class TextInputEditText extends G {
    public final Rect b;
    public boolean c;

    public TextInputEditText(Context context0) {
        this(context0, null);
    }

    public TextInputEditText(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, b.editTextStyle);
    }

    public TextInputEditText(Context context0, AttributeSet attributeSet0, int v) {
        super(a.wrap(context0, attributeSet0, v, 0), attributeSet0, v);
        this.b = new Rect();
        TypedArray typedArray0 = K.obtainStyledAttributes(context0, attributeSet0, l.TextInputEditText, v, k.Widget_Design_TextInputEditText, new int[0]);
        this.setTextInputLayoutFocusedRectEnabled(typedArray0.getBoolean(l.TextInputEditText_textInputLayoutFocusedRectEnabled, false));
        typedArray0.recycle();
    }

    @Override  // android.widget.TextView
    public void getFocusedRect(Rect rect0) {
        super.getFocusedRect(rect0);
        TextInputLayout textInputLayout0 = this.getTextInputLayout();
        if(textInputLayout0 != null && this.c && rect0 != null) {
            textInputLayout0.getFocusedRect(this.b);
            rect0.bottom = this.b.bottom;
        }
    }

    @Override  // android.view.View
    public boolean getGlobalVisibleRect(Rect rect0, Point point0) {
        TextInputLayout textInputLayout0 = this.getTextInputLayout();
        if(textInputLayout0 != null && this.c) {
            boolean z = textInputLayout0.getGlobalVisibleRect(rect0, point0);
            if(z && point0 != null) {
                point0.offset(-this.getScrollX(), -this.getScrollY());
            }
            return z;
        }
        return super.getGlobalVisibleRect(rect0, point0);
    }

    @Override  // android.widget.TextView
    public CharSequence getHint() {
        TextInputLayout textInputLayout0 = this.getTextInputLayout();
        return textInputLayout0 == null || !textInputLayout0.isProvidingHint() ? super.getHint() : textInputLayout0.getHint();
    }

    private CharSequence getHintFromLayout() {
        TextInputLayout textInputLayout0 = this.getTextInputLayout();
        return textInputLayout0 == null ? null : textInputLayout0.getHint();
    }

    private TextInputLayout getTextInputLayout() {
        for(ViewParent viewParent0 = this.getParent(); viewParent0 instanceof View; viewParent0 = viewParent0.getParent()) {
            if(viewParent0 instanceof TextInputLayout) {
                return (TextInputLayout)viewParent0;
            }
        }
        return null;
    }

    public boolean isTextInputLayoutFocusedRectEnabled() {
        return this.c;
    }

    @Override  // android.widget.TextView
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        TextInputLayout textInputLayout0 = this.getTextInputLayout();
        if(textInputLayout0 != null && textInputLayout0.isProvidingHint() && super.getHint() == null && s.isMeizuDevice()) {
            this.setHint("");
        }
    }

    @Override  // r.G
    public InputConnection onCreateInputConnection(EditorInfo editorInfo0) {
        InputConnection inputConnection0 = super.onCreateInputConnection(editorInfo0);
        if(inputConnection0 != null && editorInfo0.hintText == null) {
            editorInfo0.hintText = this.getHintFromLayout();
        }
        return inputConnection0;
    }

    @Override  // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo0);
        this.getTextInputLayout();
    }

    @Override  // android.view.View
    public boolean requestRectangleOnScreen(Rect rect0) {
        TextInputLayout textInputLayout0 = this.getTextInputLayout();
        if(textInputLayout0 != null && this.c && rect0 != null) {
            int v = textInputLayout0.getHeight();
            int v1 = this.getHeight();
            this.b.set(rect0.left, rect0.top, rect0.right, rect0.bottom + (v - v1));
            return super.requestRectangleOnScreen(this.b);
        }
        return super.requestRectangleOnScreen(rect0);
    }

    public void setTextInputLayoutFocusedRectEnabled(boolean z) {
        this.c = z;
    }
}

