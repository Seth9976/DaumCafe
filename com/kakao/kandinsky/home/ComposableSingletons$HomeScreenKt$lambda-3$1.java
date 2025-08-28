package com.kakao.kandinsky.home;

import U7.q;
import Z.k;
import androidx.compose.foundation.layout.C;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.W0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.text.font.T;
import androidx.compose.ui.text.k0;
import com.kakao.feature.home.R.string;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\u000B¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/layout/C;", "Lkotlin/L;", "invoke", "(Landroidx/compose/foundation/layout/C;Landroidx/compose/runtime/o;I)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class ComposableSingletons.HomeScreenKt.lambda-3.1 extends Lambda implements q {
    public static final ComposableSingletons.HomeScreenKt.lambda-3.1 INSTANCE;

    static {
        ComposableSingletons.HomeScreenKt.lambda-3.1.INSTANCE = new ComposableSingletons.HomeScreenKt.lambda-3.1();
    }

    public ComposableSingletons.HomeScreenKt.lambda-3.1() {
        super(3);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        this.invoke(((C)object0), ((o)object1), ((Number)object2).intValue());
        return L.INSTANCE;
    }

    public final void invoke(C c0, o o0, int v) {
        A.checkNotNullParameter(c0, "$this$KDButton");
        if((v & 81) == 16 && ((s)o0).getSkipping()) {
            ((s)o0).skipToGroupEnd();
            return;
        }
        String s = k.stringResource(string.main_toolbar_complete, o0, 0);
        k0 k00 = W0.INSTANCE.getTypography(o0, W0.$stable).getBodyMedium();
        TextKt.Text--4IGK_g(s, null, 0L, 0L, null, T.Companion.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, k00, o0, 0x30000, 0, 0xFFDE);
    }
}

