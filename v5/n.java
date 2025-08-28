package v5;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

public final class n implements F {
    public final q a;

    public n(q q0) {
        super();
        this.a = q0;
    }

    @Override  // v5.F
    public void onEditTextAttached(TextInputLayout textInputLayout0) {
        q q0 = this.a;
        if(q0.t == textInputLayout0.getEditText()) {
            return;
        }
        EditText editText0 = q0.t;
        m m0 = q0.w;
        if(editText0 != null) {
            editText0.removeTextChangedListener(m0);
            if(q0.t.getOnFocusChangeListener() == q0.b().d()) {
                q0.t.setOnFocusChangeListener(null);
            }
        }
        EditText editText1 = textInputLayout0.getEditText();
        q0.t = editText1;
        if(editText1 != null) {
            editText1.addTextChangedListener(m0);
        }
        q0.b().onEditTextAttached(q0.t);
        q0.j(q0.b());
    }
}

