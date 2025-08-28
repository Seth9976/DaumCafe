package a2;

import com.kakao.kandinsky.home.contract.HomeMenu;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;

public final class s {
    public s() {
        super();
    }

    public static b.s a(HomeMenu homeMenu0) {
        A.checkNotNullParameter(homeMenu0, "menu");
        switch(r.a[homeMenu0.ordinal()]) {
            case 1: {
                return b.s.e;
            }
            case 2: {
                return b.s.f;
            }
            case 3: {
                return b.s.g;
            }
            case 4: {
                return b.s.h;
            }
            case 5: {
                return b.s.i;
            }
            case 6: {
                return b.s.j;
            }
            case 7: {
                return b.s.k;
            }
            case 8: {
                return b.s.l;
            }
            case 9: {
                return null;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

