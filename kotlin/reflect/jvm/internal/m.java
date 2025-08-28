package kotlin.reflect.jvm.internal;

import e8.m;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;

public abstract class M {
    public static final ConcurrentHashMap a;

    static {
        M.a = new ConcurrentHashMap();
    }

    public static final void clearModuleByClassLoaderCache() {
        M.a.clear();
    }

    public static final m getOrCreateModule(Class class0) {
        A.checkNotNullParameter(class0, "<this>");
        ClassLoader classLoader0 = ReflectClassUtilKt.getSafeClassLoader(class0);
        a0 a00 = new a0(classLoader0);
        ConcurrentHashMap concurrentHashMap0 = M.a;
        WeakReference weakReference0 = (WeakReference)concurrentHashMap0.get(a00);
        if(weakReference0 != null) {
            m m0 = (m)weakReference0.get();
            if(m0 != null) {
                return m0;
            }
            concurrentHashMap0.remove(a00, weakReference0);
        }
        m m1 = m.Companion.create(classLoader0);
        while(true) {
            WeakReference weakReference1 = (WeakReference)concurrentHashMap0.putIfAbsent(a00, new WeakReference(m1));
            if(weakReference1 == null) {
                return m1;
            }
            m m2 = (m)weakReference1.get();
            if(m2 != null) {
                return m2;
            }
            concurrentHashMap0.remove(a00, weakReference1);
        }
    }
}

