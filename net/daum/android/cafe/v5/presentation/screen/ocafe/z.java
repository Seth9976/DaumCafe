package net.daum.android.cafe.v5.presentation.screen.ocafe;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.base.CafeStateViewModel;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;

public final class z implements l {
    public final int b;
    public final OcafeViewModel c;

    public z(OcafeViewModel ocafeViewModel0, int v) {
        this.b = v;
        this.c = ocafeViewModel0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        OcafeViewModel ocafeViewModel0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(((OcafeProfile)object0), "it");
            ocafeViewModel0.openCafeDrawer();
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((OcafeProfile)object0), "it");
        CafeStateViewModel.launch$default(ocafeViewModel0, null, new net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel.requestCreateTable.1.1(ocafeViewModel0, null), 1, null);
        return L.INSTANCE;
    }
}

