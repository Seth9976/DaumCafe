package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles.composable;

import U7.q;
import androidx.compose.foundation.lazy.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.comments.composable.e;

public final class d implements q {
    public final int b;
    public final Integer c;

    public d(Integer integer0, int v) {
        this.b = v;
        this.c = integer0;
        super();
    }

    @Override  // U7.q
    public final Object invoke(Object object0, Object object1, Object object2) {
        int v = (int)(((Integer)object2));
        if(this.b != 0) {
            A.checkNotNullParameter(((b)object0), "$this$CafePagingLazyColumn");
            if((v & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
                ((s)(((o)object1))).skipToGroupEnd();
                return L.INSTANCE;
            }
            Integer integer0 = this.c;
            if(integer0 == null) {
                ((s)(((o)object1))).startReplaceGroup(102015501);
            }
            else {
                ((s)(((o)object1))).startReplaceGroup(102015502);
                e.a(integer0.intValue(), ((s)(((o)object1))), 0);
            }
            ((s)(((o)object1))).endReplaceGroup();
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((b)object0), "$this$CafePagingLazyColumn");
        if((v & 17) == 16 && ((s)(((o)object1))).getSkipping()) {
            ((s)(((o)object1))).skipToGroupEnd();
            return L.INSTANCE;
        }
        Integer integer1 = this.c;
        if(integer1 == null) {
            ((s)(((o)object1))).startReplaceGroup(0x2B32A30A);
        }
        else {
            ((s)(((o)object1))).startReplaceGroup(0x2B32A30B);
            g.a(integer1.intValue(), ((s)(((o)object1))), 0);
        }
        ((s)(((o)object1))).endReplaceGroup();
        return L.INSTANCE;
    }
}

