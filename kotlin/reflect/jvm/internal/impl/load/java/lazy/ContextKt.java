package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import U7.a;
import i8.z;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.load.java.D;

public abstract class ContextKt {
    public static final g child(g g0, k k0) {
        A.checkNotNullParameter(g0, "<this>");
        A.checkNotNullParameter(k0, "typeParameterResolver");
        return new g(g0.getComponents(), k0, g0.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
    }

    public static final g childForClassOrPackage(g g0, kotlin.reflect.jvm.internal.impl.descriptors.g g1, z z0, int v) {
        A.checkNotNullParameter(g0, "<this>");
        A.checkNotNullParameter(g1, "containingDeclaration");
        kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt.childForClassOrPackage.1 contextKt$childForClassOrPackage$10 = new a(g0, g1) {
            final kotlin.reflect.jvm.internal.impl.descriptors.g $containingDeclaration;
            final g $this_childForClassOrPackage;

            {
                this.$this_childForClassOrPackage = g0;
                this.$containingDeclaration = g1;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final D invoke() {
                i i0 = this.$containingDeclaration.getAnnotations();
                return ContextKt.computeNewDefaultTypeQualifiers(this.$this_childForClassOrPackage, i0);
            }
        };
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, contextKt$childForClassOrPackage$10);
        kotlin.reflect.jvm.internal.impl.load.java.lazy.a a0 = g0.getComponents();
        return z0 == null ? new g(a0, g0.getTypeParameterResolver(), l0) : new g(a0, new LazyJavaTypeParameterResolver(g0, g1, z0, v), l0);
    }

    public static g childForClassOrPackage$default(g g0, kotlin.reflect.jvm.internal.impl.descriptors.g g1, z z0, int v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            z0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        return ContextKt.childForClassOrPackage(g0, g1, z0, v);
    }

    public static final g childForMethod(g g0, m m0, z z0, int v) {
        A.checkNotNullParameter(g0, "<this>");
        A.checkNotNullParameter(m0, "containingDeclaration");
        A.checkNotNullParameter(z0, "typeParameterOwner");
        l l0 = g0.getDelegateForDefaultTypeQualifiers$descriptors_jvm();
        kotlin.reflect.jvm.internal.impl.load.java.lazy.a a0 = g0.getComponents();
        return z0 == null ? new g(a0, g0.getTypeParameterResolver(), l0) : new g(a0, new LazyJavaTypeParameterResolver(g0, m0, z0, v), l0);
    }

    public static g childForMethod$default(g g0, m m0, z z0, int v, int v1, Object object0) {
        if((v1 & 4) != 0) {
            v = 0;
        }
        return ContextKt.childForMethod(g0, m0, z0, v);
    }

    public static final D computeNewDefaultTypeQualifiers(g g0, i i0) {
        A.checkNotNullParameter(g0, "<this>");
        A.checkNotNullParameter(i0, "additionalAnnotations");
        return g0.getComponents().getAnnotationTypeQualifierResolver().extractAndMergeDefaultQualifiers(g0.getDefaultTypeQualifiers(), i0);
    }

    public static final g copyWithNewDefaultTypeQualifiers(g g0, i i0) {
        A.checkNotNullParameter(g0, "<this>");
        A.checkNotNullParameter(i0, "additionalAnnotations");
        if(!i0.isEmpty()) {
            kotlin.reflect.jvm.internal.impl.load.java.lazy.ContextKt.copyWithNewDefaultTypeQualifiers.1 contextKt$copyWithNewDefaultTypeQualifiers$10 = new a(g0, i0) {
                final i $additionalAnnotations;
                final g $this_copyWithNewDefaultTypeQualifiers;

                {
                    this.$this_copyWithNewDefaultTypeQualifiers = g0;
                    this.$additionalAnnotations = i0;
                    super(0);
                }

                @Override  // U7.a
                public Object invoke() {
                    return this.invoke();
                }

                public final D invoke() {
                    return ContextKt.computeNewDefaultTypeQualifiers(this.$this_copyWithNewDefaultTypeQualifiers, this.$additionalAnnotations);
                }
            };
            return new g(g0.getComponents(), g0.getTypeParameterResolver(), n.lazy(LazyThreadSafetyMode.NONE, contextKt$copyWithNewDefaultTypeQualifiers$10));
        }
        return g0;
    }

    public static final g replaceComponents(g g0, kotlin.reflect.jvm.internal.impl.load.java.lazy.a a0) {
        A.checkNotNullParameter(g0, "<this>");
        A.checkNotNullParameter(a0, "components");
        return new g(a0, g0.getTypeParameterResolver(), g0.getDelegateForDefaultTypeQualifiers$descriptors_jvm());
    }
}

