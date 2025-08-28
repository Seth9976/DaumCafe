package e8;

import i8.g;
import i8.u;
import java.util.Set;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.y;
import kotlin.reflect.jvm.internal.impl.load.java.m;
import kotlin.reflect.jvm.internal.impl.load.java.n;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.text.N;

public final class d implements n {
    public final ClassLoader a;

    public d(ClassLoader classLoader0) {
        A.checkNotNullParameter(classLoader0, "classLoader");
        super();
        this.a = classLoader0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.n
    public g findClass(m m0) {
        A.checkNotNullParameter(m0, "request");
        c c0 = m0.getClassId();
        kotlin.reflect.jvm.internal.impl.name.d d0 = c0.getPackageFqName();
        A.checkNotNullExpressionValue(d0, "classId.packageFqName");
        String s = c0.getRelativeClassName().asString();
        A.checkNotNullExpressionValue(s, "classId.relativeClassName.asString()");
        String s1 = N.replace$default(s, '.', '$', false, 4, null);
        if(!d0.isRoot()) {
            s1 = d0.asString() + '.' + s1;
        }
        Class class0 = e.tryLoadClass(this.a, s1);
        return class0 != null ? new ReflectJavaClass(class0) : null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.n
    public u findPackage(kotlin.reflect.jvm.internal.impl.name.d d0, boolean z) {
        A.checkNotNullParameter(d0, "fqName");
        return new y(d0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.n
    public Set knownClassNamesInPackage(kotlin.reflect.jvm.internal.impl.name.d d0) {
        A.checkNotNullParameter(d0, "packageFqName");
        return null;
    }
}

