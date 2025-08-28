package net.daum.android.cafe.activity.myfeed.bookmark;

import U7.p;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import net.daum.android.cafe.extension.FlowKt;

public final class g implements p {
    public final BookmarkFragment b;

    public g(BookmarkFragment bookmarkFragment0) {
        super();
        this.b = bookmarkFragment0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        BookmarkFragment bookmarkFragment0 = this.b;
        a a0 = (a)FlowKt.collectAsStateWithLifecycle(bookmarkFragment0.m().getBottomBarState(), null, null, ((o)object0), 0, 3).getValue();
        boolean z = ((s)(((o)object0))).changedInstance(bookmarkFragment0);
        Object object2 = ((s)(((o)object0))).rememberedValue();
        if(z || object2 == o.Companion.getEmpty()) {
            object2 = new e(bookmarkFragment0, 4);
            ((s)(((o)object0))).updateRememberedValue(object2);
        }
        boolean z1 = ((s)(((o)object0))).changedInstance(bookmarkFragment0);
        Object object3 = ((s)(((o)object0))).rememberedValue();
        if(z1 || object3 == o.Companion.getEmpty()) {
            object3 = new e(bookmarkFragment0, 5);
            ((s)(((o)object0))).updateRememberedValue(object3);
        }
        na.a.BookmarkBottomBar(a0, ((U7.a)object2), ((U7.a)object3), ((s)(((o)object0))), 0);
        return L.INSTANCE;
    }
}

