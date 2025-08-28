package aa;

import Ib.O;
import android.text.Editable;
import kotlin.jvm.internal.A;
import wd.i;

public final class o extends i {
    public final O b;

    public o(O o0) {
        this.b = o0;
        super();
    }

    @Override  // wd.i
    public void afterTextChanged(Editable editable0) {
        A.checkNotNullParameter(editable0, "s");
        int v = editable0.length() <= 0 ? 8 : 0;
        this.b.createCafeForm.ivCafeAddressClear.setVisibility(v);
    }
}

