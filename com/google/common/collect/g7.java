package com.google.common.collect;

import com.google.common.base.E0;
import com.google.common.base.Q;
import com.google.common.base.j0;
import java.util.Map;

public abstract class g7 {
    public static final Y6 a;

    static {
        g7.a = new Y6();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static W6 immutableCell(Object object0, Object object1, Object object2) {
        return new Tables.ImmutableCell(object0, object1, object2);
    }

    public static X6 newCustomTable(Map map0, E0 e00) {
        j0.checkArgument(map0.isEmpty());
        j0.checkNotNull(e00);
        return new StandardTable(map0, e00);
    }

    public static X6 synchronizedTable(X6 x60) {
        return new Synchronized.SynchronizedTable(x60, null);
    }

    public static X6 transformValues(X6 x60, Q q0) {
        return new d7(x60, q0);
    }

    public static X6 transpose(X6 x60) {
        return x60 instanceof f7 ? ((f7)x60).b : new f7(x60);
    }

    public static T5 unmodifiableRowSortedTable(T5 t50) {
        return new Tables.UnmodifiableRowSortedMap(t50);
    }

    public static X6 unmodifiableTable(X6 x60) {
        return new Tables.UnmodifiableTable(x60);
    }
}

