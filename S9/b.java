package s9;

import Ib.z1;
import U7.l;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class b {
    public b(s s0) {
        super();
    }

    public final c create(ViewGroup viewGroup0, l l0, boolean z) {
        A.checkNotNullParameter(viewGroup0, "parent");
        A.checkNotNullParameter(l0, "onClickUnblock");
        int v = 0;
        z1 z10 = z1.inflate(LayoutInflater.from(viewGroup0.getContext()), viewGroup0, false);
        A.checkNotNullExpressionValue(z10, "inflate(...)");
        A.checkNotNullExpressionValue(z10.groupHeaderBlock, "groupHeaderBlock");
        z10.groupHeaderBlock.setVisibility((z ? 0 : 8));
        Group group0 = z10.groupBlock;
        A.checkNotNullExpressionValue(group0, "groupBlock");
        if(z) {
            v = 8;
        }
        group0.setVisibility(v);
        return new c(z10, l0, null);
    }

    public static c create$default(b b0, ViewGroup viewGroup0, l l0, boolean z, int v, Object object0) {
        if((v & 4) != 0) {
            z = false;
        }
        return b0.create(viewGroup0, l0, z);
    }
}

