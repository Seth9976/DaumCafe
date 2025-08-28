package o5;

import android.text.Editable;
import android.text.TextWatcher;
import com.google.android.material.search.d;

public final class o implements TextWatcher {
    public final d b;

    public o(d d0) {
        super();
        this.b = d0;
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        int v3 = charSequence0.length() <= 0 ? 8 : 0;
        this.b.l.setVisibility(v3);
    }
}

