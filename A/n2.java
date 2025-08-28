package a;

import U7.l;
import d.q;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.json.g;

public final class n2 extends Lambda implements l {
    public static final n2 a;

    static {
        n2.a = new n2();
    }

    public n2() {
        super(1);
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A.checkNotNullParameter(((g)object0), "$this$Json");
        ((g)object0).setSerializersModule(q.a);
        return L.INSTANCE;
    }
}

