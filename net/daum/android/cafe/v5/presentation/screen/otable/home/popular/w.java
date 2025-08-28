package net.daum.android.cafe.v5.presentation.screen.otable.home.popular;

import Mc.g;
import Tc.n;
import U7.a;
import U7.l;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;

public final class w implements l {
    public final int b;
    public final Object c;

    public w(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        Object object1 = this.c;
        switch(this.b) {
            case 0: {
                return net.daum.android.cafe.v5.presentation.screen.otable.home.popular.OtablePopularPostViewModel.updateProfileBlockedIds.1.invokeSuspend$lambda$0(((List)object1), ((p)object0));
            }
            case 1: {
                if(((Integer)object0) != null && ((int)(((Integer)object0))) == T0.error_layout_button_retry) {
                    ((a)object1).invoke();
                }
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((p)object0), "$this$setState");
                n n0 = ((p)object0).getPopularPosts();
                return p.copy$default(((p)object0), null, ((n)n0.update(new t(n0, ((g)object1), ((g)object1)))), 0, null, 13, null);
            }
        }
    }
}

