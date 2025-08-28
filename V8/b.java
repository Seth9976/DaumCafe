package v8;

import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.K;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.a;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.types.K0;

public final class b implements K {
    public final c a;

    public b(c c0) {
        super();
        this.a = c0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public L build() {
        return this.build();
    }

    public m0 build() {
        return this.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K putUserData(a a0, Object object0) {
        A.checkNotNullParameter(a0, "userDataKey");
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setAdditionalAnnotations(i i0) {
        A.checkNotNullParameter(i0, "additionalAnnotations");
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setCopyOverrides(boolean z) {
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setDispatchReceiverParameter(k0 k00) {
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setDropOriginalInContainingParts() {
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setExtensionReceiverParameter(k0 k00) {
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setHiddenForResolutionEverywhereBesideSupercalls() {
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setHiddenToOvercomeSignatureClash() {
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setKind(CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0) {
        A.checkNotNullParameter(callableMemberDescriptor$Kind0, "kind");
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setModality(Modality modality0) {
        A.checkNotNullParameter(modality0, "modality");
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setName(kotlin.reflect.jvm.internal.impl.name.i i0) {
        A.checkNotNullParameter(i0, "name");
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setOriginal(kotlin.reflect.jvm.internal.impl.descriptors.c c0) {
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setOwner(m m0) {
        A.checkNotNullParameter(m0, "owner");
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setPreserveSourceElement() {
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setReturnType(kotlin.reflect.jvm.internal.impl.types.L l0) {
        A.checkNotNullParameter(l0, "type");
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setSignatureChange() {
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setSubstitution(K0 k00) {
        A.checkNotNullParameter(k00, "substitution");
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setTypeParameters(List list0) {
        A.checkNotNullParameter(list0, "parameters");
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setValueParameters(List list0) {
        A.checkNotNullParameter(list0, "parameters");
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setVisibility(G g0) {
        A.checkNotNullParameter(g0, "visibility");
        return this;
    }
}

