package net.daum.android.cafe.v5.presentation.screen.view;

import android.text.Editable;
import android.text.TextWatcher;

public final class k implements TextWatcher {
    public final OcafeInputTextLayout b;

    public k(OcafeInputTextLayout ocafeInputTextLayout0) {
        this.b = ocafeInputTextLayout0;
        super();
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        OcafeInputTextLayout.access$applyLimitCount(this.b, editable0);
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

