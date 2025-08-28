package net.daum.android.cafe.v5.presentation.screen.ocafe.main.composable;

import U7.l;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.compose.ui.w;
import net.daum.android.cafe.v5.presentation.screen.composable.cafe.a;
import net.daum.android.cafe.v5.presentation.screen.home.composable.item.i;

public abstract class d {
    public static final void OcafeInitPlaceHolder(w w0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(0x58141554);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v2 & 3) != 2 || !((s)o1).getSkipping()) {
            if((v1 & 1) != 0) {
                w0 = w.Companion;
            }
            w w1 = PaddingKt.padding-VpY3zN4(w0, 16.0f, 10.0f);
            Object object0 = ((s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = new i(12);
                ((s)o1).updateRememberedValue(object0);
            }
            AndroidView_androidKt.AndroidView(((l)object0), w1, null, ((s)o1), 6, 4);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new a(w0, v, v1, 3));
        }
    }
}

