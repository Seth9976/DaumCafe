package net.daum.android.cafe.v5.presentation.screen.view;

import U7.a;
import android.text.Editable;
import android.text.TextWatcher;

public final class x implements TextWatcher {
    public final a b;

    public x(a a0) {
        this.b = a0;
        super();
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        this.b.invoke();
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

