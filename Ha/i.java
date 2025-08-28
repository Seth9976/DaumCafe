package ha;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import net.daum.android.cafe.util.z;

public final class i implements TextWatcher {
    public final EditText b;

    public i(EditText editText0) {
        super();
        this.b = editText0;
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        z.limitEditTextByByteLength(this.b, 20);
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

