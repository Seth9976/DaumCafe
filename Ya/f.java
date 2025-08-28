package ya;

import android.text.Editable;
import android.text.TextWatcher;

public final class f implements TextWatcher {
    public final k b;

    public f(k k0) {
        super();
        this.b = k0;
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        if(editable0.length() > 20) {
            CharSequence charSequence0 = editable0.subSequence(0, 20);
            this.b.a.setText(charSequence0);
            this.b.a.setSelection(20);
        }
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

