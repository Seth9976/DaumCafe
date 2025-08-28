package ob;

import android.text.Editable;
import android.text.TextWatcher;

public final class g implements TextWatcher {
    public final h b;

    public g(h h0) {
        this.b = h0;
        super();
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        if(editable0 != null) {
            h.access$onTextChangeInputKeyword(this.b, editable0);
        }
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

