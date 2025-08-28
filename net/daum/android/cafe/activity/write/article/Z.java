package net.daum.android.cafe.activity.write.article;

import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.UnderlineSpan;
import kotlin.jvm.internal.A;

public final class z implements TextWatcher {
    public final CafeWriteArticleActivity b;

    public z(CafeWriteArticleActivity cafeWriteArticleActivity0) {
        this.b = cafeWriteArticleActivity0;
        super();
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        CafeWriteArticleActivity cafeWriteArticleActivity0 = this.b;
        Ib.z z0 = cafeWriteArticleActivity0.x;
        if(z0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        UnderlineSpan[] arr_underlineSpan = (UnderlineSpan[])z0.subjectField.getText().getSpans(v, v, UnderlineSpan.class);
        A.checkNotNull(arr_underlineSpan);
        for(int v3 = 0; v3 < arr_underlineSpan.length; ++v3) {
            UnderlineSpan underlineSpan0 = arr_underlineSpan[v3];
            Ib.z z1 = cafeWriteArticleActivity0.x;
            if(z1 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                z1 = null;
            }
            z1.subjectField.getText().removeSpan(underlineSpan0);
        }
    }
}

