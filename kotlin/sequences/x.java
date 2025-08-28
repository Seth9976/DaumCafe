package kotlin.sequences;

import U7.p;
import java.util.Iterator;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.A;

public class x {
    public x() {
        super();
    }

    public static Iterator iterator(p p0) {
        A.checkNotNullParameter(p0, "block");
        Iterator iterator0 = new u();
        ((u)iterator0).setNextStep(IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted(p0, iterator0, ((d)iterator0)));
        return iterator0;
    }

    public static t sequence(p p0) {
        A.checkNotNullParameter(p0, "block");
        return new w(p0);
    }
}

