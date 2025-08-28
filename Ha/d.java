package ha;

import android.text.Editable;
import android.text.TextWatcher;
import net.daum.android.cafe.util.z;

public final class d implements TextWatcher {
    public final h b;

    public d(h h0) {
        super();
        this.b = h0;
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        z.limitEditTextByByteLength(this.b.c, 34);
        String s = Integer.toString(z.lengthBaseKorean(this.b.c.getEditableText().toString()));
        this.b.d.setText(s);
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

