package net.daum.android.cafe.v5.presentation.screen.view;

import android.text.Editable;
import android.text.TextWatcher;
import net.daum.android.cafe.util.z;

public final class y implements TextWatcher {
    public final OcafeSearchInputKeywordView b;

    public y(OcafeSearchInputKeywordView ocafeSearchInputKeywordView0) {
        this.b = ocafeSearchInputKeywordView0;
        super();
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        z.limitEditTextByByteLength(this.b.getBinding().etSearchInput, 200);
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

