package com.google.android.material.theme;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.checkbox.b;
import l.e0;
import l5.a;
import r.O;
import r.z;
import v5.x;

public class MaterialComponentsViewInflater extends e0 {
    public MaterialComponentsViewInflater() {
        super();
    }

    @Override  // l.e0
    public final z a(Context context0, AttributeSet attributeSet0) {
        return new x(context0, attributeSet0);
    }

    @Override  // l.e0
    public final AppCompatButton b(Context context0, AttributeSet attributeSet0) {
        return new MaterialButton(context0, attributeSet0);
    }

    @Override  // l.e0
    public final AppCompatCheckBox c(Context context0, AttributeSet attributeSet0) {
        return new b(context0, attributeSet0);
    }

    @Override  // l.e0
    public final O d(Context context0, AttributeSet attributeSet0) {
        return new a(context0, attributeSet0);
    }

    @Override  // l.e0
    public final AppCompatTextView e(Context context0, AttributeSet attributeSet0) {
        return new w5.a(context0, attributeSet0);
    }
}

