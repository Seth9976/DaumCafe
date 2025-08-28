package net.daum.android.cafe.v5.presentation.screen.otable.home.latest;

import Fa.X;
import U7.l;
import U7.t;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import java.util.List;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import ld.c;
import net.daum.android.cafe.activity.popular.read.b;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.presentation.model.LatestPost;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.AdItem;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem.Notice;
import net.daum.android.cafe.v5.presentation.model.LatestPostItem;
import net.daum.android.cafe.v5.presentation.screen.composable.common.K;

public final class w implements t {
    public final List b;
    public final l c;
    public final b d;

    public w(l l0, List list0, b b0) {
        super();
        this.b = list0;
        this.c = l0;
        this.d = b0;
    }

    @Override  // U7.t
    public final Object invoke(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
        int v = (int)(((Integer)object2));
        int v1 = (int)(((Integer)object5));
        A.checkNotNullParameter(((androidx.compose.foundation.lazy.b)object0), "$this$itemsIndexedWithTiaraSection");
        A.checkNotNullParameter(((LatestPostItem)object3), "item");
        int v2 = (v1 & 0x30) == 0 ? (((s)(((o)object4))).changed(((n)object1)) ? 0x20 : 16) | v1 : v1;
        if((v1 & 0x180) == 0) {
            v2 |= (((s)(((o)object4))).changed(v) ? 0x100 : 0x80);
        }
        if((v1 & 0xC00) == 0) {
            v2 |= (((s)(((o)object4))).changed(((LatestPostItem)object3)) ? 0x800 : 0x400);
        }
        boolean z = true;
        if((v2 & 9361) == 9360 && ((s)(((o)object4))).getSkipping()) {
            ((s)(((o)object4))).skipToGroupEnd();
            return L.INSTANCE;
        }
        if(((LatestPostItem)object3) instanceof AdItem) {
            ((s)(((o)object4))).startReplaceGroup(-1194703189);
            c.OtableLatestAdListItem(SizeKt.fillMaxWidth$default(androidx.compose.ui.w.Companion, 0.0f, 1, null), ((AdItem)(((LatestPostItem)object3))), ((s)(((o)object4))), 6, 0);
            ((s)(((o)object4))).endReplaceGroup();
            goto label_50;
        }
        l l0 = this.c;
        boolean z5 = false;
        if(((LatestPostItem)object3) instanceof LatestPost) {
            z5 = true;
            ((s)(((o)object4))).startReplaceGroup(0xB8CDBD8F);
            androidx.compose.ui.w w0 = SizeKt.fillMaxWidth$default(androidx.compose.ui.w.Companion, 0.0f, 1, null);
            String s = ((LatestPost)(((LatestPostItem)object3))).getAuthorId();
            boolean z1 = ((LatestPost)(((LatestPostItem)object3))).isBlinded();
            boolean z2 = ((s)(((o)object4))).changed(l0);
            Object object6 = ((s)(((o)object4))).rememberedValue();
            if((z2 | (v2 & 0x1C00) == 0x800) != 0 || object6 == o.Companion.getEmpty()) {
                object6 = new x(l0, ((LatestPostItem)object3), 0);
                ((s)(((o)object4))).updateRememberedValue(object6);
            }
            boolean z3 = ((s)(((o)object4))).changed(l0);
            Object object7 = ((s)(((o)object4))).rememberedValue();
            if(((v2 & 0x1C00) == 0x800 | z3) != 0 || object7 == o.Companion.getEmpty()) {
                object7 = new x(l0, ((LatestPostItem)object3), 1);
                ((s)(((o)object4))).updateRememberedValue(object7);
            }
            a a0 = androidx.compose.runtime.internal.b.rememberComposableLambda(0xA84AD367, true, new X(((LatestPostItem)object3), this.d, l0, ((n)object1), v, 15), ((s)(((o)object4))), 54);
            kd.a.OtableFilteredPostItem(w0, this.b, s, z1, ((U7.a)object6), ((U7.a)object7), a0, ((s)(((o)object4))), 0x180006, 0);
            ((s)(((o)object4))).endReplaceGroup();
        }
        else if(((LatestPostItem)object3) instanceof Notice) {
            z5 = true;
            ((s)(((o)object4))).startReplaceGroup(0xB8ED1B0B);
            androidx.compose.ui.w w1 = SizeKt.fillMaxWidth$default(androidx.compose.ui.w.Companion, 0.0f, 1, null);
            boolean z4 = ((s)(((o)object4))).changed(l0);
            if((v2 & 0x1C00) != 0x800) {
                z = false;
            }
            Object object8 = ((s)(((o)object4))).rememberedValue();
            if((z4 | z) != 0 || object8 == o.Companion.getEmpty()) {
                object8 = new x(l0, ((LatestPostItem)object3), 2);
                ((s)(((o)object4))).updateRememberedValue(object8);
            }
            D.a(ClickableKt.clickable-XHw0xAI$default(w1, false, null, null, ((U7.a)object8), 7, null), ((Notice)(((LatestPostItem)object3))), ((s)(((o)object4))), 0, 0);
            ((s)(((o)object4))).endReplaceGroup();
        }
        if(z5) {
        label_50:
            if(((LatestPostItem)object3).getHasDivider()) {
                ((s)(((o)object4))).startReplaceGroup(0xB8F30498);
                K.CafeSimpleLineDivider-aM-cp0Q(null, ud.c.INSTANCE.getColors(((s)(((o)object4))), 6).getLineDivider(((s)(((o)object4))), 0), 12.0f, ((s)(((o)object4))), 0x180, 1);
            }
            else {
                ((s)(((o)object4))).startReplaceGroup(-1200472072);
            }
            ((s)(((o)object4))).endReplaceGroup();
            return L.INSTANCE;
        }
        ((s)(((o)object4))).startReplaceGroup(0xE4EDC405);
        ((s)(((o)object4))).endReplaceGroup();
        throw new NoWhenBranchMatchedException();
    }
}

