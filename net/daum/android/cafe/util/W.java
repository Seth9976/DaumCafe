package net.daum.android.cafe.util;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import java.util.function.Consumer;

public final class w implements TextWatcher {
    public final int b;
    public final EditText c;
    public final Consumer d;

    public w(EditText editText0, int v, Consumer consumer0) {
        super();
        this.b = v;
        this.c = editText0;
        this.d = consumer0;
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        int v = z.getGraphemeLength(editable0.toString());
        int v1 = this.b;
        if(v > v1) {
            EditText editText0 = this.c;
            int v2 = editText0.getSelectionStart();
            String s = z.getBreakIteratorSubstring(editable0.toString(), v1);
            editText0.setText(s);
            if(v2 > s.length()) {
                v2 = s.length();
            }
            editText0.setSelection(v2);
            return;
        }
        this.d.accept(v);
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

