package net.daum.android.cafe.v5.presentation.screen.otable.search.composable;

import Fa.U;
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
import net.daum.android.cafe.S0;
import net.daum.android.cafe.activity.search.result.comment.adapter.f;
import net.daum.android.cafe.activity.search.result.post.y;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.model.OcafeImage;
import net.daum.android.cafe.v5.presentation.model.OcafeImageKt;
import net.daum.android.cafe.v5.presentation.screen.composable.common.T;
import net.daum.android.cafe.v5.presentation.screen.composable.common.e;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.H;

public abstract class h {
    public static final void CommentThumbnail(OcafeImage ocafeImage0, String s, o o0, int v) {
        A.checkNotNullParameter(ocafeImage0, "commentImage");
        A.checkNotNullParameter(s, "emoticonUrl");
        o o1 = ((s)o0).startRestartGroup(1920109667);
        int v1 = (v & 6) == 0 ? (((v & 8) == 0 ? ((s)o1).changed(ocafeImage0) : ((s)o1).changedInstance(ocafeImage0)) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            if(OcafeImageKt.isNotEmpty(ocafeImage0)) {
                ((s)o1).startReplaceGroup(0x60213CE7);
                e.CafeAsyncImage(null, ocafeImage0.getSmall(), S0.img_placeholder_table_rectangle_52_52, null, false, null, e.getDefaultImageBorder(((s)o1), 0), e.getDefaultImageBorderShape(), null, ((s)o1), 0xC00, 305);
            }
            else if(s.length() > 0) {
                ((s)o1).startReplaceGroup(0x60267A80);
                T.CafeEmoticon(null, s, S0.emoticon_loading, true, ((s)o1), v1 & 0x70 | 0xC00, 1);
            }
            else {
                ((s)o1).startReplaceGroup(0x5FF416BF);
            }
            ((s)o1).endReplaceGroup();
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U(ocafeImage0, s, v, 22));
        }
    }

    public static final void OtableSearchCommentListItem(y y0, l l0, o o0, int v) {
        A.checkNotNullParameter(y0, "item");
        A.checkNotNullParameter(l0, "onClickComment");
        o o1 = ((s)o0).startRestartGroup(0xC3995F0C);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(y0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            Context context0 = (Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            a a0 = null;
            w w0 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
            boolean z = ((s)o1).changedInstance(y0);
            Object object0 = ((s)o1).rememberedValue();
            if(((v1 & 0x70) == 0x20 | z) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new f(l0, y0, 1);
                ((s)o1).updateRememberedValue(object0);
            }
            w w1 = I.buttonClickable-Vn3bF5k$default(w0, null, null, ((U7.a)object0), 3, null);
            if(y0.hasThumbnail()) {
                ((s)o1).startReplaceGroup(0x15010AAC);
                a a1 = b.rememberComposableLambda(0xAEC0B878, true, new u0(y0, 21), ((s)o1), 54);
                ((s)o1).endReplaceGroup();
                a0 = a1;
            }
            else {
                ((s)o1).startReplaceGroup(352590001);
                ((s)o1).endReplaceGroup();
            }
            H.OcafeTablePostListItem(w1, null, a0, b.rememberComposableLambda(0x9B5FC489, true, new g(y0, 0), ((s)o1), 54), b.rememberComposableLambda(0x15FCDA8, true, new g(y0, 1), ((s)o1), 54), b.rememberComposableLambda(0x675FD6C7, true, new Id.f(14, context0, y0), ((s)o1), 54), null, ((s)o1), 0x36C00, 66);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U(y0, l0, v, 21));
        }
    }
}

