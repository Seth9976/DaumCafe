package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.blocked.composable;

import U7.l;
import U7.q;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.w;
import java.util.List;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.b0;

public final class c implements q {
    public final int b;
    public final Object c;
    public final int d;

    public c(int v, l l0) {
        this.b = 2;
        super();
        this.d = v;
        this.c = l0;
    }

    public c(Tc.l l0, int v, int v1) {
        this.b = v1;
        this.c = l0;
        this.d = v;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((b)object0), "$this$CafeLazyColumn");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                e.a(((Tc.l)this.c).getItems().size(), this.d, ((o)object1), 0);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((b)object0), "$this$CafeLazyColumn");
                if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                    ((s)(((o)object1))).skipToGroupEnd();
                    return L.INSTANCE;
                }
                net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.createdtables.composable.b.a(((Tc.l)this.c).getItems().size(), this.d, ((o)object1), 0);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((List)object0), "items");
                b0.b(SizeKt.fillMaxSize$default(w.Companion, 0.0f, 1, null), ((l)this.c), ((List)object0), ((o)object1), this.d, ((int)(((Integer)object2))) << 6 & 0x380 | 6);
                return L.INSTANCE;
            }
        }
    }
}

