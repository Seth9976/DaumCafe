package net.daum.android.cafe.v5.presentation.screen.composable.cafe;

import U7.l;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.w;

public abstract class b {
    public static final void CafeBottomShadow(w w0, o o0, int v, int v1) {
        int v2;
        o o1 = ((s)o0).startRestartGroup(230328598);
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
            w w1 = SizeKt.height-3ABfNKs(SizeKt.fillMaxWidth$default(w0, 0.0f, 1, null), 5.0f);
            Object object0 = ((s)o1).rememberedValue();
            if(object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.activity.write.article.o(26);
                ((s)o1).updateRememberedValue(object0);
            }
            CanvasKt.Canvas(w1, ((l)object0), ((s)o1), 0x30);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new a(w0, v, v1, 0));
        }
    }
}

