package net.daum.android.cafe.v5.presentation.screen.view;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.util.Linkify;

public final class j implements TextWatcher {
    public final OcafeInputTextLayout b;

    public j(OcafeInputTextLayout ocafeInputTextLayout0) {
        this.b = ocafeInputTextLayout0;
        super();
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        Linkify.addLinks(this.b.getBinding().etInput, 1);
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

