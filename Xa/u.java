package Xa;

import android.view.View.OnClickListener;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.O;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;

public final class u implements View.OnClickListener {
    public final int b;
    public final B c;

    public u(B b0, int v) {
        this.b = v;
        this.c = b0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        B b0 = this.c;
        switch(this.b) {
            case 0: {
                O o1 = b0.getActivity();
                if(o1 != null) {
                    o1.finish();
                }
                return;
            }
            case 1: {
                b0.getBinding().fragmentSearchableSelectSearchField.setText("");
                return;
            }
            case 2: {
                A.checkNotNullParameter(view0, "v");
                int v = view0.getId();
                if(v == T0.error_layout_button_retry) {
                    b0.loadData();
                    return;
                }
                if(v == T0.error_layout_button_back) {
                    b0.j();
                    return;
                }
                if(v == T0.error_layout_button_search) {
                    b0.startSearchActivity();
                }
                return;
            }
            default: {
                b0.getBinding().selectSearchLayer.setVisibility(0);
                b0.getBinding().fragmentSearchableSelectSearchField.requestFocus();
                O o0 = b0.getActivity();
                Object object0 = o0 == null ? null : o0.getSystemService("input_method");
                A.checkNotNull(object0, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager)object0).toggleSoftInput(2, 1);
            }
        }
    }
}

