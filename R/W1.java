package r;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import androidx.appcompat.widget.f;

public final class w1 implements TextWatcher {
    public final f b;

    public w1(f f0) {
        super();
        this.b = f0;
    }

    @Override  // android.text.TextWatcher
    public void afterTextChanged(Editable editable0) {
    }

    @Override  // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
    }

    @Override  // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
        Editable editable0 = this.b.q.getText();
        this.b.W = editable0;
        boolean z = TextUtils.isEmpty(editable0);
        this.b.r(!z);
        this.b.t(z);
        this.b.n();
        this.b.q();
        charSequence0.toString();
    }
}

