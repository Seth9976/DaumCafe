package net.daum.android.cafe.activity.profile.view;

import android.text.Editable;
import android.text.TextWatcher;
import net.daum.android.cafe.util.z;

public final class b implements TextWatcher {
    public final d b;

    public b(d d0) {
        super();
        this.b = d0;
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        z.limitEditTextByByteLength(this.b.d, 34);
        String s = Integer.toString(z.lengthBaseKorean(this.b.d.getEditableText().toString()));
        this.b.b.setText(s);
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

