package net.daum.android.cafe.v5.presentation.screen.ocafe.search.shot.result;

import U7.a;
import U7.l;
import U7.r;
import androidx.compose.foundation.layout.O0;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.lazy.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import hd.e;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.model.OcafeRelateShot;

public final class d implements r {
    public final l b;

    public d(l l0) {
        super();
        this.b = l0;
    }

    @Override  // U7.r
    public final Object invoke(Object object0, Object object1, Object object2, Object object3) {
        int v = (int)(((Integer)object3));
        A.checkNotNullParameter(((b)object0), "$this$CafeLazyRow");
        A.checkNotNullParameter(((OcafeRelateShot)object1), "it");
        if((v & 0x30) == 0) {
            v |= (((s)(((o)object2))).changed(((OcafeRelateShot)object1)) ? 0x20 : 16);
        }
        if((v & 0x91) == 0x90 && ((s)(((o)object2))).getSkipping()) {
            ((s)(((o)object2))).skipToGroupEnd();
            return L.INSTANCE;
        }
        O0 o00 = PaddingKt.PaddingValues-YgX7TsA(16.0f, 5.0f);
        l l0 = this.b;
        boolean z = ((s)(((o)object2))).changed(l0);
        Object object4 = ((s)(((o)object2))).rememberedValue();
        if(((v & 0x70) == 0x20 | z) != 0 || object4 == o.Companion.getEmpty()) {
            object4 = new m(1, l0, ((OcafeRelateShot)object1));
            ((s)(((o)object2))).updateRememberedValue(object4);
        }
        e.OcafeShotListItem-qi6gXK8(null, 0L, 0L, o00, ((a)object4), androidx.compose.runtime.internal.b.rememberComposableLambda(0xB6602CD5, true, new f(((OcafeRelateShot)object1)), ((s)(((o)object2))), 54), ((s)(((o)object2))), 0x30C00, 7);
        return L.INSTANCE;
    }
}

