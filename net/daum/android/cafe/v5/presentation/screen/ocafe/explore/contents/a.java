package net.daum.android.cafe.v5.presentation.screen.ocafe.explore.contents;

import U7.q;
import androidx.compose.foundation.layout.C;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.composable.common.V;

public final class a implements q {
    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        A.checkNotNullParameter(((C)object0), "$this$CafePullRefreshContent");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        V.CafeLoadingBar-dgg9oW8(0L, 0L, ((o)object1), 0, 3);
        return L.INSTANCE;
    }
}

