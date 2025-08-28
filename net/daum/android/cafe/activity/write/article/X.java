package net.daum.android.cafe.activity.write.article;

import Ib.z;
import android.text.Editable;
import android.text.TextWatcher;
import kotlin.jvm.internal.A;

public final class x implements TextWatcher {
    public final CafeWriteArticleActivity b;

    public x(CafeWriteArticleActivity cafeWriteArticleActivity0) {
        this.b = cafeWriteArticleActivity0;
        super();
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        z z0 = this.b.x;
        if(z0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        net.daum.android.cafe.util.z.limitEditTextByLengthForWriteTitle(z0.subjectField, 75);
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

