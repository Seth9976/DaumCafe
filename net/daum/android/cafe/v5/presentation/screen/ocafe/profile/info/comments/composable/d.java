package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.composable;

import Fa.U;
import Fa.W;
import U7.l;
import Vc.u0;
import Z.k;
import android.content.Context;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.p;
import androidx.compose.foundation.text.q;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.E;
import androidx.compose.ui.text.G;
import androidx.compose.ui.text.e;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.style.Q;
import androidx.compose.ui.text.style.x;
import androidx.compose.ui.w;
import java.util.Map;
import kotlin.collections.F0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.I;
import net.daum.android.cafe.v5.presentation.screen.composable.common.T;
import net.daum.android.cafe.v5.presentation.screen.composable.ocafe.H;

public abstract class d {
    public static final void CommentTableText(w w0, String s, o o0, int v, int v1) {
        w w1;
        int v2;
        A.checkNotNullParameter(s, "text");
        o o1 = ((s)o0).startRestartGroup(0xB3F7669C);
        if((v1 & 1) == 0) {
            v2 = (v & 6) == 0 ? v | (((s)o1).changed(w0) ? 4 : 2) : v;
        }
        else {
            v2 = v | 6;
        }
        if((v & 0x30) == 0) {
            v2 |= (((s)o1).changed(s) ? 0x20 : 16);
        }
        if((v2 & 19) != 18 || !((s)o1).getSkipping()) {
            w w2 = (v1 & 1) == 0 ? w0 : w.Companion;
            ((s)o1).startReplaceGroup(-1816640599);
            e e0 = new e(0, 1, null);
            q.appendInlineContent(e0, "original", k.stringResource(Z0.OcafeProfileInfoFragment_comment_original, ((s)o1), 0));
            e0.append(s);
            i i0 = e0.toAnnotatedString();
            ((s)o1).endReplaceGroup();
            ((s)o1).startReplaceGroup(0x93B8655A);
            Map map0 = F0.createMapBuilder();
            map0.put("original", new p(new E(net.daum.android.cafe.extension.o.getTextDp(27, ((s)o1), 6), net.daum.android.cafe.extension.o.getTextDp(14, ((s)o1), 6), G.Companion.getTextCenter-J6kI3mc(), null), a.INSTANCE.getLambda$-2123346258$app_prodRelease()));
            Map map1 = F0.build(map0);
            ((s)o1).endReplaceGroup();
            int v3 = x.Companion.getCenter-e0LSkKk();
            int v4 = Q.Companion.getEllipsis-gIe3tQ8();
            TextKt.Text-IbK3jfQ(i0, w2, 0L, 0L, null, null, null, 0L, null, x.box-impl(v3), 0L, v4, false, 1, 0, map1, null, null, ((s)o1), v2 << 3 & 0x70, 0xC30, 0x355FC);
            w1 = w2;
        }
        else {
            ((s)o1).skipToGroupEnd();
            w1 = w0;
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Fa.k(w1, s, v, v1, 17));
        }
    }

    public static final void OcafeProfileCommentListItem(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.e e0, l l0, o o0, int v) {
        androidx.compose.runtime.internal.a a2;
        androidx.compose.runtime.internal.a a0;
        A.checkNotNullParameter(e0, "item");
        A.checkNotNullParameter(l0, "onClickComment");
        o o1 = ((s)o0).startRestartGroup(-729630760);
        int v1 = (v & 6) == 0 ? (((s)o1).changedInstance(e0) ? 4 : 2) | v : v;
        if((v & 0x30) == 0) {
            v1 |= (((s)o1).changedInstance(l0) ? 0x20 : 16);
        }
        if((v1 & 19) != 18 || !((s)o1).getSkipping()) {
            Context context0 = (Context)((s)o1).consume(AndroidCompositionLocals_androidKt.getLocalContext());
            w w0 = SizeKt.fillMaxWidth$default(w.Companion, 0.0f, 1, null);
            boolean z = ((s)o1).changedInstance(e0);
            Object object0 = ((s)o1).rememberedValue();
            if(((v1 & 0x70) == 0x20 | z) != 0 || object0 == o.Companion.getEmpty()) {
                object0 = new net.daum.android.cafe.activity.select.fragment.adapter.type.a(27, l0, e0);
                ((s)o1).updateRememberedValue(object0);
            }
            w w1 = I.buttonClickable-Vn3bF5k$default(w0, null, null, ((U7.a)object0), 3, null);
            net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.i i0 = e0.getComment().getThumbnail();
            if(i0 == null) {
                ((s)o1).startReplaceGroup(399864507);
                ((s)o1).endReplaceGroup();
                a0 = null;
            }
            else {
                ((s)o1).startReplaceGroup(399864508);
                a0 = b.rememberComposableLambda(0x546B69B6, true, new u0(i0, 19), ((s)o1), 54);
                ((s)o1).endReplaceGroup();
            }
            if(e0.getShouldShowTextContent()) {
                ((s)o1).startReplaceGroup(400077354);
                androidx.compose.runtime.internal.a a1 = b.rememberComposableLambda(0xCE27149A, true, new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.composable.b(e0, context0, 0), ((s)o1), 54);
                ((s)o1).endReplaceGroup();
                a2 = a1;
            }
            else {
                ((s)o1).startReplaceGroup(400944485);
                ((s)o1).endReplaceGroup();
                a2 = null;
            }
            H.OcafeTablePostListItem(w1, null, a0, a2, b.rememberComposableLambda(0xF69D3774, true, new W(e0, 14), ((s)o1), 54), b.rememberComposableLambda(-1045506349, true, new net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.composable.b(e0, context0, 1), ((s)o1), 54), null, ((s)o1), 0x36000, 66);
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new U(e0, l0, v, 20));
        }
    }

    public static final void a(net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.i i0, o o0, int v) {
        o o1 = ((s)o0).startRestartGroup(0x8B3E22BB);
        if((((v & 6) == 0 ? (((s)o1).changed(i0) ? 4 : 2) | v : v) & 3) != 2 || !((s)o1).getSkipping()) {
            switch(c.$EnumSwitchMapping$2[i0.getType().ordinal()]) {
                case 1: {
                    ((s)o1).startReplaceGroup(-741462860);
                    net.daum.android.cafe.v5.presentation.screen.composable.common.e.CafeAsyncImage(null, i0.getUrl(), S0.img_placeholder_table_rectangle_52_52, null, false, null, net.daum.android.cafe.v5.presentation.screen.composable.common.e.getDefaultImageBorder(((s)o1), 0), net.daum.android.cafe.v5.presentation.screen.composable.common.e.getDefaultImageBorderShape(), null, ((s)o1), 0xC00, 305);
                    ((s)o1).endReplaceGroup();
                    break;
                }
                case 2: {
                    ((s)o1).startReplaceGroup(-741120186);
                    T.CafeEmoticon(null, i0.getUrl(), S0.emoticon_loading, true, ((s)o1), 0xC00, 1);
                    ((s)o1).endReplaceGroup();
                    break;
                }
                default: {
                    ((s)o1).startReplaceGroup(-740916795);
                    ((s)o1).endReplaceGroup();
                }
            }
        }
        else {
            ((s)o1).skipToGroupEnd();
        }
        u1 u10 = ((s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(i0, v, 25));
        }
    }
}

