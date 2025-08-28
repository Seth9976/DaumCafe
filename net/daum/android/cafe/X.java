package net.daum.android.cafe;

import dagger.internal.e;
import kotlinx.coroutines.V;
import net.daum.android.cafe.v5.di.n0;
import net.daum.android.cafe.v5.di.o0;
import net.daum.android.cafe.v5.di.p0;
import net.daum.android.cafe.v5.di.q0;

public final class x implements e {
    public final F a;
    public final y b;
    public final int c;

    public x(F f0, y y0, int v) {
        super();
        this.a = f0;
        this.b = y0;
        this.c = v;
    }

    @Override  // dagger.internal.e
    public Object get() {
        F f0 = this.a;
        y y0 = this.b;
        int v = this.c;
        switch(v) {
            case 0: {
                return p0.provideRecentShotQueryDataStore(y0.a(), ((V)f0.H.get()));
            }
            case 1: {
                return q0.provideSearchHistoryDataStore(y0.a(), ((V)f0.H.get()));
            }
            case 2: {
                return o0.provideRecentKeywordDataStore(y0.a(), ((V)f0.H.get()));
            }
            case 3: {
                return n0.provideOcafeFavoriteGuideRepository(y0.a(), ((V)f0.H.get()));
            }
            default: {
                throw new AssertionError(v);
            }
        }
    }
}

