package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.composable;

import Fa.U;
import Fa.W;
import Id.f;
import U7.l;
import Vc.u0;
import android.content.Context;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.w;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.H;

public abstract class c {
    public static final void OcafeProfilePostListItem(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.c c0, l l0, l l1, o o0, int v) {
        a a5;
        a a0;
        A.checkNotNullParameter(c0, "item");
        A.checkNotNullParameter(l0, "onClickPost");
        A.checkNotNullParameter(l1, "onClickComment");
        o o1 = ((s)o0).startRestartGroup(0xD14576B5);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(c0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l1) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            Context context0 = (Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            String s = x.getFormattedCount(c0.getPost().getRecommendCount());
            int v2 = c0.getPost().getCommentCount();
            w w0 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
            boolean z = ((s)o1).changedInstance(c0);
            Object object0 = ((s)o1).rememberedValue();
            if(((v1 & 0x70) == 0x20 | z) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.composable.a(l0, c0, 0);
                ((s)o1).updateRememberedValue(object0);
            }
            w w1 = I.buttonClickable-Vn3bF5k$default(w0, null, null, ((U7.a)object0), 3, null);
            if(c0.getRepresentationImage().originOrEmpty().length() > 0) {
                ((s)o1).startReplaceGroup(580473380);
                a0 = b.rememberComposableLambda(-1433670199, true, new u0(c0, 18), ((s)o1), 54);
                ((s)o1).endReplaceGroup();
            }
            else {
                ((s)o1).startReplaceGroup(0x229F2D28);
                ((s)o1).endReplaceGroup();
                a0 = null;
            }
            a a1 = b.rememberComposableLambda(0x5B589E18, true, new f(12, c0, context0), ((s)o1), 54);
            a a2 = b.rememberComposableLambda(0xF27AEA99, true, new W(c0, 13), ((s)o1), 54);
            a a3 = b.rememberComposableLambda(0x899D371A, true, new A9.c(13, s, context0, c0), ((s)o1), 54);
            if(c0.getPost().getCommentCount() > 0) {
                ((s)o1).startReplaceGroup(0x22B67AD8);
                a a4 = b.rememberComposableLambda(0xD19397B6, true, new U(v2, l1, c0, 18), ((s)o1), 54);
                ((s)o1).endReplaceGroup();
                a5 = a4;
            }
            else {
                ((s)o1).startReplaceGroup(0x22B9B228);
                ((s)o1).endReplaceGroup();
                a5 = null;
            }
            H.OcafeTablePostListItem(w1, null, a0, a1, a2, a3, a5, ((s)o1), 0x36C00, 2);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new V8.a(c0, l0, l1, v, 23));
        }
    }
}

