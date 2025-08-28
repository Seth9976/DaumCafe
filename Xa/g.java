package Xa;

import android.os.Bundle;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.fragment.app.Y;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;

public final class g implements View.OnClickListener {
    public final int b;
    public final l c;

    public g(l l0, int v) {
        this.b = v;
        this.c = l0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        l l0 = this.c;
        switch(this.b) {
            case 0: {
                l0.f();
                return;
            }
            case 1: {
                A.checkNotNullParameter(view0, "v");
                int v1 = view0.getId();
                if(v1 == T0.error_layout_button_retry) {
                    l0.m();
                    return;
                }
                if(v1 == T0.error_layout_button_back) {
                    l0.f();
                }
                return;
            }
            default: {
                n n0 = l0.j;
                if(n0 != null) {
                    int v = n0.getSelectedValue();
                    Bundle bundle0 = new Bundle();
                    bundle0.putInt("SELECTED_COUNT", v);
                    Y.setFragmentResult(l0, "RESULT_FOR_COUNT_SELECT", bundle0);
                }
            }
        }
    }
}

