package kotlin.reflect.jvm.internal.impl.resolve;

import U7.p;
import java.util.Collection;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.O;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.n;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.types.checker.j;
import kotlin.reflect.jvm.internal.impl.types.checker.k;

public final class DescriptorEquivalenceForOverrides {
    public static final DescriptorEquivalenceForOverrides INSTANCE;

    static {
        DescriptorEquivalenceForOverrides.INSTANCE = new DescriptorEquivalenceForOverrides();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final boolean a(n n0, n n1, p p0, boolean z) {
        m m0 = n0.getContainingDeclaration();
        m m1 = n1.getContainingDeclaration();
        return m0 instanceof c || m1 instanceof c ? ((Boolean)p0.invoke(m0, m1)).booleanValue() : DescriptorEquivalenceForOverrides.areEquivalent$default(this, m0, m1, z, false, 8, null);
    }

    public final boolean areCallableDescriptorsEquivalent(b b0, b b1, boolean z, boolean z1, boolean z2, k k0) {
        A.checkNotNullParameter(b0, "a");
        A.checkNotNullParameter(b1, "b");
        A.checkNotNullParameter(k0, "kotlinTypeRefiner");
        if(A.areEqual(b0, b1)) {
            return true;
        }
        if(!A.areEqual(b0.getName(), b1.getName())) {
            return false;
        }
        if(z1 && b0 instanceof O && b1 instanceof O && ((O)b0).isExpect() != ((O)b1).isExpect()) {
            return false;
        }
        if(A.areEqual(b0.getContainingDeclaration(), b1.getContainingDeclaration())) {
            if(!z) {
                return false;
            }
            if(!A.areEqual(DescriptorEquivalenceForOverrides.b(b0), DescriptorEquivalenceForOverrides.b(b1))) {
                return false;
            }
        }
        if(f.isLocal(b0) || f.isLocal(b1) || !this.a(b0, b1, kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides.areCallableDescriptorsEquivalent.1.INSTANCE, z)) {
            return false;
        }
        u u0 = u.create(k0, new kotlin.reflect.jvm.internal.impl.resolve.c(z, b0, b1));
        A.checkNotNullExpressionValue(u0, "create(kotlinTypeRefiner…= a && y == b }\n        }");
        return u0.isOverridableBy(b0, b1, null, !z2).getResult() == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE && u0.isOverridableBy(b1, b0, null, !z2).getResult() == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE;

        final class kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides.areCallableDescriptorsEquivalent.1 extends Lambda implements p {
            public static final kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides.areCallableDescriptorsEquivalent.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides.areCallableDescriptorsEquivalent.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides.areCallableDescriptorsEquivalent.1();
            }

            public kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides.areCallableDescriptorsEquivalent.1() {
                super(2);
            }

            public final Boolean invoke(m m0, m m1) {
                return false;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((m)object0), ((m)object1));
            }
        }


        final class kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides.areCallableDescriptorsEquivalent.overridingUtil.1.1 extends Lambda implements p {
            final b $a;
            final b $b;

            public kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides.areCallableDescriptorsEquivalent.overridingUtil.1.1(b b0, b b1) {
                this.$a = b0;
                this.$b = b1;
                super(2);
            }

            // 去混淆评级： 低(20)
            public final Boolean invoke(m m0, m m1) {
                return !A.areEqual(m0, this.$a) || !A.areEqual(m1, this.$b) ? false : true;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((m)object0), ((m)object1));
            }
        }

    }

    public static boolean areCallableDescriptorsEquivalent$default(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides0, b b0, b b1, boolean z, boolean z1, boolean z2, k k0, int v, Object object0) {
        if((v & 8) != 0) {
            z1 = true;
        }
        if((v & 16) != 0) {
            z2 = false;
        }
        return descriptorEquivalenceForOverrides0.areCallableDescriptorsEquivalent(b0, b1, z, z1, z2, k0);
    }

    public final boolean areEquivalent(m m0, m m1, boolean z, boolean z1) {
        if(m0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f && m1 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f) {
            return A.areEqual(((kotlin.reflect.jvm.internal.impl.descriptors.f)m0).getTypeConstructor(), ((kotlin.reflect.jvm.internal.impl.descriptors.f)m1).getTypeConstructor());
        }
        if(m0 instanceof v0 && m1 instanceof v0) {
            return DescriptorEquivalenceForOverrides.areTypeParametersEquivalent$default(this, ((v0)m0), ((v0)m1), z, null, 8, null);
        }
        if(m0 instanceof b && m1 instanceof b) {
            return DescriptorEquivalenceForOverrides.areCallableDescriptorsEquivalent$default(this, ((b)m0), ((b)m1), z, z1, false, j.INSTANCE, 16, null);
        }
        return !(m0 instanceof Z) || !(m1 instanceof Z) ? A.areEqual(m0, m1) : A.areEqual(((Q)(((Z)m0))).getFqName(), ((Q)(((Z)m1))).getFqName());
    }

    public static boolean areEquivalent$default(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides0, m m0, m m1, boolean z, boolean z1, int v, Object object0) {
        if((v & 8) != 0) {
            z1 = true;
        }
        return descriptorEquivalenceForOverrides0.areEquivalent(m0, m1, z, z1);
    }

    public final boolean areTypeParametersEquivalent(v0 v00, v0 v01, boolean z) {
        A.checkNotNullParameter(v00, "a");
        A.checkNotNullParameter(v01, "b");
        return DescriptorEquivalenceForOverrides.areTypeParametersEquivalent$default(this, v00, v01, z, null, 8, null);
    }

    public final boolean areTypeParametersEquivalent(v0 v00, v0 v01, boolean z, p p0) {
        A.checkNotNullParameter(v00, "a");
        A.checkNotNullParameter(v01, "b");
        A.checkNotNullParameter(p0, "equivalentCallables");
        if(A.areEqual(v00, v01)) {
            return true;
        }
        if(A.areEqual(v00.getContainingDeclaration(), v01.getContainingDeclaration())) {
            return false;
        }
        return this.a(v00, v01, p0, z) ? v00.getIndex() == v01.getIndex() : false;
    }

    public static boolean areTypeParametersEquivalent$default(DescriptorEquivalenceForOverrides descriptorEquivalenceForOverrides0, v0 v00, v0 v01, boolean z, p p0, int v, Object object0) {
        if((v & 8) != 0) {
            p0 = kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides.areTypeParametersEquivalent.1.INSTANCE;
        }
        return descriptorEquivalenceForOverrides0.areTypeParametersEquivalent(v00, v01, z, p0);

        final class kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides.areTypeParametersEquivalent.1 extends Lambda implements p {
            public static final kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides.areTypeParametersEquivalent.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides.areTypeParametersEquivalent.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides.areTypeParametersEquivalent.1();
            }

            public kotlin.reflect.jvm.internal.impl.resolve.DescriptorEquivalenceForOverrides.areTypeParametersEquivalent.1() {
                super(2);
            }

            public final Boolean invoke(m m0, m m1) {
                return false;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((m)object0), ((m)object1));
            }
        }

    }

    public static o0 b(b b0) {
        while(b0 instanceof c && ((c)b0).getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            Collection collection0 = ((c)b0).getOverriddenDescriptors();
            A.checkNotNullExpressionValue(collection0, "overriddenDescriptors");
            b0 = (c)s0.singleOrNull(collection0);
            if(b0 == null) {
                return null;
            }
            if(false) {
                break;
            }
        }
        return b0.getSource();
    }
}

