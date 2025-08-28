package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info;

import U7.a;
import net.daum.android.cafe.v5.presentation.model.OcafeProfileInfo;

public final class k implements a {
    public final int b;
    public final OcafeProfileInfo c;
    public final OcafeProfileInfoFragment d;

    public k(OcafeProfileInfo ocafeProfileInfo0, OcafeProfileInfoFragment ocafeProfileInfoFragment0) {
        this.b = 1;
        super();
        this.c = ocafeProfileInfo0;
        this.d = ocafeProfileInfoFragment0;
    }

    public k(OcafeProfileInfoFragment ocafeProfileInfoFragment0, OcafeProfileInfo ocafeProfileInfo0) {
        this.b = 0;
        super();
        this.d = ocafeProfileInfoFragment0;
        this.c = ocafeProfileInfo0;
    }

    @Override  // U7.a
    public final Object invoke() {
        return this.b == 0 ? OcafeProfileInfoFragment.observeViewModel.3.b(this.c, this.d) : OcafeProfileInfoFragment.observeViewModel.3.invokeSuspend$lambda$1(this.c, this.d);
    }
}

