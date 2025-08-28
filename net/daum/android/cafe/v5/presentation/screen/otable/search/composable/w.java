package net.daum.android.cafe.v5.presentation.screen.otable.search.composable;

import A9.c;
import Fa.U;
import Fa.W;
import Id.f;
import U7.l;
import Ua.i;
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
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.search.result.post.D;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.extension.x;
import net.daum.android.cafe.v5.presentation.model.OcafeImageKt;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.H;

public abstract class w {
    public static final void OtableSearchPostListItem(D d0, l l0, l l1, o o0, int v) {
        a a5;
        a a0;
        A.checkNotNullParameter(d0, "item");
        A.checkNotNullParameter(l0, "onClickPost");
        A.checkNotNullParameter(l1, "onClickComment");
        o o1 = ((s)o0).startRestartGroup(0x5624D04F);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(d0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v & 0x180) == 0) {
            v1 |= (((s)o1).changedInstance(l1) ? 0x100 : 0x80);
        }
        if((v1 & 0x93) != 0x92 || !((s)o1).getSkipping()) {
            Context context0 = (Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            String s = x.getFormattedCount(d0.getRecommendCount());
            int v2 = d0.getCommentCount();
            androidx.compose.ui.w w0 = SizeKt.fillMaxWidth$default(androidx.compose.ui.w.Companion, 0.0f, 1, null);
            boolean z = ((s)o1).changedInstance(d0);
            Object object0 = ((s)o1).rememberedValue();
            if(((v1 & 0x70) == 0x20 | z) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new i(l0, d0, 2);
                ((s)o1).updateRememberedValue(object0);
            }
            androidx.compose.ui.w w1 = I.buttonClickable-Vn3bF5k$default(w0, null, null, ((U7.a)object0), 3, null);
            if(OcafeImageKt.isNotEmpty(d0.getImage())) {
                ((s)o1).startReplaceGroup(-1508564392);
                a0 = b.rememberComposableLambda(0x97EB94BB, true, new u0(d0, 22), ((s)o1), 54);
                ((s)o1).endReplaceGroup();
            }
            else {
                ((s)o1).startReplaceGroup(-1508194098);
                ((s)o1).endReplaceGroup();
                a0 = null;
            }
            a a1 = b.rememberComposableLambda(0x8A50710C, true, new W(d0, 17), ((s)o1), 54);
            a a2 = b.rememberComposableLambda(0x10AE35EB, true, new f(15, d0, context0), ((s)o1), 54);
            a a3 = b.rememberComposableLambda(0x970BFACA, true, new c(14, s, context0, d0), ((s)o1), 54);
            if(d0.getCommentCount() > 0) {
                ((s)o1).startReplaceGroup(-1507168834);
                a a4 = b.rememberComposableLambda(0x148AF0AE, true, new U(v2, l1, d0, 23), ((s)o1), 54);
                ((s)o1).endReplaceGroup();
                a5 = a4;
            }
            else {
                ((s)o1).startReplaceGroup(-1506958066);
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
            ((RecomposeScopeImpl)u10).updateScope(new V8.a(d0, l0, l1, v, 25));
        }
    }
}

