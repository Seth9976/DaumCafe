package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class n implements l {
    public final int b;
    public final OcafeSearchShotResultViewModel c;

    public n(OcafeSearchShotResultViewModel ocafeSearchShotResultViewModel0, int v) {
        this.b = v;
        this.c = ocafeSearchShotResultViewModel0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        OcafeSearchShotResultViewModel ocafeSearchShotResultViewModel0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((v)object0), "it");
                ocafeSearchShotResultViewModel0.b(v.toRequestModel$default(((v)object0), null, ((v)object0).getSearchPage() + 1, null, 5, null));
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((v)object0), "it");
                ocafeSearchShotResultViewModel0.b(v.toRequestModel$default(((v)object0), null, 0, null, 7, null));
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((v)object0), "it");
                ocafeSearchShotResultViewModel0.b(v.toRequestModel$default(((v)object0), null, 1, null, 5, null));
                return L.INSTANCE;
            }
        }
    }
}

