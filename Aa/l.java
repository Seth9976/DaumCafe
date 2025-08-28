package aa;

import Ib.O;
import android.view.View.OnClickListener;
import android.view.View;

public final class l implements View.OnClickListener {
    public final int b;
    public final O c;
    public final w d;

    public l(O o0, w w0, int v) {
        this.b = v;
        this.c = o0;
        this.d = w0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            this.c.createCafeForm.etAddress.requestFocus();
            this.d.c();
            return;
        }
        this.c.createCafeForm.etName.requestFocus();
        this.d.c();
    }
}

