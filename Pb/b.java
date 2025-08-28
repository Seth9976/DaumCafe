package pb;

import androidx.core.os.f;
import kotlin.Pair;
import kotlin.jvm.internal.s;
import kotlin.t;

public final class b {
    public b(s s0) {
        super();
    }

    public final d newInstance() {
        return this.newInstance(true, true, true);
    }

    public final d newInstance(boolean z, boolean z1, boolean z2) {
        d d0 = new d();
        d0.setArguments(f.bundleOf(new Pair[]{t.to("IS_KAKAOTALK_VISIBLE", Boolean.valueOf(z)), t.to("IS_COPY_URL_VISIBLE", Boolean.valueOf(z1)), t.to("IS_MORE_VISIBLE", Boolean.valueOf(z2))}));
        return d0;
    }

    public static d newInstance$default(b b0, boolean z, boolean z1, boolean z2, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        if((v & 2) != 0) {
            z1 = true;
        }
        if((v & 4) != 0) {
            z2 = true;
        }
        return b0.newInstance(z, z1, z2);
    }
}

