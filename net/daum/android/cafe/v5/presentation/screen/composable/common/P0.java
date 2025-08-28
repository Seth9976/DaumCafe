package net.daum.android.cafe.v5.presentation.screen.composable.common;

import Nb.f;
import U7.l;
import android.content.Context;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.viewinterop.AndroidView_androidKt;
import androidx.compose.ui.w;

public abstract class p0 {
    public static final void CafeNumberPicker(w w0, String s, l l0, o o0, int v, int v1) {
        l l1;
        String s1;
        w w1;
        int v2;
        o o1 = ((s)o0).startRestartGroup(0xAE9E0BB8);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? (((s)o1).changed(w0) ? 4 : 2) | v : v;
        }
        else {
            v2 = v | 6;
        }
        if((v1 & 2) != 0) {
            v2 |= 0x30;
        }
        else if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 4) != 0) {
            v2 |= 0x180;
        }
        else if((v & 0x180) == 0) {
            v2 |= (((s)o1).changedInstance(l0) ? 0x100 : 0x80);
        }
        if((v2 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            String s2 = (v1 & 2) == 0 ? s : "";
            if((v1 & 4) == 0) {
                l1 = l0;
            }
            else {
                Object object0 = ((s)o1).rememberedValue();
                if(object0 == o.Companion.getEmpty()) {
                    object0 = new I(1);
                    ((s)o1).updateRememberedValue(object0);
                }
                l1 = (l)object0;
            }
            Context context0 = (Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            boolean z = ((s)o1).changedInstance(context0);
            Object object1 = ((s)o1).rememberedValue();
            if((z | (v2 & 0x380) == 0x100 | ((v2 & 0x70) == 0x20 ? 1 : 0)) != 0 || object1 == o.Companion.getEmpty()) {
                object1 = new f(context0, 17, l1, s2);
                ((s)o1).updateRememberedValue(object1);
            }
            AndroidView_androidKt.AndroidView(((l)object1), w2, null, ((s)o1), v2 << 3 & 0x70, 4);
            w1 = w2;
            s1 = s2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
            s1 = s;
            l1 = l0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new hd.s(v, w1, v1, s1, 6, l1));
        }
    }
}

