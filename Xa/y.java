package Xa;

import Ya.c;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Filter;
import kotlin.jvm.internal.A;

public final class y implements TextWatcher {
    public final B b;

    public y(B b0) {
        super();
        this.b = b0;
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
        A.checkNotNullParameter(editable0, "edit");
        B b0 = this.b;
        c c0 = b0.r;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            c0 = null;
        }
        String s = editable0.toString();
        Filter filter0 = c0.getFilter();
        if(s.length() > 0) {
            b0.getBinding().selectSearchCancelBtn.setVisibility(0);
            if(filter0 != null) {
                filter0.filter(s);
            }
        }
        else {
            b0.getBinding().selectSearchCancelBtn.setVisibility(8);
            if(filter0 != null) {
                filter0.filter(null);
            }
        }
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        A.checkNotNullParameter(charSequence0, "s");
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        A.checkNotNullParameter(charSequence0, "s");
    }
}

