package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.load.kotlin.Z;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Contract;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition.Result;
import kotlin.reflect.jvm.internal.impl.resolve.g;

public final class w implements g {
    public static final v Companion;

    static {
        w.Companion = new v(null);
    }

    public w() {
        super();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.g
    public ExternalOverridabilityCondition.Contract getContract() {
        return ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.g
    public ExternalOverridabilityCondition.Result isOverridable(b b0, b b1, f f0) {
        A.checkNotNullParameter(b0, "superDescriptor");
        A.checkNotNullParameter(b1, "subDescriptor");
        if(b0 instanceof c && b1 instanceof L && !n.isBuiltIn(b1)) {
            i i0 = ((r)(((L)b1))).getName();
            A.checkNotNullExpressionValue(i0, "subDescriptor.name");
            if(BuiltinMethodsWithSpecialGenericSignature.INSTANCE.getSameAsBuiltinMethodWithErasedValueParameters(i0)) {
            label_9:
                c c0 = SpecialBuiltinMembers.getOverriddenSpecialBuiltin(((c)b0));
                L l0 = b0 instanceof L ? ((L)b0) : null;
                if((l0 == null || ((L)b1).isHiddenToOvercomeSignatureClash() != l0.isHiddenToOvercomeSignatureClash()) && (c0 == null || !((L)b1).isHiddenToOvercomeSignatureClash())) {
                    return ExternalOverridabilityCondition.Result.INCOMPATIBLE;
                }
                if(f0 instanceof kotlin.reflect.jvm.internal.impl.load.java.descriptors.c && ((L)b1).getInitialSignatureDescriptor() == null && c0 != null && !SpecialBuiltinMembers.hasRealKotlinSuperClassWithOverrideOf(f0, c0)) {
                    if(!(c0 instanceof L) || !(b0 instanceof L) || BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava(((L)c0)) == null) {
                        return ExternalOverridabilityCondition.Result.INCOMPATIBLE;
                    }
                    String s = Z.computeJvmDescriptor$default(((L)b1), false, false, 2, null);
                    L l1 = ((L)b0).getOriginal();
                    A.checkNotNullExpressionValue(l1, "superDescriptor.original");
                    if(!A.areEqual(s, Z.computeJvmDescriptor$default(l1, false, false, 2, null))) {
                        return ExternalOverridabilityCondition.Result.INCOMPATIBLE;
                    }
                }
            }
            else {
                i i1 = ((r)(((L)b1))).getName();
                A.checkNotNullExpressionValue(i1, "subDescriptor.name");
                if(N.Companion.getSameAsRenamedInJvmBuiltin(i1)) {
                    goto label_9;
                }
            }
        }
        return w.Companion.doesJavaOverrideHaveIncompatibleValueParameterKinds(b0, b1) ? ExternalOverridabilityCondition.Result.INCOMPATIBLE : ExternalOverridabilityCondition.Result.UNKNOWN;
    }
}

