package v8;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.B0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.J;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.a;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.i0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.X;
import kotlin.reflect.jvm.internal.impl.descriptors.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.n;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.o;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.O0;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorEntity;

public final class e implements h0 {
    public final X b;

    public e() {
        super();
        i i0 = i.special(ErrorEntity.ERROR_PROPERTY.getDebugText());
        X x0 = X.create(v8.i.INSTANCE.getErrorClass(), kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), Modality.OPEN, F.PUBLIC, true, i0, CallableMemberDescriptor.Kind.DECLARATION, o0.NO_SOURCE, false, false, false, false, false, false);
        x0.setType(v8.i.INSTANCE.getErrorPropertyType(), kotlin.collections.h0.emptyList(), null, null, kotlin.collections.h0.emptyList());
        this.b = x0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public Object accept(o o0, Object object0) {
        return this.b.accept(o0, object0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public c copy(m m0, Modality modality0, G g0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, boolean z) {
        return this.b.copy(m0, modality0, g0, callableMemberDescriptor$Kind0, z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public List getAccessors() {
        return this.b.getAccessors();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public kotlin.reflect.jvm.internal.impl.descriptors.annotations.i getAnnotations() {
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0 = this.b.getAnnotations();
        A.checkNotNullExpressionValue(i0, "<get-annotations>(...)");
        return i0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public J getBackingField() {
        return this.b.getBackingField();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public g getCompileTimeInitializer() {
        return this.b.getCompileTimeInitializer();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public m getContainingDeclaration() {
        return this.b.getContainingDeclaration();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public List getContextReceiverParameters() {
        return this.b.getContextReceiverParameters();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public J getDelegateField() {
        return this.b.getDelegateField();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public k0 getDispatchReceiverParameter() {
        return this.b.getDispatchReceiverParameter();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public k0 getExtensionReceiverParameter() {
        return this.b.getExtensionReceiverParameter();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public i0 getGetter() {
        return this.b.getGetter();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public CallableMemberDescriptor.Kind getKind() {
        return this.b.getKind();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public Modality getModality() {
        return this.b.getModality();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public i getName() {
        return this.b.getName();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public b getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public c getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public h0 getOriginal() {
        return this.b.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public m getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public Collection getOverriddenDescriptors() {
        return this.b.getOverriddenDescriptors();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public L getReturnType() {
        return this.b.getReturnType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public j0 getSetter() {
        return this.b.getSetter();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public o0 getSource() {
        return this.b.getSource();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public L getType() {
        return this.b.getType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public List getTypeParameters() {
        return this.b.getTypeParameters();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public Object getUserData(a a0) {
        return this.b.getUserData(a0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public List getValueParameters() {
        return this.b.getValueParameters();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public G getVisibility() {
        return this.b.getVisibility();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public boolean hasSynthesizedParameterNames() {
        return this.b.hasSynthesizedParameterNames();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public boolean isActual() {
        return this.b.isActual();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public boolean isConst() {
        return this.b.isConst();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public boolean isDelegated() {
        return this.b.isDelegated();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public boolean isExpect() {
        return this.b.isExpect();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public boolean isExternal() {
        return this.b.isExternal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public boolean isLateInit() {
        return this.b.isLateInit();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public boolean isVar() {
        return this.b.isVar();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public void setOverriddenDescriptors(Collection collection0) {
        A.checkNotNullParameter(collection0, "overriddenDescriptors");
        this.b.setOverriddenDescriptors(collection0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public B0 substitute(O0 o00) {
        return this.substitute(o00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public h0 substitute(O0 o00) {
        A.checkNotNullParameter(o00, "substitutor");
        return this.b.substitute(o00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h0
    public n substitute(O0 o00) {
        return this.substitute(o00);
    }
}

