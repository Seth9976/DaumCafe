package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import U7.l;
import i8.y;
import i8.z;
import java.util.Map;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.r;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.x;
import kotlin.reflect.jvm.internal.impl.utils.a;

public final class LazyJavaTypeParameterResolver implements k {
    public final g a;
    public final m b;
    public final int c;
    public final Map d;
    public final x e;

    public LazyJavaTypeParameterResolver(g g0, m m0, z z0, int v) {
        A.checkNotNullParameter(g0, "c");
        A.checkNotNullParameter(m0, "containingDeclaration");
        A.checkNotNullParameter(z0, "typeParameterOwner");
        super();
        this.a = g0;
        this.b = m0;
        this.c = v;
        this.d = a.mapToIndex(z0.getTypeParameters());
        this.e = ((v)g0.getStorageManager()).createMemoizedFunctionWithNullableValues(new l() {
            {
                LazyJavaTypeParameterResolver.this = lazyJavaTypeParameterResolver0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((y)object0));
            }

            public final r invoke(y y0) {
                A.checkNotNullParameter(y0, "typeParameter");
                Integer integer0 = (Integer)LazyJavaTypeParameterResolver.access$getTypeParameters$p(LazyJavaTypeParameterResolver.this).get(y0);
                return integer0 == null ? null : new r(ContextKt.copyWithNewDefaultTypeQualifiers(ContextKt.child(LazyJavaTypeParameterResolver.access$getC$p(LazyJavaTypeParameterResolver.this), LazyJavaTypeParameterResolver.this), LazyJavaTypeParameterResolver.access$getContainingDeclaration$p(LazyJavaTypeParameterResolver.this).getAnnotations()), y0, LazyJavaTypeParameterResolver.access$getTypeParametersIndexOffset$p(LazyJavaTypeParameterResolver.this) + integer0.intValue(), LazyJavaTypeParameterResolver.access$getContainingDeclaration$p(LazyJavaTypeParameterResolver.this));
            }
        });
    }

    public static final g access$getC$p(LazyJavaTypeParameterResolver lazyJavaTypeParameterResolver0) {
        return lazyJavaTypeParameterResolver0.a;
    }

    public static final m access$getContainingDeclaration$p(LazyJavaTypeParameterResolver lazyJavaTypeParameterResolver0) {
        return lazyJavaTypeParameterResolver0.b;
    }

    public static final Map access$getTypeParameters$p(LazyJavaTypeParameterResolver lazyJavaTypeParameterResolver0) {
        return lazyJavaTypeParameterResolver0.d;
    }

    public static final int access$getTypeParametersIndexOffset$p(LazyJavaTypeParameterResolver lazyJavaTypeParameterResolver0) {
        return lazyJavaTypeParameterResolver0.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.lazy.k
    public v0 resolveTypeParameter(y y0) {
        A.checkNotNullParameter(y0, "javaTypeParameter");
        v0 v00 = (r)this.e.invoke(y0);
        return v00 == null ? this.a.getTypeParameterResolver().resolveTypeParameter(y0) : v00;
    }
}

