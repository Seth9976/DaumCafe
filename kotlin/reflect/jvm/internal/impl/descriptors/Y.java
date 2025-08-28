package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.reflect.jvm.internal.impl.types.A;
import kotlin.reflect.jvm.internal.impl.types.L;
import t8.h;

public final class y extends r {
    public static void a(int v) {
        Object[] arr_object = new Object[3];
        switch(v) {
            case 1: {
                arr_object[0] = "from";
                break;
            }
            case 2: {
                arr_object[0] = "whatDeclaration";
                break;
            }
            case 3: {
                arr_object[0] = "fromClass";
                break;
            }
            default: {
                arr_object[0] = "what";
            }
        }
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3";
        arr_object[2] = v == 2 || v == 3 ? "doesReceiverFitForProtectedVisibility" : "isVisible";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.G
    public boolean isVisible(h h0, q q0, m m0, boolean z) {
        if(q0 != null) {
            if(m0 != null) {
                Class class0 = f.class;
                f f0 = (f)kotlin.reflect.jvm.internal.impl.resolve.f.getParentOfType(q0, class0);
                f f1 = (f)kotlin.reflect.jvm.internal.impl.resolve.f.getParentOfType(m0, class0, false);
                if(f1 == null) {
                    return false;
                }
                if(f0 != null && kotlin.reflect.jvm.internal.impl.resolve.f.isCompanionObject(f0)) {
                    f f2 = (f)kotlin.reflect.jvm.internal.impl.resolve.f.getParentOfType(f0, class0);
                    if(f2 != null && kotlin.reflect.jvm.internal.impl.resolve.f.isSubclass(f1, f2)) {
                        return true;
                    }
                }
                q q1 = kotlin.reflect.jvm.internal.impl.resolve.f.unwrapFakeOverrideToAnyDeclaration(q0);
                f f3 = (f)kotlin.reflect.jvm.internal.impl.resolve.f.getParentOfType(q1, class0);
                if(f3 == null) {
                    return false;
                }
                if(kotlin.reflect.jvm.internal.impl.resolve.f.isSubclass(f1, f3)) {
                    if(q1 == null) {
                        y.a(2);
                        throw null;
                    }
                    if(h0 != F.FALSE_IF_PROTECTED) {
                        if(!(q1 instanceof c) || q1 instanceof l || h0 == F.ALWAYS_SUITABLE_RECEIVER) {
                            return true;
                        }
                        if(h0 != F.a && h0 != null) {
                            L l0 = h0.getType();
                            return !kotlin.reflect.jvm.internal.impl.resolve.f.isSubtypeOfClass(l0, f1) && !A.isDynamic(l0) ? this.isVisible(h0, q0, f1.getContainingDeclaration(), z) : true;
                        }
                    }
                }
                return this.isVisible(h0, q0, f1.getContainingDeclaration(), z);
            }
            y.a(1);
            throw null;
        }
        y.a(0);
        throw null;
    }
}

