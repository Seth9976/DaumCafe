package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.impl.Q;
import kotlin.reflect.jvm.internal.impl.resolve.f;
import t8.h;

public final class w extends r {
    public static void a(int v) {
        Object[] arr_object = new Object[3];
        switch(v) {
            case 1: {
                arr_object[0] = "what";
                break;
            }
            case 2: {
                arr_object[0] = "from";
                break;
            }
            default: {
                arr_object[0] = "descriptor";
            }
        }
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1";
        arr_object[2] = v == 1 || v == 2 ? "isVisible" : "hasContainingSourceFile";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.G
    public boolean isVisible(h h0, q q0, m m0, boolean z) {
        if(q0 != null) {
            if(m0 != null) {
                if(f.isTopLevelDeclaration(q0)) {
                    if(m0 == null) {
                        w.a(0);
                        throw null;
                    }
                    else if(f.getContainingSourceFile(m0) != q0.NO_SOURCE_FILE) {
                        return F.inSameFile(q0, m0);
                    }
                }
                if(q0 instanceof l) {
                    i i0 = ((l)q0).getContainingDeclaration();
                    if(z && f.isSealedClass(i0) && f.isTopLevelDeclaration(i0) && m0 instanceof l && f.isTopLevelDeclaration(m0.getContainingDeclaration()) && F.inSameFile(q0, m0)) {
                        return true;
                    }
                }
                while(q0 != null) {
                    q0 = q0.getContainingDeclaration();
                    if(q0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f && !f.isCompanionObject(q0) || q0 instanceof Z) {
                        break;
                    }
                }
                if(q0 == null) {
                    return false;
                }
                while(m0 != null) {
                    if(q0 == m0) {
                        return true;
                    }
                    if(m0 instanceof Z) {
                        return q0 instanceof Z && ((Q)(((Z)q0))).getFqName().equals(((Q)(((Z)m0))).getFqName()) && f.areInSameModule(m0, q0);
                    }
                    m0 = m0.getContainingDeclaration();
                }
                return false;
            }
            w.a(2);
            throw null;
        }
        w.a(1);
        throw null;
    }
}

