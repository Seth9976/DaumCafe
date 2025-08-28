package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Map;
import kotlin.collections.F0;
import kotlin.jvm.internal.A;

public final class M0 {
    public static final M0 INSTANCE;
    public static final Map a;

    static {
        M0.INSTANCE = new M0();  // 初始化器: Ljava/lang/Object;-><init>()V
        Map map0 = F0.createMapBuilder();
        map0.put(I0.INSTANCE, 0);
        map0.put(H0.INSTANCE, 0);
        map0.put(E0.INSTANCE, 1);
        map0.put(J0.INSTANCE, 1);
        map0.put(K0.INSTANCE, 2);
        M0.a = F0.build(map0);
    }

    public final Integer compareLocal$compiler_common(N0 n00, N0 n01) {
        A.checkNotNullParameter(n00, "first");
        A.checkNotNullParameter(n01, "second");
        if(n00 == n01) {
            return 0;
        }
        Integer integer0 = (Integer)M0.a.get(n00);
        Integer integer1 = (Integer)M0.a.get(n01);
        return integer0 == null || integer1 == null || A.areEqual(integer0, integer1) ? null : ((int)(((int)integer0) - ((int)integer1)));
    }

    public final boolean isPrivate(N0 n00) {
        A.checkNotNullParameter(n00, "visibility");
        return n00 == H0.INSTANCE || n00 == I0.INSTANCE;
    }
}

