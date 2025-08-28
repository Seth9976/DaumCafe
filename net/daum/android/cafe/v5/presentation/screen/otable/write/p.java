package net.daum.android.cafe.v5.presentation.screen.otable.write;

import Ib.r;
import android.text.Editable;
import android.text.TextWatcher;
import net.daum.android.cafe.util.z;

public final class p implements TextWatcher {
    public final r b;

    public p(r r0) {
        this.b = r0;
        super();
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        z.limitEditTextByLengthForWriteTitle(this.b.etTitle, 75);
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

