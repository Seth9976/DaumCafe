package net.daum.android.cafe.activity.write.article;

import android.text.Editable;
import android.text.TextWatcher;

public final class y implements TextWatcher {
    public final CafeWriteArticleActivity b;

    public y(CafeWriteArticleActivity cafeWriteArticleActivity0) {
        this.b = cafeWriteArticleActivity0;
        super();
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        this.b.l().setInputSubjectText(String.valueOf(editable0));
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

