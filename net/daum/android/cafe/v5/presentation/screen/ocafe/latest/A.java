package net.daum.android.cafe.v5.presentation.screen.ocafe.latest;

import U7.q;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.i1;
import androidx.compose.foundation.lazy.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class a implements q {
    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        A.checkNotNullParameter(((b)object0), "$this$item");
        if((((int)(((Integer)object2))) & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        i1.Spacer(SizeKt.height-3ABfNKs(w.Companion, 10.0f), ((o)object1), 6);
        return L.INSTANCE;
    }
}

