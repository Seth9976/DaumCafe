package net.daum.android.cafe.util;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Toast;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;

public final class x implements TextWatcher {
    public final EditText b;
    public int before;
    public final int c;

    public x(EditText editText0, int v) {
        super();
        this.b = editText0;
        this.c = v;
        this.before = 0;
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        EditText editText0 = this.b;
        Context context0 = editText0.getContext();
        if(context0 == null) {
            return;
        }
        int v = editable0.length();
        int v1 = this.c;
        if(this.before <= v1 && v > v1) {
            Toast.makeText(context0, z.getTemplateMessage(context0, Z0.common_text_limit_over, new String[]{String.valueOf(v1)}), 0).show();
        }
        editText0.setTextColor(context0.getResources().getColor((v <= v1 ? Q0.input_focused_black : Q0.input_focused_red)));
        this.before = v;
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }
}

