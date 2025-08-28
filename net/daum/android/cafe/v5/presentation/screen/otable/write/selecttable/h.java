package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import U7.p;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import ud.i;

public final class h implements p {
    public final OtableWriteSelectTableActivity b;

    public h(OtableWriteSelectTableActivity otableWriteSelectTableActivity0) {
        super();
        this.b = otableWriteSelectTableActivity0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        OtableWriteSelectTableActivity otableWriteSelectTableActivity0 = this.b;
        a2 a20 = net.daum.android.cafe.v5.presentation.base.L.collectAsStateWithLifecycle(otableWriteSelectTableActivity0.h(), null, null, ((o)object0), 0, 3);
        L l0 = L.INSTANCE;
        boolean z = ((s)(((o)object0))).changedInstance(otableWriteSelectTableActivity0);
        Object object2 = ((s)(((o)object0))).rememberedValue();
        if(z || object2 == o.Companion.getEmpty()) {
            object2 = new OtableWriteSelectTableActivity.onCreate.1.1.1(otableWriteSelectTableActivity0, null);
            ((s)(((o)object0))).updateRememberedValue(object2);
        }
        EffectsKt.LaunchedEffect(l0, ((p)object2), ((s)(((o)object0))), 6);
        i.CafeTheme(false, false, b.rememberComposableLambda(0x6DF561A0, true, new net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.i(otableWriteSelectTableActivity0, a20), ((s)(((o)object0))), 54), ((s)(((o)object0))), 0x180, 3);
        return L.INSTANCE;
    }
}

