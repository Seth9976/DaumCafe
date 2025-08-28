package aa;

import Ib.O;
import android.text.Editable;
import kotlin.jvm.internal.A;
import wd.i;

public final class p extends i {
    public final O b;
    public final w c;

    public p(O o0, w w0) {
        this.b = o0;
        this.c = w0;
        super();
    }

    @Override  // wd.i
    public void afterTextChanged(Editable editable0) {
        A.checkNotNullParameter(editable0, "s");
        int v = editable0.toString().length();
        w w0 = this.c;
        O o0 = this.b;
        if(v == 0) {
            o0.createCafeForm.tvAddressCharCounter.setTextColor(w0.getTextSubColor());
            return;
        }
        o0.createCafeForm.tvAddressCharCounter.setTextColor(w0.getTextMainColor());
    }
}

