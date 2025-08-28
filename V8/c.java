package v8;

import java.util.Collection;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.K;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.a;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.b0;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;

public final class c extends b0 {
    public c(f f0) {
        A.checkNotNullParameter(f0, "containingDeclaration");
        i i0 = i.special(ErrorEntity.ERROR_FUNCTION.getDebugText());
        super(f0, null, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), i0, CallableMemberDescriptor.Kind.DECLARATION, o0.NO_SOURCE);
        this.initialize(null, null, h0.emptyList(), h0.emptyList(), h0.emptyList(), v8.i.createErrorType(ErrorTypeKind.RETURN_TYPE_FOR_FUNCTION, new String[0]), Modality.OPEN, F.PUBLIC);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.b0
    public L copy(m m0, Modality modality0, G g0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, boolean z) {
        return this.copy(m0, modality0, g0, callableMemberDescriptor$Kind0, z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.b0
    public kotlin.reflect.jvm.internal.impl.descriptors.c copy(m m0, Modality modality0, G g0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, boolean z) {
        return this.copy(m0, modality0, g0, callableMemberDescriptor$Kind0, z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.b0
    public m0 copy(m m0, Modality modality0, G g0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, boolean z) {
        A.checkNotNullParameter(m0, "newOwner");
        A.checkNotNullParameter(modality0, "modality");
        A.checkNotNullParameter(g0, "visibility");
        A.checkNotNullParameter(callableMemberDescriptor$Kind0, "kind");
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.b0
    public final kotlin.reflect.jvm.internal.impl.descriptors.impl.F createSubstitutedCopy(m m0, L l0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, i i0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i1, o0 o00) {
        A.checkNotNullParameter(m0, "newOwner");
        A.checkNotNullParameter(callableMemberDescriptor$Kind0, "kind");
        A.checkNotNullParameter(i1, "annotations");
        A.checkNotNullParameter(o00, "source");
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.m0
    public Object getUserData(a a0) {
        A.checkNotNullParameter(a0, "key");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.m0
    public boolean isSuspend() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.b0
    public K newCopyBuilder() {
        return new b(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.m0
    public void setOverriddenDescriptors(Collection collection0) {
        A.checkNotNullParameter(collection0, "overriddenDescriptors");
    }
}

