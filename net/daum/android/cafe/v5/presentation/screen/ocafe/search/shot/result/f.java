package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import U7.q;
import androidx.compose.foundation.layout.C;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeRelateShot;

public final class f implements q {
    public final OcafeRelateShot b;

    public f(OcafeRelateShot ocafeRelateShot0) {
        super();
        this.b = ocafeRelateShot0;
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        A.checkNotNullParameter(((C)object0), "$this$OcafeShotListItem");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        TextKt.Text--4IGK_g(this.b.getRecommendShotName(), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((o)object1), 0, 0, 0x1FFFE);
        return L.INSTANCE;
    }
}

