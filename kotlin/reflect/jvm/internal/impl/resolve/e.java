package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.builtins.s;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.X;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Y;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.a0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.b0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.i0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.name.j;
import kotlin.reflect.jvm.internal.impl.name.l;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.G0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.m0;
import t8.c;
import t8.d;

public abstract class e {
    public static void a(int v) {
        Object[] arr_object = new Object[(v == 12 || v == 23 || v == 25 ? 2 : 3)];
        switch(v) {
            case 2: 
            case 5: 
            case 9: {
                arr_object[0] = "parameterAnnotations";
                break;
            }
            case 10: {
                arr_object[0] = "visibility";
                break;
            }
            case 6: 
            case 11: 
            case 19: {
                arr_object[0] = "sourceElement";
                break;
            }
            case 20: {
                arr_object[0] = "containingClass";
                break;
            }
            case 21: {
                arr_object[0] = "source";
                break;
            }
            case 12: 
            case 23: 
            case 25: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            }
            case 22: 
            case 24: 
            case 26: {
                arr_object[0] = "enumClass";
                break;
            }
            case 27: 
            case 28: 
            case 29: {
                arr_object[0] = "descriptor";
                break;
            }
            case 30: 
            case 0x20: 
            case 34: {
                arr_object[0] = "owner";
                break;
            }
            case 1: 
            case 4: 
            case 8: 
            case 14: 
            case 16: 
            case 18: 
            case 0x1F: 
            case 33: 
            case 35: {
                arr_object[0] = "annotations";
                break;
            }
            default: {
                arr_object[0] = "propertyDescriptor";
            }
        }
        switch(v) {
            case 12: {
                arr_object[1] = "createSetter";
                break;
            }
            case 23: {
                arr_object[1] = "createEnumValuesMethod";
                break;
            }
            case 25: {
                arr_object[1] = "createEnumValueOfMethod";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
            }
        }
        switch(v) {
            case 3: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: {
                arr_object[2] = "createSetter";
                break;
            }
            case 13: 
            case 14: {
                arr_object[2] = "createDefaultGetter";
                break;
            }
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: {
                arr_object[2] = "createGetter";
                break;
            }
            case 20: 
            case 21: {
                arr_object[2] = "createPrimaryConstructorForObject";
                break;
            }
            case 22: {
                arr_object[2] = "createEnumValuesMethod";
                break;
            }
            case 24: {
                arr_object[2] = "createEnumValueOfMethod";
                break;
            }
            case 12: 
            case 23: 
            case 25: {
                break;
            }
            case 26: {
                arr_object[2] = "createEnumEntriesProperty";
                break;
            }
            case 27: {
                arr_object[2] = "isEnumValuesMethod";
                break;
            }
            case 28: {
                arr_object[2] = "isEnumValueOfMethod";
                break;
            }
            case 29: {
                arr_object[2] = "isEnumSpecialMethod";
                break;
            }
            case 30: 
            case 0x1F: {
                arr_object[2] = "createExtensionReceiverParameterForCallable";
                break;
            }
            case 0x20: 
            case 33: {
                arr_object[2] = "createContextReceiverParameterForCallable";
                break;
            }
            case 34: 
            case 35: {
                arr_object[2] = "createContextReceiverParameterForClass";
                break;
            }
            default: {
                arr_object[2] = "createDefaultSetter";
            }
        }
        String s = String.format((v == 12 || v == 23 || v == 25 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 12 || v == 23 || v == 25 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public static boolean b(L l0) {
        if(l0 != null) {
            return l0.getKind() == CallableMemberDescriptor.Kind.SYNTHESIZED && f.isEnumClass(l0.getContainingDeclaration());
        }
        e.a(29);
        throw null;
    }

    public static k0 createContextReceiverParameterForCallable(b b0, kotlin.reflect.jvm.internal.impl.types.L l0, i i0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i1, int v) {
        if(b0 != null) {
            if(i1 != null) {
                return l0 != null ? new a0(b0, new c(b0, l0, i0, null), i1, j.contextReceiverName(v)) : null;
            }
            e.a(33);
            throw null;
        }
        e.a(0x20);
        throw null;
    }

    public static k0 createContextReceiverParameterForClass(kotlin.reflect.jvm.internal.impl.descriptors.f f0, kotlin.reflect.jvm.internal.impl.types.L l0, i i0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i1, int v) {
        if(f0 != null) {
            if(i1 != null) {
                return l0 != null ? new a0(f0, new t8.b(f0, l0, i0, null), i1, j.contextReceiverName(v)) : null;
            }
            e.a(35);
            throw null;
        }
        e.a(34);
        throw null;
    }

    public static Y createDefaultGetter(h0 h00, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0) {
        if(h00 != null) {
            if(i0 != null) {
                return e.createGetter(h00, i0, true, false, false);
            }
            e.a(14);
            throw null;
        }
        e.a(13);
        throw null;
    }

    public static Z createDefaultSetter(h0 h00, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i1) {
        if(h00 != null) {
            if(i0 != null) {
                if(i1 != null) {
                    return e.createSetter(h00, i0, i1, true, false, false, h00.getSource());
                }
                e.a(2);
                throw null;
            }
            e.a(1);
            throw null;
        }
        e.a(0);
        throw null;
    }

    public static h0 createEnumEntriesProperty(kotlin.reflect.jvm.internal.impl.descriptors.f f0) {
        if(f0 != null) {
            kotlin.reflect.jvm.internal.impl.descriptors.f f1 = FindClassInModuleKt.findClassAcrossModuleDependencies(f.getContainingModule(f0), l.INSTANCE.getEnumEntries());
            if(f1 == null) {
                return null;
            }
            o0 o00 = f0.getSource();
            h0 h00 = X.create(f0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), Modality.FINAL, F.PUBLIC, false, s.ENUM_ENTRIES, CallableMemberDescriptor.Kind.SYNTHESIZED, o00, false, false, false, false, false, false);
            o0 o01 = f0.getSource();
            Y y0 = new Y(h00, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), Modality.FINAL, F.PUBLIC, false, false, false, CallableMemberDescriptor.Kind.SYNTHESIZED, null, o01);
            ((X)h00).initialize(y0, null);
            ((X)h00).setType(KotlinTypeFactory.simpleType(m0.Companion.getEmpty(), f1.getTypeConstructor(), Collections.singletonList(new G0(f0.getDefaultType())), false), Collections.emptyList(), null, null, Collections.emptyList());
            y0.initialize(((X)h00).getReturnType());
            return h00;
        }
        e.a(26);
        throw null;
    }

    public static kotlin.reflect.jvm.internal.impl.descriptors.m0 createEnumValueOfMethod(kotlin.reflect.jvm.internal.impl.descriptors.f f0) {
        if(f0 != null) {
            o0 o00 = f0.getSource();
            b0 b00 = b0.create(f0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), s.ENUM_VALUE_OF, CallableMemberDescriptor.Kind.SYNTHESIZED, o00);
            i i0 = i.identifier("value");
            T t0 = DescriptorUtilsKt.getBuiltIns(f0).getStringType();
            o0 o01 = f0.getSource();
            i0 i00 = new i0(b00, null, 0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), i0, t0, false, false, false, null, o01);
            kotlin.reflect.jvm.internal.impl.descriptors.m0 m00 = b00.initialize(null, null, Collections.emptyList(), Collections.emptyList(), Collections.singletonList(i00), f0.getDefaultType(), Modality.FINAL, F.PUBLIC);
            if(m00 != null) {
                return m00;
            }
            e.a(25);
            throw null;
        }
        e.a(24);
        throw null;
    }

    public static kotlin.reflect.jvm.internal.impl.descriptors.m0 createEnumValuesMethod(kotlin.reflect.jvm.internal.impl.descriptors.f f0) {
        if(f0 != null) {
            o0 o00 = f0.getSource();
            b0 b00 = b0.create(f0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY(), s.ENUM_VALUES, CallableMemberDescriptor.Kind.SYNTHESIZED, o00);
            List list0 = Collections.emptyList();
            List list1 = Collections.emptyList();
            List list2 = Collections.emptyList();
            n n0 = DescriptorUtilsKt.getBuiltIns(f0);
            T t0 = f0.getDefaultType();
            kotlin.reflect.jvm.internal.impl.descriptors.m0 m00 = b00.initialize(null, null, list0, list1, list2, n0.getArrayType(Variance.INVARIANT, t0), Modality.FINAL, F.PUBLIC);
            if(m00 != null) {
                return m00;
            }
            e.a(23);
            throw null;
        }
        e.a(22);
        throw null;
    }

    public static k0 createExtensionReceiverParameterForCallable(b b0, kotlin.reflect.jvm.internal.impl.types.L l0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0) {
        if(b0 != null) {
            if(i0 != null) {
                return l0 != null ? new a0(b0, new d(b0, l0, null), i0) : null;
            }
            e.a(0x1F);
            throw null;
        }
        e.a(30);
        throw null;
    }

    public static Y createGetter(h0 h00, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0, boolean z, boolean z1, boolean z2) {
        if(h00 != null) {
            if(i0 != null) {
                return e.createGetter(h00, i0, z, z1, z2, h00.getSource());
            }
            e.a(16);
            throw null;
        }
        e.a(15);
        throw null;
    }

    public static Y createGetter(h0 h00, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0, boolean z, boolean z1, boolean z2, o0 o00) {
        if(h00 != null) {
            if(i0 != null) {
                if(o00 != null) {
                    return new Y(h00, i0, h00.getModality(), h00.getVisibility(), z, z1, z2, CallableMemberDescriptor.Kind.DECLARATION, null, o00);
                }
                e.a(19);
                throw null;
            }
            e.a(18);
            throw null;
        }
        e.a(17);
        throw null;
    }

    public static kotlin.reflect.jvm.internal.impl.descriptors.impl.n createPrimaryConstructorForObject(kotlin.reflect.jvm.internal.impl.descriptors.f f0, o0 o00) {
        if(f0 != null) {
            if(o00 != null) {
                return new kotlin.reflect.jvm.internal.impl.resolve.d(f0, o00, false);
            }
            e.a(21);
            throw null;
        }
        e.a(20);
        throw null;
    }

    public static Z createSetter(h0 h00, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i1, boolean z, boolean z1, boolean z2, G g0, o0 o00) {
        if(h00 != null) {
            if(i0 != null) {
                if(i1 != null) {
                    if(g0 != null) {
                        if(o00 != null) {
                            Z z3 = new Z(h00, i0, h00.getModality(), g0, z, z1, z2, CallableMemberDescriptor.Kind.DECLARATION, null, o00);
                            z3.initialize(Z.createSetterParameter(z3, h00.getType(), i1));
                            return z3;
                        }
                        e.a(11);
                        throw null;
                    }
                    e.a(10);
                    throw null;
                }
                e.a(9);
                throw null;
            }
            e.a(8);
            throw null;
        }
        e.a(7);
        throw null;
    }

    public static Z createSetter(h0 h00, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0, kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i1, boolean z, boolean z1, boolean z2, o0 o00) {
        if(h00 != null) {
            if(i0 != null) {
                if(i1 != null) {
                    if(o00 != null) {
                        return e.createSetter(h00, i0, i1, z, z1, z2, h00.getVisibility(), o00);
                    }
                    e.a(6);
                    throw null;
                }
                e.a(5);
                throw null;
            }
            e.a(4);
            throw null;
        }
        e.a(3);
        throw null;
    }

    public static boolean isEnumValueOfMethod(L l0) {
        if(l0 != null) {
            return ((r)l0).getName().equals(s.ENUM_VALUE_OF) && e.b(l0);
        }
        e.a(28);
        throw null;
    }

    public static boolean isEnumValuesMethod(L l0) {
        if(l0 != null) {
            return ((r)l0).getName().equals(s.ENUM_VALUES) && e.b(l0);
        }
        e.a(27);
        throw null;
    }
}

