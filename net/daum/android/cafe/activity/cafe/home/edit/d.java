package net.daum.android.cafe.activity.cafe.home.edit;

import androidx.core.os.f;
import androidx.fragment.app.J;
import kotlin.Pair;
import kotlin.jvm.internal.s;
import kotlin.t;

public final class d {
    public d(s s0) {
        super();
    }

    public final J getNewInstance(String s) {
        J j0 = new EditCafeHomeFragment();
        if(s != null) {
            j0.setArguments(f.bundleOf(new Pair[]{t.to("CURRENT_BANNER_SRC", s)}));
        }
        return j0;
    }

    public static J getNewInstance$default(d d0, String s, int v, Object object0) {
        if((v & 1) != 0) {
            s = null;
        }
        return d0.getNewInstance(s);
    }

    public final String getTAG() {
        return EditCafeHomeFragment.p;
    }
}

