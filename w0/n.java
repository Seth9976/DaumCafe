package W0;

import V0.u;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

public final class n implements TextWatcher {
    public final EditText b;
    public final boolean c;
    public m d;
    public int e;
    public int f;
    public boolean g;

    public n(EditText editText0, boolean z) {
        super();
        this.e = 0x7FFFFFFF;
        this.f = 0;
        this.b = editText0;
        this.c = z;
        this.g = true;
    }

    public static void a(EditText editText0, int v) {
        if(v == 1 && editText0 != null && editText0.isAttachedToWindow()) {
            Editable editable0 = editText0.getEditableText();
            int v1 = Selection.getSelectionStart(editable0);
            int v2 = Selection.getSelectionEnd(editable0);
            u.get().process(editable0);
            if(v1 >= 0 && v2 >= 0) {
                Selection.setSelection(editable0, v1, v2);
                return;
            }
            if(v1 >= 0) {
                Selection.setSelection(editable0, v1);
                return;
            }
            if(v2 >= 0) {
                Selection.setSelection(editable0, v2);
            }
        }
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    public boolean isEnabled() {
        return this.g;
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        EditText editText0 = this.b;
        if(!editText0.isInEditMode() && this.g && (this.c || u.isConfigured()) && v1 <= v2 && charSequence0 instanceof Spannable) {
            switch(u.get().getLoadState()) {
                case 1: {
                    u.get().process(((Spannable)charSequence0), v, v + v2, this.e, this.f);
                    return;
                }
                case 0: 
                case 3: {
                    u u0 = u.get();
                    if(this.d == null) {
                        this.d = new m(editText0);
                    }
                    u0.registerInitCallback(this.d);
                    break;
                }
            }
        }
    }

    public void setEnabled(boolean z) {
        if(this.g != z) {
            if(this.d != null) {
                u.get().unregisterInitCallback(this.d);
            }
            this.g = z;
            if(z) {
                int v = u.get().getLoadState();
                n.a(this.b, v);
            }
        }
    }
}

