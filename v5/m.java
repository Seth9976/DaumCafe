package v5;

import android.text.Editable;
import com.google.android.material.internal.J;

public final class m extends J {
    public final q b;

    public m(q q0) {
        this.b = q0;
        super();
    }

    @Override  // com.google.android.material.internal.J
    public void afterTextChanged(Editable editable0) {
        this.b.b().afterEditTextChanged(editable0);
    }

    @Override  // com.google.android.material.internal.J
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        this.b.b().a();
    }
}

