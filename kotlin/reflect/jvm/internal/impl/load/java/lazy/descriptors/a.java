package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import i8.n;
import i8.w;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.collections.T0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.i;

public final class a implements b {
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b
    public n findFieldByName(i i0) {
        A.checkNotNullParameter(i0, "name");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b
    public Collection findMethodsByName(i i0) {
        return this.findMethodsByName(i0);
    }

    public List findMethodsByName(i i0) {
        A.checkNotNullParameter(i0, "name");
        return h0.emptyList();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b
    public w findRecordComponentByName(i i0) {
        A.checkNotNullParameter(i0, "name");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b
    public Set getFieldNames() {
        return T0.emptySet();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b
    public Set getMethodNames() {
        return T0.emptySet();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.b
    public Set getRecordComponentNames() {
        return T0.emptySet();
    }
}

