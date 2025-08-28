package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import U7.l;
import i8.a;
import i8.d;
import java.util.Iterator;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.builtins.r;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.h;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.x;
import kotlin.sequences.SequencesKt___SequencesKt;

public final class LazyJavaAnnotations implements i {
    public final g b;
    public final d c;
    public final boolean d;
    public final x e;

    public LazyJavaAnnotations(g g0, d d0, boolean z) {
        A.checkNotNullParameter(g0, "c");
        A.checkNotNullParameter(d0, "annotationOwner");
        super();
        this.b = g0;
        this.c = d0;
        this.d = z;
        this.e = ((v)g0.getComponents().getStorageManager()).createMemoizedFunctionWithNullableValues(new l() {
            {
                LazyJavaAnnotations.this = lazyJavaAnnotations0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((a)object0));
            }

            public final kotlin.reflect.jvm.internal.impl.descriptors.annotations.d invoke(a a0) {
                A.checkNotNullParameter(a0, "annotation");
                g g0 = LazyJavaAnnotations.access$getC$p(LazyJavaAnnotations.this);
                boolean z = LazyJavaAnnotations.access$getAreAnnotationsFreshlySupported$p(LazyJavaAnnotations.this);
                return kotlin.reflect.jvm.internal.impl.load.java.components.d.INSTANCE.mapOrResolveJavaAnnotation(a0, g0, z);
            }
        });
    }

    public LazyJavaAnnotations(g g0, d d0, boolean z, int v, s s0) {
        if((v & 4) != 0) {
            z = false;
        }
        this(g0, d0, z);
    }

    public static final boolean access$getAreAnnotationsFreshlySupported$p(LazyJavaAnnotations lazyJavaAnnotations0) {
        return lazyJavaAnnotations0.d;
    }

    public static final g access$getC$p(LazyJavaAnnotations lazyJavaAnnotations0) {
        return lazyJavaAnnotations0.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.i
    public kotlin.reflect.jvm.internal.impl.descriptors.annotations.d findAnnotation(kotlin.reflect.jvm.internal.impl.name.d d0) {
        A.checkNotNullParameter(d0, "fqName");
        d d1 = this.c;
        a a0 = d1.findAnnotation(d0);
        if(a0 != null) {
            kotlin.reflect.jvm.internal.impl.descriptors.annotations.d d2 = (kotlin.reflect.jvm.internal.impl.descriptors.annotations.d)this.e.invoke(a0);
            return d2 == null ? kotlin.reflect.jvm.internal.impl.load.java.components.d.INSTANCE.findMappedJavaAnnotation(d0, d1, this.b) : d2;
        }
        return kotlin.reflect.jvm.internal.impl.load.java.components.d.INSTANCE.findMappedJavaAnnotation(d0, d1, this.b);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.i
    public boolean hasAnnotation(kotlin.reflect.jvm.internal.impl.name.d d0) {
        return h.hasAnnotation(this, d0);
    }

    // 去混淆评级： 低(20)
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.i
    public boolean isEmpty() {
        return this.c.getAnnotations().isEmpty() && !this.c.isDeprecatedInJavaDoc();
    }

    @Override
    public Iterator iterator() {
        return SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.plus(SequencesKt___SequencesKt.map(s0.asSequence(this.c.getAnnotations()), this.e), kotlin.reflect.jvm.internal.impl.load.java.components.d.INSTANCE.findMappedJavaAnnotation(r.deprecated, this.c, this.b))).iterator();
    }
}

