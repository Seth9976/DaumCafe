package net.daum.android.cafe.v5.presentation.screen.ocafe;

import java.util.function.Consumer;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.drawer.OcafeDrawerViewModel;

public final class e implements Consumer {
    public final OcafeMainFragment b;

    public e(OcafeMainFragment ocafeMainFragment0) {
        super();
        this.b = ocafeMainFragment0;
    }

    @Override
    public final void accept(Object object0) {
        A.checkNotNullParameter(((Boolean)object0), "it");
        this.b.A.setEnabled(((Boolean)object0).booleanValue());
        ((OcafeDrawerViewModel)this.b.v.getValue(this.b, OcafeMainFragment.C[0])).onDrawerStateChanged(((Boolean)object0).booleanValue());
    }
}

