package net.daum.android.cafe.v5.presentation.screen.view;

import U7.l;
import android.text.Editable;
import android.text.TextWatcher;

public final class i implements TextWatcher {
    public final l b;

    public i(l l0) {
        this.b = l0;
        super();
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        this.b.invoke(editable0);
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

