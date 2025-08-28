package net.daum.android.cafe.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.RelativeLayout;
import android.widget.TextView.OnEditorActionListener;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.b1;
import net.daum.android.cafe.util.z0;

public class ClearableEditText extends RelativeLayout implements TextWatcher, View.OnClickListener {
    public final int b;
    public final int c;
    public final int d;
    public final float e;
    public final float f;
    public final float g;
    public ImageButton h;
    public EditText i;
    public final float j;
    public View.OnClickListener k;

    public ClearableEditText(Context context0) {
        this(context0, null);
    }

    public ClearableEditText(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public ClearableEditText(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.b = S0.ic_32_remove;
        if(attributeSet0 != null) {
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, b1.ClearableEditText);
            int v1 = typedArray0.getResourceId(b1.ClearableEditText_cancelicon, -1);
            if(v1 > 0) {
                this.b = v1;
            }
            int v2 = typedArray0.getResourceId(b1.ClearableEditText_edit_id, -1);
            if(v2 > 0) {
                this.c = v2;
            }
            this.j = typedArray0.getFloat(b1.ClearableEditText_btntop, 0.0f);
            this.d = typedArray0.getInteger(b1.ClearableEditText_btnsize, 22);
            this.e = typedArray0.getFloat(b1.ClearableEditText_rightmargin, 6.0f);
            this.f = typedArray0.getFloat(b1.ClearableEditText_edit_leftmargin, 14.0f);
            this.g = typedArray0.getFloat(b1.ClearableEditText_edit_rightmargin, 8.0f);
            typedArray0.recycle();
        }
    }

    public void addTextChangedListener(TextWatcher textWatcher0) {
        this.i.addTextChangedListener(textWatcher0);
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        if(this.i.getText().toString().length() > 0) {
            this.h.setVisibility(0);
            return;
        }
        this.h.setVisibility(8);
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    public EditText getEditText() {
        return this.i;
    }

    public Editable getText() {
        return this.i.getText();
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        this.i.setText("");
        View.OnClickListener view$OnClickListener0 = this.k;
        if(view$OnClickListener0 != null) {
            view$OnClickListener0.onClick(view0);
        }
    }

    @Override  // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        if(this.isInEditMode()) {
            return;
        }
        Context context0 = this.getContext();
        int v = z0.convertDipToPx(this.getContext(), this.j);
        int v1 = z0.convertDipToPx(this.getContext(), this.d);
        ImageButton imageButton0 = new ImageButton(context0);
        this.h = imageButton0;
        imageButton0.setId(T0.button_clear_edittext);
        this.h.setImageResource(this.b);
        this.h.setBackgroundColor(0xFFFFFF);
        this.h.setVisibility(8);
        this.h.setOnClickListener(this);
        this.h.setPadding(0, v, 0, 0);
        this.h.setContentDescription(context0.getString(Z0.acc_delete_input_text));
        RelativeLayout.LayoutParams relativeLayout$LayoutParams0 = new RelativeLayout.LayoutParams(v1, v + v1);
        relativeLayout$LayoutParams0.addRule(11);
        relativeLayout$LayoutParams0.rightMargin = z0.convertDipToPx(this.getContext(), this.e);
        this.addView(this.h, relativeLayout$LayoutParams0);
        EditText editText0 = (EditText)this.findViewById(this.c);
        this.i = editText0;
        editText0.addTextChangedListener(this);
        RelativeLayout.LayoutParams relativeLayout$LayoutParams1 = (RelativeLayout.LayoutParams)this.i.getLayoutParams();
        relativeLayout$LayoutParams1.addRule(9);
        EditText editText1 = this.i;
        int v2 = z0.convertDipToPx(this.getContext(), this.f);
        int v3 = relativeLayout$LayoutParams0.width;
        editText1.setPadding(v2, 0, z0.convertDipToPx(this.getContext(), this.g) + v3, 0);
        this.i.setLayoutParams(relativeLayout$LayoutParams1);
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    public void requestFocusEditText() {
        this.i.requestFocus();
    }

    public void requestFocusFromTouchEditText() {
        this.i.requestFocusFromTouch();
    }

    public void setCustomClearButtonClickListener(View.OnClickListener view$OnClickListener0) {
        this.k = view$OnClickListener0;
    }

    public void setFocusableInTouchModeEditText(boolean z) {
        this.i.setFocusableInTouchMode(z);
    }

    public void setOnEditorActionListener(TextView.OnEditorActionListener textView$OnEditorActionListener0) {
        this.i.setOnEditorActionListener(textView$OnEditorActionListener0);
    }

    public void setPrivateImeOptions(String s) {
        this.i.setPrivateImeOptions(s);
    }

    public void setText(CharSequence charSequence0) {
        this.i.setText(charSequence0);
    }

    public void setTextHint(String s) {
        this.i.setHint(s);
    }
}

