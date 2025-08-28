package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import U7.l;
import com.google.common.base.z;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.g;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.M;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.g0;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.LazyPackageViewDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.V;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.i0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.w0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.f;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.checker.j;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.sequences.t;

public abstract class DescriptorUtilsKt {
    public static final int a;

    static {
        A.checkNotNullExpressionValue(i.identifier("value"), "identifier(\"value\")");
    }

    public static final boolean declaresOrInheritsDefaultValue(z0 z00) {
        A.checkNotNullParameter(z00, "<this>");
        Boolean boolean0 = kotlin.reflect.jvm.internal.impl.utils.i.ifAny(f0.listOf(z00), a.INSTANCE, kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt.declaresOrInheritsDefaultValue.2.INSTANCE);
        A.checkNotNullExpressionValue(boolean0, "ifAny(\n        listOf(th…eclaresDefaultValue\n    )");
        return boolean0.booleanValue();

        final class kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt.declaresOrInheritsDefaultValue.2 extends FunctionReference implements l {
            public static final kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt.declaresOrInheritsDefaultValue.2 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt.declaresOrInheritsDefaultValue.2.INSTANCE = new kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt.declaresOrInheritsDefaultValue.2();
            }

            public kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt.declaresOrInheritsDefaultValue.2() {
                super(1);
            }

            @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
            public final String getName() {
                return "declaresDefaultValue";
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final g getOwner() {
                return G.getOrCreateKotlinClass(z0.class);
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final String getSignature() {
                return "declaresDefaultValue()Z";
            }

            public final Boolean invoke(z0 z00) {
                A.checkNotNullParameter(z00, "p0");
                return Boolean.valueOf(((i0)z00).declaresDefaultValue());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((z0)object0));
            }
        }

    }

    public static final c firstOverridden(c c0, boolean z, l l0) {
        A.checkNotNullParameter(c0, "<this>");
        A.checkNotNullParameter(l0, "predicate");
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        return (c)kotlin.reflect.jvm.internal.impl.utils.i.dfs(f0.listOf(c0), new b(z), new kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.c(l0, ref$ObjectRef0));
    }

    public static c firstOverridden$default(c c0, boolean z, l l0, int v, Object object0) {
        if((v & 1) != 0) {
            z = false;
        }
        return DescriptorUtilsKt.firstOverridden(c0, z, l0);
    }

    public static final d fqNameOrNull(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        f f0 = DescriptorUtilsKt.getFqNameUnsafe(m0);
        if(!f0.isSafe()) {
            f0 = null;
        }
        return f0 == null ? null : f0.toSafe();
    }

    public static final kotlin.reflect.jvm.internal.impl.descriptors.f getAnnotationClass(kotlin.reflect.jvm.internal.impl.descriptors.annotations.d d0) {
        A.checkNotNullParameter(d0, "<this>");
        h h0 = d0.getType().getConstructor().getDeclarationDescriptor();
        return h0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f ? ((kotlin.reflect.jvm.internal.impl.descriptors.f)h0) : null;
    }

    public static final n getBuiltIns(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        return DescriptorUtilsKt.getModule(m0).getBuiltIns();
    }

    public static final kotlin.reflect.jvm.internal.impl.name.c getClassId(h h0) {
        if(h0 != null) {
            m m0 = h0.getContainingDeclaration();
            if(m0 != null) {
                if(m0 instanceof Z) {
                    return new kotlin.reflect.jvm.internal.impl.name.c(((Q)(((Z)m0))).getFqName(), h0.getName());
                }
                if(m0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.i) {
                    kotlin.reflect.jvm.internal.impl.name.c c0 = DescriptorUtilsKt.getClassId(((h)m0));
                    return c0 == null ? null : c0.createNestedClassId(h0.getName());
                }
            }
        }
        return null;
    }

    public static final d getFqNameSafe(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        d d0 = kotlin.reflect.jvm.internal.impl.resolve.f.getFqNameSafe(m0);
        A.checkNotNullExpressionValue(d0, "getFqNameSafe(this)");
        return d0;
    }

    public static final f getFqNameUnsafe(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        f f0 = kotlin.reflect.jvm.internal.impl.resolve.f.getFqName(m0);
        A.checkNotNullExpressionValue(f0, "getFqName(this)");
        return f0;
    }

    public static final M getInlineClassRepresentation(kotlin.reflect.jvm.internal.impl.descriptors.f f0) {
        w0 w00 = f0 == null ? null : f0.getValueClassRepresentation();
        return w00 instanceof M ? ((M)w00) : null;
    }

    public static final k getKotlinTypeRefiner(U u0) {
        A.checkNotNullParameter(u0, "<this>");
        z.y(u0.getCapability(kotlin.reflect.jvm.internal.impl.types.checker.l.getREFINER_CAPABILITY()));
        return j.INSTANCE;
    }

    public static final U getModule(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        U u0 = kotlin.reflect.jvm.internal.impl.resolve.f.getContainingModule(m0);
        A.checkNotNullExpressionValue(u0, "getContainingModule(this)");
        return u0;
    }

    public static final t getParents(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        return SequencesKt___SequencesKt.drop(DescriptorUtilsKt.getParentsWithSelf(m0), 1);
    }

    public static final t getParentsWithSelf(m m0) {
        A.checkNotNullParameter(m0, "<this>");
        return SequencesKt__SequencesKt.generateSequence(m0, kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt.parentsWithSelf.1.INSTANCE);

        final class kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt.parentsWithSelf.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt.parentsWithSelf.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt.parentsWithSelf.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt.parentsWithSelf.1();
            }

            public kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt.parentsWithSelf.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((m)object0));
            }

            public final m invoke(m m0) {
                A.checkNotNullParameter(m0, "it");
                return m0.getContainingDeclaration();
            }
        }

    }

    public static final c getPropertyIfAccessor(c c0) {
        A.checkNotNullParameter(c0, "<this>");
        if(c0 instanceof g0) {
            c0 = ((V)(((g0)c0))).getCorrespondingProperty();
            A.checkNotNullExpressionValue(c0, "correspondingProperty");
        }
        return c0;
    }

    public static final kotlin.reflect.jvm.internal.impl.descriptors.f getSuperClassNotAny(kotlin.reflect.jvm.internal.impl.descriptors.f f0) {
        A.checkNotNullParameter(f0, "<this>");
        for(Object object0: f0.getDefaultType().getConstructor().getSupertypes()) {
            L l0 = (L)object0;
            if(!n.isAnyOrNullableAny(l0)) {
                h h0 = l0.getConstructor().getDeclarationDescriptor();
                if(kotlin.reflect.jvm.internal.impl.resolve.f.isClassOrEnumClass(h0)) {
                    A.checkNotNull(h0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    return (kotlin.reflect.jvm.internal.impl.descriptors.f)h0;
                }
                if(false) {
                    break;
                }
            }
        }
        return null;
    }

    public static final boolean isTypeRefinementEnabled(U u0) {
        A.checkNotNullParameter(u0, "<this>");
        z.y(u0.getCapability(kotlin.reflect.jvm.internal.impl.types.checker.l.getREFINER_CAPABILITY()));
        return false;
    }

    public static final kotlin.reflect.jvm.internal.impl.descriptors.f resolveTopLevelClass(U u0, d d0, g8.b b0) {
        A.checkNotNullParameter(u0, "<this>");
        A.checkNotNullParameter(d0, "topLevelClassFqName");
        A.checkNotNullParameter(b0, "location");
        d0.isRoot();
        d d1 = d0.parent();
        A.checkNotNullExpressionValue(d1, "topLevelClassFqName.parent()");
        o o0 = ((LazyPackageViewDescriptorImpl)u0.getPackage(d1)).getMemberScope();
        i i0 = d0.shortName();
        A.checkNotNullExpressionValue(i0, "topLevelClassFqName.shortName()");
        h h0 = o0.getContributedClassifier(i0, b0);
        return h0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f ? ((kotlin.reflect.jvm.internal.impl.descriptors.f)h0) : null;
    }
}

