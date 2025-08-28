package kotlin.reflect.jvm.internal.impl.renderer;

import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.d0;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.g0;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.i0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.V;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.descriptors.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.l;
import kotlin.reflect.jvm.internal.impl.descriptors.o;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;

public final class k implements o {
    public final DescriptorRendererImpl a;

    public k(DescriptorRendererImpl descriptorRendererImpl0) {
        this.a = descriptorRendererImpl0;
        super();
    }

    public final void a(g0 g00, StringBuilder stringBuilder0, String s) {
        DescriptorRendererImpl descriptorRendererImpl0 = this.a;
        switch(j.$EnumSwitchMapping$0[descriptorRendererImpl0.getPropertyAccessorRenderingPolicy().ordinal()]) {
            case 1: {
                DescriptorRendererImpl.access$renderAccessorModifiers(descriptorRendererImpl0, g00, stringBuilder0);
                stringBuilder0.append(s + " for ");
                h0 h00 = ((V)g00).getCorrespondingProperty();
                A.checkNotNullExpressionValue(h00, "descriptor.correspondingProperty");
                DescriptorRendererImpl.access$renderProperty(descriptorRendererImpl0, h00, stringBuilder0);
                return;
            }
            case 2: {
                this.visitFunctionDescriptor(g00, stringBuilder0);
            }
        }
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.o
    public Object visitClassDescriptor(f f0, Object object0) {
        this.visitClassDescriptor(f0, ((StringBuilder)object0));
        return L.INSTANCE;
    }

    public void visitClassDescriptor(f f0, StringBuilder stringBuilder0) {
        A.checkNotNullParameter(f0, "descriptor");
        A.checkNotNullParameter(stringBuilder0, "builder");
        DescriptorRendererImpl.access$renderClass(this.a, f0, stringBuilder0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.o
    public Object visitConstructorDescriptor(l l0, Object object0) {
        this.visitConstructorDescriptor(l0, ((StringBuilder)object0));
        return L.INSTANCE;
    }

    public void visitConstructorDescriptor(l l0, StringBuilder stringBuilder0) {
        A.checkNotNullParameter(l0, "constructorDescriptor");
        A.checkNotNullParameter(stringBuilder0, "builder");
        DescriptorRendererImpl.access$renderConstructor(this.a, l0, stringBuilder0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.o
    public Object visitFunctionDescriptor(kotlin.reflect.jvm.internal.impl.descriptors.L l0, Object object0) {
        this.visitFunctionDescriptor(l0, ((StringBuilder)object0));
        return L.INSTANCE;
    }

    public void visitFunctionDescriptor(kotlin.reflect.jvm.internal.impl.descriptors.L l0, StringBuilder stringBuilder0) {
        A.checkNotNullParameter(l0, "descriptor");
        A.checkNotNullParameter(stringBuilder0, "builder");
        DescriptorRendererImpl.access$renderFunction(this.a, l0, stringBuilder0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.o
    public Object visitModuleDeclaration(U u0, Object object0) {
        this.visitModuleDeclaration(u0, ((StringBuilder)object0));
        return L.INSTANCE;
    }

    public void visitModuleDeclaration(U u0, StringBuilder stringBuilder0) {
        A.checkNotNullParameter(u0, "descriptor");
        A.checkNotNullParameter(stringBuilder0, "builder");
        this.a.o(u0, stringBuilder0, true);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.o
    public Object visitPackageFragmentDescriptor(Z z0, Object object0) {
        this.visitPackageFragmentDescriptor(z0, ((StringBuilder)object0));
        return L.INSTANCE;
    }

    public void visitPackageFragmentDescriptor(Z z0, StringBuilder stringBuilder0) {
        A.checkNotNullParameter(z0, "descriptor");
        A.checkNotNullParameter(stringBuilder0, "builder");
        DescriptorRendererImpl.access$renderPackageFragment(this.a, z0, stringBuilder0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.o
    public Object visitPackageViewDescriptor(d0 d00, Object object0) {
        this.visitPackageViewDescriptor(d00, ((StringBuilder)object0));
        return L.INSTANCE;
    }

    public void visitPackageViewDescriptor(d0 d00, StringBuilder stringBuilder0) {
        A.checkNotNullParameter(d00, "descriptor");
        A.checkNotNullParameter(stringBuilder0, "builder");
        DescriptorRendererImpl.access$renderPackageView(this.a, d00, stringBuilder0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.o
    public Object visitPropertyDescriptor(h0 h00, Object object0) {
        this.visitPropertyDescriptor(h00, ((StringBuilder)object0));
        return L.INSTANCE;
    }

    public void visitPropertyDescriptor(h0 h00, StringBuilder stringBuilder0) {
        A.checkNotNullParameter(h00, "descriptor");
        A.checkNotNullParameter(stringBuilder0, "builder");
        DescriptorRendererImpl.access$renderProperty(this.a, h00, stringBuilder0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.o
    public Object visitPropertyGetterDescriptor(i0 i00, Object object0) {
        this.visitPropertyGetterDescriptor(i00, ((StringBuilder)object0));
        return L.INSTANCE;
    }

    public void visitPropertyGetterDescriptor(i0 i00, StringBuilder stringBuilder0) {
        A.checkNotNullParameter(i00, "descriptor");
        A.checkNotNullParameter(stringBuilder0, "builder");
        this.a(i00, stringBuilder0, "getter");
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.o
    public Object visitPropertySetterDescriptor(j0 j00, Object object0) {
        this.visitPropertySetterDescriptor(j00, ((StringBuilder)object0));
        return L.INSTANCE;
    }

    public void visitPropertySetterDescriptor(j0 j00, StringBuilder stringBuilder0) {
        A.checkNotNullParameter(j00, "descriptor");
        A.checkNotNullParameter(stringBuilder0, "builder");
        this.a(j00, stringBuilder0, "setter");
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.o
    public Object visitReceiverParameterDescriptor(k0 k00, Object object0) {
        this.visitReceiverParameterDescriptor(k00, ((StringBuilder)object0));
        return L.INSTANCE;
    }

    public void visitReceiverParameterDescriptor(k0 k00, StringBuilder stringBuilder0) {
        A.checkNotNullParameter(k00, "descriptor");
        A.checkNotNullParameter(stringBuilder0, "builder");
        stringBuilder0.append(((r)k00).getName());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.o
    public Object visitTypeAliasDescriptor(u0 u00, Object object0) {
        this.visitTypeAliasDescriptor(u00, ((StringBuilder)object0));
        return L.INSTANCE;
    }

    public void visitTypeAliasDescriptor(u0 u00, StringBuilder stringBuilder0) {
        A.checkNotNullParameter(u00, "descriptor");
        A.checkNotNullParameter(stringBuilder0, "builder");
        DescriptorRendererImpl.access$renderTypeAlias(this.a, u00, stringBuilder0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.o
    public Object visitTypeParameterDescriptor(v0 v00, Object object0) {
        this.visitTypeParameterDescriptor(v00, ((StringBuilder)object0));
        return L.INSTANCE;
    }

    public void visitTypeParameterDescriptor(v0 v00, StringBuilder stringBuilder0) {
        A.checkNotNullParameter(v00, "descriptor");
        A.checkNotNullParameter(stringBuilder0, "builder");
        this.a.x(v00, stringBuilder0, true);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.o
    public Object visitValueParameterDescriptor(z0 z00, Object object0) {
        this.visitValueParameterDescriptor(z00, ((StringBuilder)object0));
        return L.INSTANCE;
    }

    public void visitValueParameterDescriptor(z0 z00, StringBuilder stringBuilder0) {
        A.checkNotNullParameter(z00, "descriptor");
        A.checkNotNullParameter(stringBuilder0, "builder");
        this.a.B(z00, true, stringBuilder0, true);
    }
}

