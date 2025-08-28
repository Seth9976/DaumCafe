package aa;

import Ib.O;
import android.view.View.OnClickListener;
import android.view.View;

public final class j implements View.OnClickListener {
    public final int b;
    public final O c;

    public j(O o0, int v) {
        this.b = v;
        this.c = o0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        if(this.b != 0) {
            this.c.createCafeForm.etAddress.setText("");
            return;
        }
        this.c.createCafeForm.etName.setText("");
    }
}

