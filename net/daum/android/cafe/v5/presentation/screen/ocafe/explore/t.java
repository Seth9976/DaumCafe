package net.daum.android.cafe.v5.presentation.screen.ocafe.explore;

import U7.p;
import U7.q;
import U7.r;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.v5.domain.model.OtableCategoryModel;

public final class t implements r {
    public final p b;
    public final q c;

    public t(q q0, p p0) {
        super();
        this.b = p0;
        this.c = q0;
    }

    @Override  // U7.r
    public final Object invoke(Object object0, Object object1, Object object2, Object object3) {
        ((Integer)object0).intValue();
        int v = (int)(((Integer)object3));
        A.checkNotNullParameter(((y)object1), "pageItem");
        if((v & 0x30) == 0) {
            v |= (((s)(((o)object2))).changed(((y)object1)) ? 0x20 : 16);
        }
        if((v & 0x91) == 0x90 && ((s)(((o)object2))).getSkipping()) {
            ((s)(((o)object2))).skipToGroupEnd();
            return L.INSTANCE;
        }
        if(((y)object1) instanceof x) {
            ((s)(((o)object2))).startReplaceGroup(1301525883);
            this.b.invoke(((s)(((o)object2))), 0);
            ((s)(((o)object2))).endReplaceGroup();
            return L.INSTANCE;
        }
        if(((y)object1) instanceof w) {
            ((s)(((o)object2))).startReplaceGroup(1301669289);
            OtableCategoryModel otableCategoryModel0 = ((w)(((y)object1))).getCategory();
            this.c.invoke(otableCategoryModel0, ((s)(((o)object2))), 0);
            ((s)(((o)object2))).endReplaceGroup();
            return L.INSTANCE;
        }
        ((s)(((o)object2))).startReplaceGroup(1288908182);
        ((s)(((o)object2))).endReplaceGroup();
        throw new NoWhenBranchMatchedException();
    }
}

