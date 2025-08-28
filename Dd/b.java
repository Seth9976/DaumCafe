package dd;

import Tb.l;
import U7.p;
import Z.k;
import android.content.Context;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import java.time.OffsetDateTime;
import java.util.Date;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.K;

public final class b implements p {
    public final boolean b;
    public final String c;
    public final Context d;
    public final OffsetDateTime e;
    public final boolean f;

    public b(boolean z, String s, Context context0, OffsetDateTime offsetDateTime0, boolean z1) {
        super();
        this.b = z;
        this.c = s;
        this.d = context0;
        this.e = offsetDateTime0;
        this.f = z1;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        if(this.b) {
            ((s)(((o)object0))).startReplaceGroup(0x6A107629);
            TextKt.Text--4IGK_g("", null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((s)(((o)object0))), 6, 0, 0x1FFFE);
            ((s)(((o)object0))).endReplaceGroup();
            return L.INSTANCE;
        }
        ((s)(((o)object0))).startReplaceGroup(1779525907);
        int v = Z0.OcafeProfileInfoFragment_created_table_favorite_count;
        A.checkNotNull(this.c);
        String s = k.stringResource(v, new Object[]{this.c}, ((s)(((o)object0))), 0);
        String s1 = k.stringResource(Z0.acc_favorite_count_info, new Object[]{this.c}, ((s)(((o)object0))), 0);
        Date date0 = l.toDate(this.e);
        String s2 = K.formatTimeline(this.d, date0);
        A.checkNotNullExpressionValue(s2, "formatTimeline(...)");
        d.OcafeTextWithDate(null, null, s, s1, s2, this.f, ((s)(((o)object0))), 0, 3);
        ((s)(((o)object0))).endReplaceGroup();
        return L.INSTANCE;
    }
}

