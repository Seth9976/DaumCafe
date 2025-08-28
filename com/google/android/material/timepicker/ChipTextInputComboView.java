package com.google.android.material.timepicker;

import O4.f;
import O4.h;
import android.content.Context;
import android.content.res.Configuration;
import android.os.LocaleList;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.G0;
import androidx.core.view.b;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.V;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Arrays;

class ChipTextInputComboView extends FrameLayout implements Checkable {
    public final Chip b;
    public final TextInputLayout c;
    public final EditText d;
    public final a e;
    public final TextView f;
    public static final int g;

    public ChipTextInputComboView(Context context0) {
        this(context0, null);
    }

    public ChipTextInputComboView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public ChipTextInputComboView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        LayoutInflater layoutInflater0 = LayoutInflater.from(context0);
        Chip chip0 = (Chip)layoutInflater0.inflate(h.material_time_chip, this, false);
        this.b = chip0;
        chip0.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout0 = (TextInputLayout)layoutInflater0.inflate(h.material_time_input, this, false);
        this.c = textInputLayout0;
        EditText editText0 = textInputLayout0.getEditText();
        this.d = editText0;
        editText0.setVisibility(4);
        a a0 = new a(this);
        this.e = a0;
        editText0.addTextChangedListener(a0);
        editText0.setImeHintLocales(this.getContext().getResources().getConfiguration().getLocales());
        this.addView(chip0);
        this.addView(textInputLayout0);
        TextView textView0 = (TextView)this.findViewById(f.material_label);
        this.f = textView0;
        editText0.setId(G0.generateViewId());
        G0.setLabelFor(textView0, editText0.getId());
        editText0.setSaveEnabled(false);
        editText0.setLongClickable(false);
    }

    public void addInputFilter(InputFilter inputFilter0) {
        InputFilter[] arr_inputFilter = this.d.getFilters();
        InputFilter[] arr_inputFilter1 = (InputFilter[])Arrays.copyOf(arr_inputFilter, arr_inputFilter.length + 1);
        arr_inputFilter1[arr_inputFilter.length] = inputFilter0;
        this.d.setFilters(arr_inputFilter1);
    }

    public TextInputLayout getTextInput() {
        return this.c;
    }

    @Override  // android.widget.Checkable
    public boolean isChecked() {
        return this.b.isChecked();
    }

    @Override  // android.view.View
    public final void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
        LocaleList localeList0 = this.getContext().getResources().getConfiguration().getLocales();
        this.d.setImeHintLocales(localeList0);
    }

    @Override  // android.widget.Checkable
    public void setChecked(boolean z) {
        this.b.setChecked(z);
        EditText editText0 = this.d;
        editText0.setVisibility((z ? 0 : 4));
        this.b.setVisibility((z ? 8 : 0));
        if(this.isChecked()) {
            V.requestFocusAndShowKeyboard(editText0, false);
        }
    }

    public void setChipDelegate(b b0) {
        G0.setAccessibilityDelegate(this.b, b0);
    }

    public void setCursorVisible(boolean z) {
        this.d.setCursorVisible(z);
    }

    public void setHelperText(CharSequence charSequence0) {
        this.f.setText(charSequence0);
    }

    @Override  // android.view.View
    public void setOnClickListener(View.OnClickListener view$OnClickListener0) {
        this.b.setOnClickListener(view$OnClickListener0);
    }

    @Override  // android.view.View
    public void setTag(int v, Object object0) {
        this.b.setTag(v, object0);
    }

    public void setText(CharSequence charSequence0) {
        String s = TimeModel.formatText(this.getResources(), charSequence0);
        this.b.setText(s);
        if(!TextUtils.isEmpty(s)) {
            this.d.removeTextChangedListener(this.e);
            this.d.setText(s);
            this.d.addTextChangedListener(this.e);
        }
    }

    @Override  // android.widget.Checkable
    public void toggle() {
        this.b.toggle();
    }
}

