package net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel;

import U7.a;
import net.daum.android.cafe.v5.domain.model.OtableIdModel;
import net.daum.android.cafe.v5.domain.model.request.OtableCreateRequestModel;

public final class x implements a {
    public final int b;
    public final OcafeCreateOtableViewModel c;
    public final Object d;

    public x(OcafeCreateOtableViewModel ocafeCreateOtableViewModel0, Object object0, int v) {
        this.b = v;
        this.c = ocafeCreateOtableViewModel0;
        this.d = object0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        return this.b != 0 ? net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1.1.1.2.invokeSuspend$lambda$0(this.c, ((OtableIdModel)this.d)) : net.daum.android.cafe.v5.presentation.screen.ocafe.create.viewmodel.OcafeCreateOtableViewModel.requestCreateTable.1.1.invokeSuspend$lambda$2(this.c, ((OtableCreateRequestModel)this.d));
    }
}

