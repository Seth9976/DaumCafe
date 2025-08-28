package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.composable;

import Tb.l;
import U7.p;
import Z.k;
import android.content.Context;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.text.i;
import androidx.compose.ui.text.style.Q;
import dd.d;
import java.util.Date;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.util.K;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.e;
import u0.h;

public final class b implements p {
    public final int b;
    public final e c;
    public final Context d;

    public b(e e0, Context context0, int v) {
        this.b = v;
        this.c = e0;
        this.d = context0;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        i i0;
        String s;
        if(this.b != 0) {
            if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                ((s)(((o)object0))).skipToGroupEnd();
                return L.INSTANCE;
            }
            e e0 = this.c;
            if(e0.getTable().getRestrictionStatus().isTableInfoRestricted()) {
                ((s)(((o)object0))).startReplaceGroup(0x193B36BF);
                s = k.stringResource(Z0.OcafeProfileInfoFragment_restricted_table_title, ((s)(((o)object0))), 0);
                ((s)(((o)object0))).endReplaceGroup();
            }
            else {
                ((s)(((o)object0))).startReplaceGroup(0x193CF918);
                ((s)(((o)object0))).endReplaceGroup();
                s = e0.getTable().getName();
            }
            Date date0 = l.toDate(e0.getComment().getUpdatedAt());
            String s1 = K.formatTimeline(this.d, date0);
            A.checkNotNullExpressionValue(s1, "formatTimeline(...)");
            d.OcafeTextWithDate(null, s, null, null, s1, e0.getComment().isNew(), ((o)object0), 0, 13);
            return L.INSTANCE;
        }
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        e e1 = this.c;
        switch(c.$EnumSwitchMapping$0[e1.getComment().getStatus().ordinal()]) {
            case 1: {
                i0 = new i(e1.getComment().getContent(), null, null, 6, null);
                break;
            }
            case 2: 
            case 3: {
                int v = Z0.OcafeProfileInfoFragment_restricted_item_title;
                String[] arr_s = {String.valueOf(h.getColor(this.d, Q0.type_blue)), e1.getComment().getContent()};
                i0 = U.toAnnotatedString(net.daum.android.cafe.extension.k.getTemplateMessage(this.d, v, arr_s));
                break;
            }
            case 4: {
                i0 = new i("", null, null, 6, null);
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        TextKt.Text-IbK3jfQ(i0, null, 0L, 0L, null, null, null, 0L, null, null, 0L, Q.Companion.getEllipsis-gIe3tQ8(), false, 2, 0, null, null, null, ((o)object0), 0, 0xC30, 0x3D7FE);
        return L.INSTANCE;
    }
}

