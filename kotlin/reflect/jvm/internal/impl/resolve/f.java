package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.builtins.u;
import kotlin.reflect.jvm.internal.impl.descriptors.B0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.d0;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.LazyPackageViewDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Q;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.V;
import kotlin.reflect.jvm.internal.impl.descriptors.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.p;
import kotlin.reflect.jvm.internal.impl.descriptors.q0;
import kotlin.reflect.jvm.internal.impl.descriptors.q;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.name.k;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.reflect.jvm.internal.impl.types.x0;
import v8.i;

public abstract class f {
    public static final d JVM_NAME;

    static {
        f.JVM_NAME = new d("kotlin.jvm.JvmName");
    }

    public static void a(int v) {
        IllegalArgumentException illegalArgumentException0;
        int v1;
        String s;
        switch(v) {
            case 4: 
            case 7: 
            case 9: 
            case 10: 
            case 12: 
            case 22: 
            case 40: 
            case 42: 
            case 43: 
            case 0x2F: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 53: 
            case 60: 
            case 62: 
            case 0x3F: 
            case 65: 
            case 72: 
            case 76: 
            case 83: 
            case 84: 
            case 86: 
            case 89: 
            case 94: 
            case 0x60: {
                s = "@NotNull method %s.%s must not return null";
                break;
            }
            default: {
                s = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
            }
        }
        switch(v) {
            case 4: 
            case 7: 
            case 9: 
            case 10: 
            case 12: 
            case 22: 
            case 40: 
            case 42: 
            case 43: 
            case 0x2F: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 53: 
            case 60: 
            case 62: 
            case 0x3F: 
            case 65: 
            case 72: 
            case 76: 
            case 83: 
            case 84: 
            case 86: 
            case 89: 
            case 94: 
            case 0x60: {
                v1 = 2;
                break;
            }
            default: {
                v1 = 3;
            }
        }
        Object[] arr_object = new Object[v1];
        switch(v) {
            case 16: {
                arr_object[0] = "first";
                break;
            }
            case 17: {
                arr_object[0] = "second";
                break;
            }
            case 18: 
            case 19: {
                arr_object[0] = "aClass";
                break;
            }
            case 20: {
                arr_object[0] = "kotlinType";
                break;
            }
            case 25: {
                arr_object[0] = "declarationDescriptor";
                break;
            }
            case 26: 
            case 28: {
                arr_object[0] = "subClass";
                break;
            }
            case 0x1F: {
                arr_object[0] = "other";
                break;
            }
            case 27: 
            case 29: 
            case 33: {
                arr_object[0] = "superClass";
                break;
            }
            case 37: {
                arr_object[0] = "classKind";
                break;
            }
            case 46: {
                arr_object[0] = "typeConstructor";
                break;
            }
            case 55: {
                arr_object[0] = "innerClassName";
                break;
            }
            case 56: {
                arr_object[0] = "location";
                break;
            }
            case 66: {
                arr_object[0] = "variable";
                break;
            }
            case 30: 
            case 0x20: 
            case 45: 
            case 67: {
                arr_object[0] = "type";
                break;
            }
            case 71: {
                arr_object[0] = "f";
                break;
            }
            case 73: {
                arr_object[0] = "current";
                break;
            }
            case 74: {
                arr_object[0] = "result";
                break;
            }
            case 75: {
                arr_object[0] = "memberDescriptor";
                break;
            }
            case 38: 
            case 39: 
            case 41: 
            case 44: 
            case 0x30: 
            case 54: 
            case 68: 
            case 69: 
            case 70: 
            case 77: 
            case 78: {
                arr_object[0] = "classDescriptor";
                break;
            }
            case 0x4F: 
            case 80: 
            case 81: {
                arr_object[0] = "annotated";
                break;
            }
            case 85: 
            case 87: 
            case 90: 
            case 92: {
                arr_object[0] = "scope";
                break;
            }
            case 88: 
            case 91: 
            case 93: {
                arr_object[0] = "name";
                break;
            }
            case 4: 
            case 7: 
            case 9: 
            case 10: 
            case 12: 
            case 22: 
            case 40: 
            case 42: 
            case 43: 
            case 0x2F: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 53: 
            case 60: 
            case 62: 
            case 0x3F: 
            case 65: 
            case 72: 
            case 76: 
            case 83: 
            case 84: 
            case 86: 
            case 89: 
            case 94: 
            case 0x60: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            }
            case 1: 
            case 2: 
            case 3: 
            case 5: 
            case 6: 
            case 8: 
            case 11: 
            case 13: 
            case 14: 
            case 15: 
            case 21: 
            case 23: 
            case 24: 
            case 34: 
            case 35: 
            case 36: 
            case 57: 
            case 58: 
            case 59: 
            case 61: 
            case 0x40: 
            case 82: 
            case 0x5F: 
            case 97: {
                arr_object[0] = "descriptor";
                break;
            }
            default: {
                arr_object[0] = "containingDeclaration";
            }
        }
        switch(v) {
            case 4: {
                arr_object[1] = "getFqNameSafe";
                break;
            }
            case 7: {
                arr_object[1] = "getFqNameUnsafe";
                break;
            }
            case 9: 
            case 10: {
                arr_object[1] = "getFqNameFromTopLevelClass";
                break;
            }
            case 12: {
                arr_object[1] = "getClassIdForNonLocalClass";
                break;
            }
            case 22: {
                arr_object[1] = "getContainingModule";
                break;
            }
            case 40: {
                arr_object[1] = "getSuperclassDescriptors";
                break;
            }
            case 42: 
            case 43: {
                arr_object[1] = "getSuperClassType";
                break;
            }
            case 0x2F: {
                arr_object[1] = "getClassDescriptorForTypeConstructor";
                break;
            }
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 53: {
                arr_object[1] = "getDefaultConstructorVisibility";
                break;
            }
            case 60: {
                arr_object[1] = "unwrapFakeOverride";
                break;
            }
            case 62: 
            case 0x3F: {
                arr_object[1] = "unwrapSubstitutionOverride";
                break;
            }
            case 65: {
                arr_object[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            }
            case 72: {
                arr_object[1] = "getAllOverriddenDescriptors";
                break;
            }
            case 76: {
                arr_object[1] = "getAllOverriddenDeclarations";
                break;
            }
            case 83: 
            case 84: {
                arr_object[1] = "getContainingSourceFile";
                break;
            }
            case 86: {
                arr_object[1] = "getAllDescriptors";
                break;
            }
            case 89: {
                arr_object[1] = "getFunctionByName";
                break;
            }
            case 94: {
                arr_object[1] = "getPropertyByName";
                break;
            }
            case 0x60: {
                arr_object[1] = "getDirectMember";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
            }
        }
        switch(v) {
            case 1: {
                arr_object[2] = "isLocal";
                break;
            }
            case 2: {
                arr_object[2] = "getFqName";
                break;
            }
            case 3: {
                arr_object[2] = "getFqNameSafe";
                break;
            }
            case 5: {
                arr_object[2] = "getFqNameSafeIfPossible";
                break;
            }
            case 6: {
                arr_object[2] = "getFqNameUnsafe";
                break;
            }
            case 8: {
                arr_object[2] = "getFqNameFromTopLevelClass";
                break;
            }
            case 11: {
                arr_object[2] = "getClassIdForNonLocalClass";
                break;
            }
            case 13: {
                arr_object[2] = "isExtension";
                break;
            }
            case 14: {
                arr_object[2] = "isOverride";
                break;
            }
            case 15: {
                arr_object[2] = "isStaticDeclaration";
                break;
            }
            case 16: 
            case 17: {
                arr_object[2] = "areInSameModule";
                break;
            }
            case 18: 
            case 19: {
                arr_object[2] = "getParentOfType";
                break;
            }
            case 21: {
                arr_object[2] = "getContainingModule";
                break;
            }
            case 20: 
            case 23: {
                arr_object[2] = "getContainingModuleOrNull";
                break;
            }
            case 24: {
                arr_object[2] = "getContainingClass";
                break;
            }
            case 25: {
                arr_object[2] = "isAncestor";
                break;
            }
            case 26: 
            case 27: {
                arr_object[2] = "isDirectSubclass";
                break;
            }
            case 28: 
            case 29: {
                arr_object[2] = "isSubclass";
                break;
            }
            case 30: 
            case 0x1F: {
                arr_object[2] = "isSameClass";
                break;
            }
            case 0x20: 
            case 33: {
                arr_object[2] = "isSubtypeOfClass";
                break;
            }
            case 34: {
                arr_object[2] = "isAnonymousObject";
                break;
            }
            case 35: {
                arr_object[2] = "isAnonymousFunction";
                break;
            }
            case 36: {
                arr_object[2] = "isEnumEntry";
                break;
            }
            case 37: {
                arr_object[2] = "isKindOf";
                break;
            }
            case 38: {
                arr_object[2] = "hasAbstractMembers";
                break;
            }
            case 39: {
                arr_object[2] = "getSuperclassDescriptors";
                break;
            }
            case 41: {
                arr_object[2] = "getSuperClassType";
                break;
            }
            case 44: {
                arr_object[2] = "getSuperClassDescriptor";
                break;
            }
            case 45: {
                arr_object[2] = "getClassDescriptorForType";
                break;
            }
            case 46: {
                arr_object[2] = "getClassDescriptorForTypeConstructor";
                break;
            }
            case 0x30: {
                arr_object[2] = "getDefaultConstructorVisibility";
                break;
            }
            case 54: 
            case 55: 
            case 56: {
                arr_object[2] = "getInnerClassByName";
                break;
            }
            case 57: {
                arr_object[2] = "isStaticNestedClass";
                break;
            }
            case 58: {
                arr_object[2] = "isTopLevelOrInnerClass";
                break;
            }
            case 59: {
                arr_object[2] = "unwrapFakeOverride";
                break;
            }
            case 61: {
                arr_object[2] = "unwrapSubstitutionOverride";
                break;
            }
            case 0x40: {
                arr_object[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            }
            case 66: 
            case 67: {
                arr_object[2] = "shouldRecordInitializerForProperty";
                break;
            }
            case 68: {
                arr_object[2] = "classCanHaveAbstractFakeOverride";
                break;
            }
            case 69: {
                arr_object[2] = "classCanHaveAbstractDeclaration";
                break;
            }
            case 70: {
                arr_object[2] = "classCanHaveOpenMembers";
                break;
            }
            case 71: {
                arr_object[2] = "getAllOverriddenDescriptors";
                break;
            }
            case 73: 
            case 74: {
                arr_object[2] = "collectAllOverriddenDescriptors";
                break;
            }
            case 75: {
                arr_object[2] = "getAllOverriddenDeclarations";
                break;
            }
            case 77: {
                arr_object[2] = "isSingletonOrAnonymousObject";
                break;
            }
            case 78: {
                arr_object[2] = "canHaveDeclaredConstructors";
                break;
            }
            case 0x4F: {
                arr_object[2] = "getJvmName";
                break;
            }
            case 80: {
                arr_object[2] = "findJvmNameAnnotation";
                break;
            }
            case 81: {
                arr_object[2] = "hasJvmNameAnnotation";
                break;
            }
            case 82: {
                arr_object[2] = "getContainingSourceFile";
                break;
            }
            case 85: {
                arr_object[2] = "getAllDescriptors";
                break;
            }
            case 87: 
            case 88: {
                arr_object[2] = "getFunctionByName";
                break;
            }
            case 90: 
            case 91: {
                arr_object[2] = "getFunctionByNameOrNull";
                break;
            }
            case 92: 
            case 93: {
                arr_object[2] = "getPropertyByName";
                break;
            }
            case 0x5F: {
                arr_object[2] = "getDirectMember";
                break;
            }
            case 4: 
            case 7: 
            case 9: 
            case 10: 
            case 12: 
            case 22: 
            case 40: 
            case 42: 
            case 43: 
            case 0x2F: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 53: 
            case 60: 
            case 62: 
            case 0x3F: 
            case 65: 
            case 72: 
            case 76: 
            case 83: 
            case 84: 
            case 86: 
            case 89: 
            case 94: 
            case 0x60: {
                break;
            }
            case 97: {
                arr_object[2] = "isMethodOfAny";
                break;
            }
            default: {
                arr_object[2] = "getDispatchReceiverParameterIfNeeded";
            }
        }
        String s1 = String.format(s, arr_object);
        switch(v) {
            case 4: 
            case 7: 
            case 9: 
            case 10: 
            case 12: 
            case 22: 
            case 40: 
            case 42: 
            case 43: 
            case 0x2F: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 53: 
            case 60: 
            case 62: 
            case 0x3F: 
            case 65: 
            case 72: 
            case 76: 
            case 83: 
            case 84: 
            case 86: 
            case 89: 
            case 94: 
            case 0x60: {
                illegalArgumentException0 = new IllegalStateException(s1);
                break;
            }
            default: {
                illegalArgumentException0 = new IllegalArgumentException(s1);
            }
        }
        throw illegalArgumentException0;
    }

    public static boolean areInSameModule(m m0, m m1) {
        if(m0 != null) {
            if(m1 != null) {
                return f.getContainingModule(m0).equals(f.getContainingModule(m1));
            }
            f.a(17);
            throw null;
        }
        f.a(16);
        throw null;
    }

    public static void b(b b0, LinkedHashSet linkedHashSet0) {
        if(b0 != null) {
            if(linkedHashSet0.contains(b0)) {
                return;
            }
            for(Object object0: b0.getOriginal().getOverriddenDescriptors()) {
                b b1 = ((b)object0).getOriginal();
                f.b(b1, linkedHashSet0);
                linkedHashSet0.add(b1);
            }
            return;
        }
        f.a(73);
        throw null;
    }

    public static d c(m m0) {
        if(m0 != null) {
            if(!(m0 instanceof U) && !i.isError(m0)) {
                if(m0 instanceof d0) {
                    return ((LazyPackageViewDescriptorImpl)(((d0)m0))).getFqName();
                }
                return m0 instanceof Z ? ((Q)(((Z)m0))).getFqName() : null;
            }
            return d.ROOT;
        }
        f.a(5);
        throw null;
    }

    public static boolean d(m m0, ClassKind classKind0) {
        if(classKind0 != null) {
            return m0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f && ((kotlin.reflect.jvm.internal.impl.descriptors.f)m0).getKind() == classKind0;
        }
        f.a(37);
        throw null;
    }

    public static boolean e(L l0, m m0) {
        if(l0 != null) {
            if(m0 != null) {
                h h0 = l0.getConstructor().getDeclarationDescriptor();
                if(h0 != null) {
                    m m1 = h0.getOriginal();
                    return m1 instanceof h && m0 instanceof h && ((h)m0).getTypeConstructor().equals(((h)m1).getTypeConstructor());
                }
                return false;
            }
            f.a(0x1F);
            throw null;
        }
        f.a(30);
        throw null;
    }

    public static Set getAllOverriddenDescriptors(b b0) {
        if(b0 != null) {
            Set set0 = new LinkedHashSet();
            f.b(b0.getOriginal(), ((LinkedHashSet)set0));
            return set0;
        }
        f.a(71);
        throw null;
    }

    public static kotlin.reflect.jvm.internal.impl.descriptors.f getClassDescriptorForType(L l0) {
        if(l0 != null) {
            return f.getClassDescriptorForTypeConstructor(l0.getConstructor());
        }
        f.a(45);
        throw null;
    }

    public static kotlin.reflect.jvm.internal.impl.descriptors.f getClassDescriptorForTypeConstructor(x0 x00) {
        if(x00 != null) {
            kotlin.reflect.jvm.internal.impl.descriptors.f f0 = (kotlin.reflect.jvm.internal.impl.descriptors.f)x00.getDeclarationDescriptor();
            if(f0 != null) {
                return f0;
            }
            f.a(0x2F);
            throw null;
        }
        f.a(46);
        throw null;
    }

    public static U getContainingModule(m m0) {
        if(m0 != null) {
            U u0 = f.getContainingModuleOrNull(m0);
            if(u0 != null) {
                return u0;
            }
            f.a(22);
            throw null;
        }
        f.a(21);
        throw null;
    }

    public static U getContainingModuleOrNull(m m0) {
        if(m0 != null) {
            while(m0 != null) {
                if(m0 instanceof U) {
                    return (U)m0;
                }
                if(m0 instanceof d0) {
                    return ((LazyPackageViewDescriptorImpl)(((d0)m0))).getModule();
                }
                m0 = m0.getContainingDeclaration();
            }
            return null;
        }
        f.a(23);
        throw null;
    }

    public static U getContainingModuleOrNull(L l0) {
        if(l0 != null) {
            h h0 = l0.getConstructor().getDeclarationDescriptor();
            return h0 == null ? null : f.getContainingModuleOrNull(h0);
        }
        f.a(20);
        throw null;
    }

    public static q0 getContainingSourceFile(m m0) {
        if(m0 != null) {
            if(m0 instanceof j0) {
                m0 = ((V)(((j0)m0))).getCorrespondingProperty();
            }
            if(m0 instanceof p) {
                q0 q00 = ((p)m0).getSource().getContainingFile();
                if(q00 != null) {
                    return q00;
                }
                f.a(83);
                throw null;
            }
            q0 q01 = q0.NO_SOURCE_FILE;
            if(q01 != null) {
                return q01;
            }
            f.a(84);
            throw null;
        }
        f.a(82);
        throw null;
    }

    public static G getDefaultConstructorVisibility(kotlin.reflect.jvm.internal.impl.descriptors.f f0, boolean z) {
        if(f0 != null) {
            ClassKind classKind0 = f0.getKind();
            if(classKind0 != ClassKind.ENUM_CLASS && !classKind0.isSingleton()) {
                if(f.isSealedClass(f0)) {
                    if(z) {
                        G g0 = F.PROTECTED;
                        if(g0 != null) {
                            return g0;
                        }
                        f.a(50);
                        throw null;
                    }
                    G g1 = F.PRIVATE;
                    if(g1 != null) {
                        return g1;
                    }
                    f.a(51);
                    throw null;
                }
                if(f.isAnonymousObject(f0)) {
                    G g2 = F.DEFAULT_VISIBILITY;
                    if(g2 != null) {
                        return g2;
                    }
                    f.a(52);
                    throw null;
                }
                G g3 = F.PUBLIC;
                if(g3 != null) {
                    return g3;
                }
                f.a(53);
                throw null;
            }
            G g4 = F.PRIVATE;
            if(g4 != null) {
                return g4;
            }
            f.a(49);
            throw null;
        }
        f.a(0x30);
        throw null;
    }

    public static k0 getDispatchReceiverParameterIfNeeded(m m0) {
        if(m0 != null) {
            return m0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f ? ((kotlin.reflect.jvm.internal.impl.descriptors.f)m0).getThisAsReceiverParameter() : null;
        }
        f.a(0);
        throw null;
    }

    public static kotlin.reflect.jvm.internal.impl.name.f getFqName(m m0) {
        if(m0 != null) {
            d d0 = f.c(m0);
            if(d0 != null) {
                return d0.toUnsafe();
            }
            kotlin.reflect.jvm.internal.impl.name.f f0 = f.getFqName(m0.getContainingDeclaration()).child(m0.getName());
            if(f0 != null) {
                return f0;
            }
            f.a(7);
            throw null;
        }
        f.a(2);
        throw null;
    }

    public static d getFqNameSafe(m m0) {
        if(m0 != null) {
            d d0 = f.c(m0);
            if(d0 == null) {
                kotlin.reflect.jvm.internal.impl.name.f f0 = f.getFqName(m0.getContainingDeclaration()).child(m0.getName());
                if(f0 != null) {
                    d0 = f0.toSafe();
                    goto label_9;
                }
                f.a(7);
                throw null;
            }
        label_9:
            if(d0 != null) {
                return d0;
            }
            f.a(4);
            throw null;
        }
        f.a(3);
        throw null;
    }

    public static m getParentOfType(m m0, Class class0) {
        if(class0 != null) {
            return f.getParentOfType(m0, class0, true);
        }
        f.a(18);
        throw null;
    }

    public static m getParentOfType(m m0, Class class0, boolean z) {
        if(class0 != null) {
            if(m0 == null) {
                return null;
            }
            if(z) {
                m0 = m0.getContainingDeclaration();
            }
            while(m0 != null) {
                if(class0.isInstance(m0)) {
                    return m0;
                }
                m0 = m0.getContainingDeclaration();
            }
            return null;
        }
        f.a(19);
        throw null;
    }

    public static kotlin.reflect.jvm.internal.impl.descriptors.f getSuperClassDescriptor(kotlin.reflect.jvm.internal.impl.descriptors.f f0) {
        if(f0 != null) {
            for(Object object0: f0.getTypeConstructor().getSupertypes()) {
                kotlin.reflect.jvm.internal.impl.descriptors.f f1 = f.getClassDescriptorForType(((L)object0));
                if(f1.getKind() != ClassKind.INTERFACE) {
                    return f1;
                }
                if(false) {
                    break;
                }
            }
            return null;
        }
        f.a(44);
        throw null;
    }

    public static boolean isAnnotationClass(m m0) {
        return f.d(m0, ClassKind.ANNOTATION_CLASS);
    }

    public static boolean isAnonymousObject(m m0) {
        if(m0 != null) {
            return f.isClass(m0) && m0.getName().equals(k.NO_NAME_PROVIDED);
        }
        f.a(34);
        throw null;
    }

    public static boolean isClass(m m0) {
        return f.d(m0, ClassKind.CLASS);
    }

    // 去混淆评级： 低(20)
    public static boolean isClassOrEnumClass(m m0) {
        return f.isClass(m0) || f.isEnumClass(m0);
    }

    // 去混淆评级： 低(20)
    public static boolean isCompanionObject(m m0) {
        return f.d(m0, ClassKind.OBJECT) && ((kotlin.reflect.jvm.internal.impl.descriptors.f)m0).isCompanionObject();
    }

    public static boolean isDescriptorWithLocalVisibility(m m0) {
        return m0 instanceof q && ((q)m0).getVisibility() == F.LOCAL;
    }

    public static boolean isDirectSubclass(kotlin.reflect.jvm.internal.impl.descriptors.f f0, kotlin.reflect.jvm.internal.impl.descriptors.f f1) {
        if(f0 != null) {
            if(f1 != null) {
                for(Object object0: f0.getTypeConstructor().getSupertypes()) {
                    if(f.e(((L)object0), f1.getOriginal())) {
                        return true;
                    }
                    if(false) {
                        break;
                    }
                }
                return false;
            }
            f.a(27);
            throw null;
        }
        f.a(26);
        throw null;
    }

    public static boolean isEnumClass(m m0) {
        return f.d(m0, ClassKind.ENUM_CLASS);
    }

    public static boolean isEnumEntry(m m0) {
        if(m0 != null) {
            return f.d(m0, ClassKind.ENUM_ENTRY);
        }
        f.a(36);
        throw null;
    }

    public static boolean isInterface(m m0) {
        return f.d(m0, ClassKind.INTERFACE);
    }

    public static boolean isLocal(m m0) {
        if(m0 != null) {
            while(m0 != null) {
                if(!f.isAnonymousObject(m0) && !f.isDescriptorWithLocalVisibility(m0)) {
                    m0 = m0.getContainingDeclaration();
                    continue;
                }
                return true;
            }
            return false;
        }
        f.a(1);
        throw null;
    }

    // 去混淆评级： 低(20)
    public static boolean isSealedClass(m m0) {
        return (f.d(m0, ClassKind.CLASS) || f.d(m0, ClassKind.INTERFACE)) && ((kotlin.reflect.jvm.internal.impl.descriptors.f)m0).getModality() == Modality.SEALED;
    }

    public static boolean isSubclass(kotlin.reflect.jvm.internal.impl.descriptors.f f0, kotlin.reflect.jvm.internal.impl.descriptors.f f1) {
        if(f0 != null) {
            if(f1 != null) {
                return f.isSubtypeOfClass(f0.getDefaultType(), f1.getOriginal());
            }
            f.a(29);
            throw null;
        }
        f.a(28);
        throw null;
    }

    public static boolean isSubtypeOfClass(L l0, m m0) {
        if(l0 != null) {
            if(m0 != null) {
                if(f.e(l0, m0)) {
                    return true;
                }
                for(Object object0: l0.getConstructor().getSupertypes()) {
                    if(f.isSubtypeOfClass(((L)object0), m0)) {
                        return true;
                    }
                    if(false) {
                        break;
                    }
                }
                return false;
            }
            f.a(33);
            throw null;
        }
        f.a(0x20);
        throw null;
    }

    public static boolean isTopLevelDeclaration(m m0) {
        return m0 != null && m0.getContainingDeclaration() instanceof Z;
    }

    public static boolean shouldRecordInitializerForProperty(B0 b00, L l0) {
        if(b00 != null) {
            if(l0 != null) {
                if(!b00.isVar() && !N.isError(l0)) {
                    if(R0.acceptsNullable(l0)) {
                        return true;
                    }
                    n n0 = DescriptorUtilsKt.getBuiltIns(b00);
                    return n.isPrimitiveType(l0) || (((kotlin.reflect.jvm.internal.impl.types.checker.q)kotlin.reflect.jvm.internal.impl.types.checker.h.DEFAULT).equalTypes(n0.getStringType(), l0) || ((kotlin.reflect.jvm.internal.impl.types.checker.q)kotlin.reflect.jvm.internal.impl.types.checker.h.DEFAULT).equalTypes(n0.getNumber().getDefaultType(), l0) || ((kotlin.reflect.jvm.internal.impl.types.checker.q)kotlin.reflect.jvm.internal.impl.types.checker.h.DEFAULT).equalTypes(n0.getAnyType(), l0) || u.isUnsignedType(l0));
                }
                return false;
            }
            f.a(67);
            throw null;
        }
        f.a(66);
        throw null;
    }

    public static c unwrapFakeOverride(c c0) {
        if(c0 != null) {
            while(c0.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                Collection collection0 = c0.getOverriddenDescriptors();
                if(collection0.isEmpty()) {
                    throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + c0);
                }
                Object object0 = collection0.iterator().next();
                c0 = (c)object0;
            }
            return c0;
        }
        f.a(59);
        throw null;
    }

    public static q unwrapFakeOverrideToAnyDeclaration(q q0) {
        if(q0 != null) {
            if(q0 instanceof c) {
                return f.unwrapFakeOverride(((c)q0));
            }
            if(q0 != null) {
                return q0;
            }
            f.a(65);
            throw null;
        }
        f.a(0x40);
        throw null;
    }
}

