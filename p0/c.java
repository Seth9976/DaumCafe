package P0;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.databinding.j;

public final class c implements TextWatcher {
    public final j b;

    public c(j j0) {
        super();
        this.b = j0;
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        j j0 = this.b;
        if(j0 != null) {
            j0.onChange();
        }
    }
}

