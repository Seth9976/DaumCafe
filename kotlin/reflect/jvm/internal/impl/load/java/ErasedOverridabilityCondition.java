package kotlin.reflect.jvm.internal.impl.load.java;

import U7.l;
import java.util.List;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.F;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.h;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Contract;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Result;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil.OverrideCompatibilityInfo.Result;
import kotlin.reflect.jvm.internal.impl.resolve.g;
import kotlin.reflect.jvm.internal.impl.resolve.t;
import kotlin.reflect.jvm.internal.impl.resolve.u;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.sequences.SequencesKt___SequencesKt;

public final class ErasedOverridabilityCondition implements g {
    public ErasedOverridabilityCondition() {
        super();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.g
    public ExternalOverridabilityCondition.Contract getContract() {
        return ExternalOverridabilityCondition.Contract.SUCCESS_ONLY;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.g
    public ExternalOverridabilityCondition.Result isOverridable(b b0, b b1, f f0) {
        A.checkNotNullParameter(b0, "superDescriptor");
        A.checkNotNullParameter(b1, "subDescriptor");
        if(b1 instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.f) {
            List list0 = ((kotlin.reflect.jvm.internal.impl.load.java.descriptors.f)b1).getTypeParameters();
            A.checkNotNullExpressionValue(list0, "subDescriptor.typeParameters");
            if(list0.isEmpty()) {
                t t0 = u.getBasicOverridabilityProblem(b0, b1);
                if((t0 == null ? null : t0.getResult()) != null) {
                    return ExternalOverridabilityCondition.Result.UNKNOWN;
                }
                List list1 = ((kotlin.reflect.jvm.internal.impl.load.java.descriptors.f)b1).getValueParameters();
                A.checkNotNullExpressionValue(list1, "subDescriptor.valueParameters");
                kotlin.sequences.t t1 = SequencesKt___SequencesKt.map(s0.asSequence(list1), kotlin.reflect.jvm.internal.impl.load.java.ErasedOverridabilityCondition.isOverridable.signatureTypes.1.INSTANCE);
                L l0 = ((kotlin.reflect.jvm.internal.impl.load.java.descriptors.f)b1).getReturnType();
                A.checkNotNull(l0);
                kotlin.sequences.t t2 = SequencesKt___SequencesKt.plus(t1, l0);
                k0 k00 = ((kotlin.reflect.jvm.internal.impl.load.java.descriptors.f)b1).getExtensionReceiverParameter();
                for(Object object0: SequencesKt___SequencesKt.plus(t2, h0.listOfNotNull((k00 == null ? null : ((kotlin.reflect.jvm.internal.impl.descriptors.impl.g)k00).getType())))) {
                    if(!((L)object0).getArguments().isEmpty() && !(((L)object0).unwrap() instanceof RawTypeImpl)) {
                        return ExternalOverridabilityCondition.Result.UNKNOWN;
                    }
                    if(false) {
                        break;
                    }
                }
                b b2 = (b)b0.substitute(new h(null, 1, null).buildSubstitutor());
                if(b2 == null) {
                    return ExternalOverridabilityCondition.Result.UNKNOWN;
                }
                if(b2 instanceof m0) {
                    List list2 = ((F)(((m0)b2))).getTypeParameters();
                    A.checkNotNullExpressionValue(list2, "erasedSuper.typeParameters");
                    if(!list2.isEmpty()) {
                        b2 = ((m0)b2).newCopyBuilder().setTypeParameters(h0.emptyList()).build();
                        A.checkNotNull(b2);
                    }
                }
                OverridingUtil.OverrideCompatibilityInfo.Result overridingUtil$OverrideCompatibilityInfo$Result0 = u.DEFAULT.isOverridableByWithoutExternalConditions(b2, b1, false).getResult();
                A.checkNotNullExpressionValue(overridingUtil$OverrideCompatibilityInfo$Result0, "DEFAULT.isOverridableByW…Descriptor, false).result");
                return i.$EnumSwitchMapping$0[overridingUtil$OverrideCompatibilityInfo$Result0.ordinal()] == 1 ? ExternalOverridabilityCondition.Result.OVERRIDABLE : ExternalOverridabilityCondition.Result.UNKNOWN;
            }
        }
        return ExternalOverridabilityCondition.Result.UNKNOWN;

        final class kotlin.reflect.jvm.internal.impl.load.java.ErasedOverridabilityCondition.isOverridable.signatureTypes.1 extends Lambda implements l {
            public static final kotlin.reflect.jvm.internal.impl.load.java.ErasedOverridabilityCondition.isOverridable.signatureTypes.1 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.load.java.ErasedOverridabilityCondition.isOverridable.signatureTypes.1.INSTANCE = new kotlin.reflect.jvm.internal.impl.load.java.ErasedOverridabilityCondition.isOverridable.signatureTypes.1();
            }

            public kotlin.reflect.jvm.internal.impl.load.java.ErasedOverridabilityCondition.isOverridable.signatureTypes.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((z0)object0));
            }

            public final L invoke(z0 z00) {
                return ((j0)z00).getType();
            }
        }

    }
}

