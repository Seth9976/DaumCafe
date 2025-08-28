package net.daum.android.cafe.db;

import Lb.e;
import Lb.k;
import U7.a;
import net.daum.android.cafe.db.history.visit.VisitLogDao_Impl;

public final class c implements a {
    public final int b;
    public final CafeDatabase_Impl c;

    public c(CafeDatabase_Impl cafeDatabase_Impl0, int v) {
        this.b = v;
        this.c = cafeDatabase_Impl0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        CafeDatabase_Impl cafeDatabase_Impl0 = this.c;
        switch(this.b) {
            case 0: {
                return new k(cafeDatabase_Impl0);
            }
            case 1: {
                return new e(cafeDatabase_Impl0);
            }
            default: {
                return new VisitLogDao_Impl(cafeDatabase_Impl0);
            }
        }
    }
}

