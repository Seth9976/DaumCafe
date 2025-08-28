package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import U7.a;
import U7.p;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import kotlin.L;

public final class i implements p {
    public final OtableWriteSelectTableActivity b;
    public final a2 c;

    public i(OtableWriteSelectTableActivity otableWriteSelectTableActivity0, a2 a20) {
        super();
        this.b = otableWriteSelectTableActivity0;
        this.c = a20;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
            ((s)(((o)object0))).skipToGroupEnd();
            return L.INSTANCE;
        }
        f f0 = (f)this.c.getValue();
        OtableWriteSelectTableActivity otableWriteSelectTableActivity0 = this.b;
        boolean z = ((s)(((o)object0))).changedInstance(otableWriteSelectTableActivity0);
        Object object2 = ((s)(((o)object0))).rememberedValue();
        if(z || object2 == o.Companion.getEmpty()) {
            object2 = new OtableWriteSelectTableActivity.onCreate.1.2.1.1(otableWriteSelectTableActivity0);
            ((s)(((o)object0))).updateRememberedValue(object2);
        }
        boolean z1 = ((s)(((o)object0))).changedInstance(otableWriteSelectTableActivity0);
        Object object3 = ((s)(((o)object0))).rememberedValue();
        if(z1 || object3 == o.Companion.getEmpty()) {
            object3 = new OtableWriteSelectTableActivity.onCreate.1.2.2.1(otableWriteSelectTableActivity0);
            ((s)(((o)object0))).updateRememberedValue(object3);
        }
        net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.o.OtableWriteSelectTableScreen(f0, ((p)object2), ((a)object3), ((s)(((o)object0))), 0);
        return L.INSTANCE;
    }
}

