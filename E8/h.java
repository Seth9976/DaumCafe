package e8;

import i8.g;
import java.io.InputStream;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.s;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.load.kotlin.J;
import kotlin.reflect.jvm.internal.impl.load.kotlin.K;
import kotlin.reflect.jvm.internal.impl.load.kotlin.L;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.a;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.d;

public final class h implements L {
    public final ClassLoader a;
    public final d b;

    public h(ClassLoader classLoader0) {
        A.checkNotNullParameter(classLoader0, "classLoader");
        super();
        this.a = classLoader0;
        this.b = new d();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.L
    public InputStream findBuiltInsData(kotlin.reflect.jvm.internal.impl.name.d d0) {
        A.checkNotNullParameter(d0, "packageFqName");
        if(!d0.startsWith(s.BUILT_INS_PACKAGE_NAME)) {
            return null;
        }
        String s = a.INSTANCE.getBuiltInsFilePath(d0);
        return this.b.loadResource(s);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.L
    public K findKotlinClassOrContent(g g0, o8.h h0) {
        A.checkNotNullParameter(g0, "javaClass");
        A.checkNotNullParameter(h0, "jvmMetadataVersion");
        kotlin.reflect.jvm.internal.impl.name.d d0 = ((ReflectJavaClass)g0).getFqName();
        if(d0 != null) {
            String s = d0.asString();
            if(s != null) {
                Class class0 = e.tryLoadClass(this.a, s);
                if(class0 != null) {
                    e8.g g1 = e8.g.Factory.create(class0);
                    if(g1 != null) {
                        return new J(g1, null, 2, null);
                    }
                }
            }
        }
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.kotlin.L
    public K findKotlinClassOrContent(c c0, o8.h h0) {
        A.checkNotNullParameter(c0, "classId");
        A.checkNotNullParameter(h0, "jvmMetadataVersion");
        String s = i.access$toRuntimeFqName(c0);
        Class class0 = e.tryLoadClass(this.a, s);
        if(class0 != null) {
            e8.g g0 = e8.g.Factory.create(class0);
            if(g0 != null) {
                return new J(g0, null, 2, null);
            }
        }
        return null;
    }
}

