package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.d0;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.storage.E;

public final class T implements U {
    public static final T INSTANCE;

    static {
        T.INSTANCE = new T();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.U
    public d0 compute(ModuleDescriptorImpl moduleDescriptorImpl0, d d0, E e0) {
        A.checkNotNullParameter(moduleDescriptorImpl0, "module");
        A.checkNotNullParameter(d0, "fqName");
        A.checkNotNullParameter(e0, "storageManager");
        return new LazyPackageViewDescriptorImpl(moduleDescriptorImpl0, d0, e0);
    }
}

