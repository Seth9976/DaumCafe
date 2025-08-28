package ob;

import android.view.View.OnClickListener;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import kotlin.jvm.internal.A;
import xd.q;

public final class c implements View.OnClickListener {
    public final int b;
    public final h c;

    public c(h h0, int v) {
        this.b = v;
        this.c = h0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        switch(this.b) {
            case 0: {
                h h0 = this.c;
                h0.b.etKeyword.clearFocus();
                A.checkNotNull(view0);
                q q0 = h0.f;
                if(q0 == null) {
                    r r0 = h0.e;
                    if(r0 == null) {
                        A.throwUninitializedPropertyAccessException("listener");
                        r0 = null;
                    }
                    r0.onClick(view0, null);
                    return;
                }
                if(!q0.isShowing()) {
                    h0.showCafeList();
                }
                return;
            }
            case 1: {
                Object object0 = this.c.getContext().getSystemService("input_method");
                A.checkNotNull(object0, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager)object0).hideSoftInputFromWindow(this.c.b.etKeyword.getWindowToken(), 0);
                this.c.b.etKeyword.clearFocus();
                q q1 = this.c.g;
                if(q1 != null && !q1.isShowing()) {
                    q1.show();
                }
                return;
            }
            default: {
                A.checkNotNull(view0);
                this.c.e(view0);
            }
        }
    }
}

