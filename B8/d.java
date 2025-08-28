package b8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.builtins.s;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.types.G0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.b;
import kotlin.reflect.jvm.internal.impl.types.m0;

public final class d extends b {
    public final e c;

    public d(e e0) {
        this.c = e0;
        super(e.access$getStorageManager$p(e0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    public final Collection b() {
        List list0;
        e e0 = this.c;
        switch(c.$EnumSwitchMapping$0[e0.getFunctionKind().ordinal()]) {
            case 1: {
                list0 = f0.listOf(e.access$getFunctionClassId$cp());
                break;
            }
            case 2: {
                i i0 = FunctionClassKind.Function.numberedClassName(e0.getArity());
                list0 = h0.listOf(new kotlin.reflect.jvm.internal.impl.name.c[]{e.access$getKFunctionClassId$cp(), new kotlin.reflect.jvm.internal.impl.name.c(s.BUILT_INS_PACKAGE_FQ_NAME, i0)});
                break;
            }
            case 3: {
                list0 = f0.listOf(e.access$getFunctionClassId$cp());
                break;
            }
            case 4: {
                i i1 = FunctionClassKind.SuspendFunction.numberedClassName(e0.getArity());
                list0 = h0.listOf(new kotlin.reflect.jvm.internal.impl.name.c[]{e.access$getKFunctionClassId$cp(), new kotlin.reflect.jvm.internal.impl.name.c(s.COROUTINES_PACKAGE_FQ_NAME, i1)});
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        U u0 = ((Q)e.access$getContainingDeclaration$p(e0)).getContainingDeclaration();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            kotlin.reflect.jvm.internal.impl.name.c c0 = (kotlin.reflect.jvm.internal.impl.name.c)object0;
            f f0 = FindClassInModuleKt.findClassAcrossModuleDependencies(u0, c0);
            if(f0 == null) {
                throw new IllegalStateException(("Built-in class " + c0 + " not found").toString());
            }
            Iterable iterable0 = s0.takeLast(this.getParameters(), f0.getTypeConstructor().getParameters().size());
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
            for(Object object1: iterable0) {
                arrayList1.add(new G0(((v0)object1).getDefaultType()));
            }
            arrayList0.add(KotlinTypeFactory.simpleNotNullType(m0.Companion.getEmpty(), f0, arrayList1));
        }
        return s0.toList(arrayList0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    public final t0 e() {
        return kotlin.reflect.jvm.internal.impl.descriptors.s0.INSTANCE;
    }

    public e getDeclarationDescriptor() {
        return this.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.b
    public f getDeclarationDescriptor() {
        return this.getDeclarationDescriptor();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.b
    public h getDeclarationDescriptor() {
        return this.getDeclarationDescriptor();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.b
    public List getParameters() {
        return e.access$getParameters$p(this.c);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.b
    public boolean isDenotable() {
        return true;
    }

    @Override
    public String toString() {
        return this.getDeclarationDescriptor().toString();
    }
}

