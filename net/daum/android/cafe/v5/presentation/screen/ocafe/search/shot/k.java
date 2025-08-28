package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot;

import Id.f;
import U7.p;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.U2;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.w;
import hd.i;
import kotlin.L;
import net.daum.android.cafe.v5.presentation.screen.composable.common.S0;

public final class k implements p {
    public final i b;
    public final U2 c;
    public final OcafeSearchShotFragment d;

    public k(i i0, U2 u20, OcafeSearchShotFragment ocafeSearchShotFragment0) {
        super();
        this.b = i0;
        this.c = u20;
        this.d = ocafeSearchShotFragment0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        L l0 = L.INSTANCE;
        i i0 = this.b;
        boolean z = ((s)(((o)object0))).changed(i0);
        Object object2 = ((s)(((o)object0))).rememberedValue();
        if(z || object2 == o.Companion.getEmpty()) {
            object2 = new net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.OcafeSearchShotFragment.ComposeView.4.1.1.1(i0, null);
            ((s)(((o)object0))).updateRememberedValue(object2);
        }
        EffectsKt.LaunchedEffect(l0, ((p)object2), ((s)(((o)object0))), 6);
        w w0 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
        a a0 = b.rememberComposableLambda(0x5DE77DE, true, new f(13, i0, this.d), ((s)(((o)object0))), 54);
        S0.CafeTopBar(w0, this.c, true, false, null, a0, ((s)(((o)object0))), 0x30186, 24);
        return L.INSTANCE;
    }
}

