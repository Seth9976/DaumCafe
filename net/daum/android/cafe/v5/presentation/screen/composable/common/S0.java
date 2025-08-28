package net.daum.android.cafe.v5.presentation.screen.composable.common;

import U7.p;
import U7.q;
import androidx.compose.runtime.internal.a;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.Z0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.q0;
import g0.c;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.L;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;

public final class s0 implements p {
    public final int b;
    public final p c;
    public final q d;

    public s0(p p0, q q0, int v) {
        this.b = v;
        this.c = p0;
        this.d = q0;
        super();
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        Integer integer0;
        if(this.b != 0) {
            if((((int)(((Integer)object1))) & 3) == 2 && ((s)(((o)object0))).getSkipping()) {
                ((s)(((o)object0))).skipToGroupEnd();
                return L.INSTANCE;
            }
            t0.a(this.c, this.d, ((o)object0), 0);
            return L.INSTANCE;
        }
        A.checkNotNullParameter(((Z0)object0), "$this$SubcomposeLayout");
        int v = c.getMaxWidth-impl(((c)object1).unbox-impl());
        int v1 = c.getMaxHeight-impl(((c)object1).unbox-impl());
        long v2 = c.copy-Zbe2FdA$default(((c)object1).unbox-impl(), 0, 0, 0, 0, 10, null);
        Iterable iterable0 = ((Z0)object0).subcompose(CafeScaffoldLayoutContent.TopBar, this.c);
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object2: iterable0) {
            arrayList0.add(((m0)object2).measure-BRTryo0(v2));
        }
        Iterator iterator1 = arrayList0.iterator();
        if(iterator1.hasNext()) {
            Object object3 = iterator1.next();
            Integer integer1 = ((N0)object3).getHeight();
            while(iterator1.hasNext()) {
                Object object4 = iterator1.next();
                Integer integer2 = ((N0)object4).getHeight();
                if(integer1.compareTo(integer2) < 0) {
                    integer1 = integer2;
                }
            }
            integer0 = integer1;
        }
        else {
            integer0 = null;
        }
        a a0 = b.composableLambdaInstance(0x9BDFA05B, true, new V8.a(arrayList0, ((Z0)object0), (integer0 == null ? 0 : ((int)integer0)), this.d));
        Iterable iterable1 = ((Z0)object0).subcompose(CafeScaffoldLayoutContent.Content, a0);
        ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable1, 10));
        for(Object object5: iterable1) {
            arrayList1.add(((m0)object5).measure-BRTryo0(v2));
        }
        return q0.layout$default(((Z0)object0), v, v1, null, new net.daum.android.cafe.v5.presentation.screen.composable.common.c(3, arrayList1, arrayList0), 4, null);
    }
}

