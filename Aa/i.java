package aa;

import Ib.O;
import android.view.View.OnFocusChangeListener;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.jvm.internal.A;

public final class i implements View.OnFocusChangeListener {
    public final int b;
    public final O c;
    public final w d;

    public i(O o0, w w0, int v) {
        this.b = v;
        this.c = o0;
        this.d = w0;
        super();
    }

    @Override  // android.view.View$OnFocusChangeListener
    public final void onFocusChange(View view0, boolean z) {
        if(this.b != 0) {
            O o0 = this.c;
            if(!z) {
                o0.createCafeForm.tvAddressSuggest.setTextColor(this.d.g);
            }
            ViewParent viewParent0 = o0.createCafeForm.etAddress.getParent();
            A.checkNotNull(viewParent0, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup)viewParent0).setSelected(z);
            return;
        }
        O o1 = this.c;
        if(!z) {
            o1.createCafeForm.tvNameSuggest.setTextColor(this.d.g);
        }
        ViewParent viewParent1 = o1.createCafeForm.etName.getParent();
        A.checkNotNull(viewParent1, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup)viewParent1).setSelected(z);
    }
}

