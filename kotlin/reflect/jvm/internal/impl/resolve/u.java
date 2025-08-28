package kotlin.reflect.jvm.internal.impl.resolve;

import U7.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.ServiceLoader;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.s0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.O;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.g0;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.V;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.X;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.I;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.checker.i;
import kotlin.reflect.jvm.internal.impl.types.checker.j;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.h;
import kotlin.reflect.jvm.internal.impl.types.w0;
import kotlin.reflect.jvm.internal.impl.utils.t;

public final class u {
    public static final u DEFAULT;
    public final k a;
    public final i b;
    public final g c;
    public static final List d;
    public static final l e;

    static {
        u.d = s0.toList(ServiceLoader.load(kotlin.reflect.jvm.internal.impl.resolve.g.class, kotlin.reflect.jvm.internal.impl.resolve.g.class.getClassLoader()));
        l l0 = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
        u.e = l0;
        u.DEFAULT = new u(l0, j.INSTANCE, i.INSTANCE);
    }

    public u(g g0, k k0, i i0) {
        if(g0 != null) {
            if(k0 != null) {
                if(i0 != null) {
                    super();
                    this.c = g0;
                    this.a = k0;
                    this.b = i0;
                    return;
                }
                u.a(7);
                throw null;
            }
            u.a(6);
            throw null;
        }
        u.a(5);
        throw null;
    }

    public static void a(int v) {
        IllegalStateException illegalStateException0;
        int v1;
        String s;
        switch(v) {
            case 11: 
            case 12: 
            case 16: 
            case 21: 
            case 24: 
            case 25: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 0x20: 
            case 33: 
            case 34: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 39: 
            case 44: 
            case 45: 
            case 0x5F: 
            case 98: 
            case 103: {
                s = "@NotNull method %s.%s must not return null";
                break;
            }
            default: {
                s = v == 80 || v == 81 || v == 82 || v == 83 || v == 84 || (v == 90 || v == 91 || v == 92) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
            }
        }
        switch(v) {
            case 11: 
            case 12: 
            case 16: 
            case 21: 
            case 24: 
            case 25: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 0x20: 
            case 33: 
            case 34: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 39: 
            case 44: 
            case 45: 
            case 0x5F: 
            case 98: 
            case 103: {
                v1 = 2;
                break;
            }
            default: {
                v1 = v == 80 || v == 81 || v == 82 || v == 83 || v == 84 || (v == 90 || v == 91 || v == 92) ? 2 : 3;
            }
        }
        Object[] arr_object = new Object[v1];
        switch(v) {
            case 2: {
                arr_object[0] = "customSubtype";
                break;
            }
            case 4: {
                arr_object[0] = "equalityAxioms";
                break;
            }
            case 5: {
                arr_object[0] = "axioms";
                break;
            }
            case 1: 
            case 7: {
                arr_object[0] = "kotlinTypePreparator";
                break;
            }
            case 8: 
            case 9: {
                arr_object[0] = "candidateSet";
                break;
            }
            case 10: {
                arr_object[0] = "transformFirst";
                break;
            }
            case 13: {
                arr_object[0] = "f";
                break;
            }
            case 14: {
                arr_object[0] = "g";
                break;
            }
            case 15: 
            case 17: {
                arr_object[0] = "descriptor";
                break;
            }
            case 18: {
                arr_object[0] = "result";
                break;
            }
            case 19: 
            case 22: 
            case 30: 
            case 40: {
                arr_object[0] = "superDescriptor";
                break;
            }
            case 20: 
            case 23: 
            case 0x1F: 
            case 41: {
                arr_object[0] = "subDescriptor";
                break;
            }
            case 42: {
                arr_object[0] = "firstParameters";
                break;
            }
            case 43: {
                arr_object[0] = "secondParameters";
                break;
            }
            case 46: {
                arr_object[0] = "typeInSuper";
                break;
            }
            case 0x2F: {
                arr_object[0] = "typeInSub";
                break;
            }
            case 49: {
                arr_object[0] = "superTypeParameter";
                break;
            }
            case 50: {
                arr_object[0] = "subTypeParameter";
                break;
            }
            case 52: {
                arr_object[0] = "name";
                break;
            }
            case 53: {
                arr_object[0] = "membersFromSupertypes";
                break;
            }
            case 54: {
                arr_object[0] = "membersFromCurrent";
                break;
            }
            case 57: {
                arr_object[0] = "overriding";
                break;
            }
            case 58: {
                arr_object[0] = "fromSuper";
                break;
            }
            case 59: {
                arr_object[0] = "fromCurrent";
                break;
            }
            case 60: {
                arr_object[0] = "descriptorsFromSuper";
                break;
            }
            case 0x3F: 
            case 65: {
                arr_object[0] = "notOverridden";
                break;
            }
            case 71: {
                arr_object[0] = "candidate";
                break;
            }
            case 67: 
            case 69: 
            case 73: {
                arr_object[0] = "a";
                break;
            }
            case 74: {
                arr_object[0] = "aReturnType";
                break;
            }
            case 68: 
            case 70: 
            case 75: {
                arr_object[0] = "b";
                break;
            }
            case 76: {
                arr_object[0] = "bReturnType";
                break;
            }
            case 0x30: 
            case 51: 
            case 77: {
                arr_object[0] = "typeCheckerState";
                break;
            }
            case 78: 
            case 85: {
                arr_object[0] = "overridables";
                break;
            }
            case 94: {
                arr_object[0] = "classModality";
                break;
            }
            case 55: 
            case 61: 
            case 0x40: 
            case 86: 
            case 89: 
            case 0x60: {
                arr_object[0] = "current";
                break;
            }
            case 97: {
                arr_object[0] = "toFilter";
                break;
            }
            case 0x4F: 
            case 101: {
                arr_object[0] = "descriptorByHandle";
                break;
            }
            case 102: {
                arr_object[0] = "onConflict";
                break;
            }
            case 11: 
            case 12: 
            case 16: 
            case 21: 
            case 24: 
            case 25: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 0x20: 
            case 33: 
            case 34: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 39: 
            case 44: 
            case 45: 
            case 80: 
            case 81: 
            case 82: 
            case 83: 
            case 84: 
            case 90: 
            case 91: 
            case 92: 
            case 0x5F: 
            case 98: 
            case 103: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            }
            case 99: 
            case 104: {
                arr_object[0] = "overrider";
                break;
            }
            case 100: 
            case 105: {
                arr_object[0] = "extractFrom";
                break;
            }
            case 56: 
            case 62: 
            case 66: 
            case 87: 
            case 106: {
                arr_object[0] = "strategy";
                break;
            }
            case 107: 
            case 108: {
                arr_object[0] = "memberDescriptor";
                break;
            }
            case 72: 
            case 88: 
            case 93: 
            case 109: {
                arr_object[0] = "descriptors";
                break;
            }
            default: {
                arr_object[0] = "kotlinTypeRefiner";
            }
        }
        switch(v) {
            case 11: 
            case 12: {
                arr_object[1] = "filterOverrides";
                break;
            }
            case 16: {
                arr_object[1] = "getOverriddenDeclarations";
                break;
            }
            case 21: 
            case 24: 
            case 25: 
            case 26: 
            case 27: 
            case 28: 
            case 29: {
                arr_object[1] = "isOverridableBy";
                break;
            }
            case 0x20: 
            case 33: 
            case 34: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 39: {
                arr_object[1] = "isOverridableByWithoutExternalConditions";
                break;
            }
            case 44: 
            case 45: {
                arr_object[1] = "createTypeCheckerState";
                break;
            }
            case 0x5F: {
                arr_object[1] = "getMinimalModality";
                break;
            }
            case 98: {
                arr_object[1] = "filterVisibleFakeOverrides";
                break;
            }
            case 103: {
                arr_object[1] = "extractMembersOverridableInBothWays";
                break;
            }
            default: {
                if(v == 80 || v == 81 || v == 82 || v == 83 || v == 84) {
                    arr_object[1] = "selectMostSpecificMember";
                }
                else if(v != 90 && v != 91 && v != 92) {
                    arr_object[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                }
                else {
                    arr_object[1] = "determineModalityForFakeOverride";
                }
            }
        }
        switch(v) {
            case 1: 
            case 2: {
                arr_object[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            }
            case 3: 
            case 4: {
                arr_object[2] = "create";
                break;
            }
            case 5: 
            case 6: 
            case 7: {
                arr_object[2] = "<init>";
                break;
            }
            case 8: {
                arr_object[2] = "filterOutOverridden";
                break;
            }
            case 9: 
            case 10: {
                arr_object[2] = "filterOverrides";
                break;
            }
            case 13: 
            case 14: {
                arr_object[2] = "overrides";
                break;
            }
            case 15: {
                arr_object[2] = "getOverriddenDeclarations";
                break;
            }
            case 17: 
            case 18: {
                arr_object[2] = "collectOverriddenDeclarations";
                break;
            }
            case 19: 
            case 20: 
            case 22: 
            case 23: {
                arr_object[2] = "isOverridableBy";
                break;
            }
            case 30: 
            case 0x1F: {
                arr_object[2] = "isOverridableByWithoutExternalConditions";
                break;
            }
            case 40: 
            case 41: {
                arr_object[2] = "getBasicOverridabilityProblem";
                break;
            }
            case 42: 
            case 43: {
                arr_object[2] = "createTypeCheckerState";
                break;
            }
            case 46: 
            case 0x2F: 
            case 0x30: {
                arr_object[2] = "areTypesEquivalent";
                break;
            }
            case 49: 
            case 50: 
            case 51: {
                arr_object[2] = "areTypeParametersEquivalent";
                break;
            }
            case 52: 
            case 53: 
            case 54: 
            case 55: 
            case 56: {
                arr_object[2] = "generateOverridesInFunctionGroup";
                break;
            }
            case 57: 
            case 58: {
                arr_object[2] = "isVisibleForOverride";
                break;
            }
            case 59: 
            case 60: 
            case 61: 
            case 62: {
                arr_object[2] = "extractAndBindOverridesForMember";
                break;
            }
            case 0x3F: {
                arr_object[2] = "allHasSameContainingDeclaration";
                break;
            }
            case 0x40: 
            case 65: 
            case 66: {
                arr_object[2] = "createAndBindFakeOverrides";
                break;
            }
            case 67: 
            case 68: {
                arr_object[2] = "isMoreSpecific";
                break;
            }
            case 69: 
            case 70: {
                arr_object[2] = "isVisibilityMoreSpecific";
                break;
            }
            case 71: 
            case 72: {
                arr_object[2] = "isMoreSpecificThenAllOf";
                break;
            }
            case 73: 
            case 74: 
            case 75: 
            case 76: 
            case 77: {
                arr_object[2] = "isReturnTypeMoreSpecific";
                break;
            }
            case 78: 
            case 0x4F: {
                arr_object[2] = "selectMostSpecificMember";
                break;
            }
            case 85: 
            case 86: 
            case 87: {
                arr_object[2] = "createAndBindFakeOverride";
                break;
            }
            case 88: 
            case 89: {
                arr_object[2] = "determineModalityForFakeOverride";
                break;
            }
            case 93: 
            case 94: {
                arr_object[2] = "getMinimalModality";
                break;
            }
            case 0x60: 
            case 97: {
                arr_object[2] = "filterVisibleFakeOverrides";
                break;
            }
            case 11: 
            case 12: 
            case 16: 
            case 21: 
            case 24: 
            case 25: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 0x20: 
            case 33: 
            case 34: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 39: 
            case 44: 
            case 45: 
            case 80: 
            case 81: 
            case 82: 
            case 83: 
            case 84: 
            case 90: 
            case 91: 
            case 92: 
            case 0x5F: 
            case 98: 
            case 103: {
                break;
            }
            case 99: 
            case 100: 
            case 101: 
            case 102: 
            case 104: 
            case 105: 
            case 106: {
                arr_object[2] = "extractMembersOverridableInBothWays";
                break;
            }
            case 107: {
                arr_object[2] = "resolveUnknownVisibilityForMember";
                break;
            }
            case 108: {
                arr_object[2] = "computeVisibilityToInherit";
                break;
            }
            case 109: {
                arr_object[2] = "findMaxVisibility";
                break;
            }
            default: {
                arr_object[2] = "createWithTypeRefiner";
            }
        }
        String s1 = String.format(s, arr_object);
        switch(v) {
            case 11: 
            case 12: 
            case 16: 
            case 21: 
            case 24: 
            case 25: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 0x20: 
            case 33: 
            case 34: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 39: 
            case 44: 
            case 45: 
            case 0x5F: 
            case 98: 
            case 103: {
                illegalStateException0 = new IllegalStateException(s1);
                break;
            }
            default: {
                illegalStateException0 = v == 80 || v == 81 || v == 82 || v == 83 || v == 84 || (v == 90 || v == 91 || v == 92) ? new IllegalStateException(s1) : new IllegalArgumentException(s1);
            }
        }
        throw illegalStateException0;
    }

    public static boolean b(L l0, L l1, w0 w00) {
        if(l0 != null) {
            if(l1 != null) {
                if(w00 != null) {
                    if(N.isError(l0) && N.isError(l1)) {
                        return true;
                    }
                    U0 u00 = l0.unwrap();
                    U0 u01 = l1.unwrap();
                    return h.INSTANCE.equalTypes(w00, u00, u01);
                }
                u.a(0x30);
                throw null;
            }
            u.a(0x2F);
            throw null;
        }
        u.a(46);
        throw null;
    }

    public static void c(c c0, LinkedHashSet linkedHashSet0) {
        if(c0 != null) {
            if(c0.getKind().isReal()) {
                linkedHashSet0.add(c0);
                return;
            }
            if(c0.getOverriddenDescriptors().isEmpty()) {
                throw new IllegalStateException("No overridden descriptors found for (fake override) " + c0);
            }
            for(Object object0: c0.getOverriddenDescriptors()) {
                u.c(((c)object0), linkedHashSet0);
            }
            return;
        }
        u.a(17);
        throw null;
    }

    public static u create(k k0, g g0) {
        if(k0 != null) {
            if(g0 != null) {
                return new u(g0, k0, i.INSTANCE);
            }
            u.a(4);
            throw null;
        }
        u.a(3);
        throw null;
    }

    public static u createWithTypeRefiner(k k0) {
        if(k0 != null) {
            return new u(u.e, k0, i.INSTANCE);
        }
        u.a(0);
        throw null;
    }

    public static ArrayList d(b b0) {
        k0 k00 = b0.getExtensionReceiverParameter();
        ArrayList arrayList0 = new ArrayList();
        if(k00 != null) {
            arrayList0.add(((kotlin.reflect.jvm.internal.impl.descriptors.impl.g)k00).getType());
        }
        for(Object object0: b0.getValueParameters()) {
            arrayList0.add(((j0)(((z0)object0))).getType());
        }
        return arrayList0;
    }

    public static void e(Collection collection0, f f0, kotlin.reflect.jvm.internal.impl.resolve.k k0) {
        Modality modality1;
        Modality modality0;
        if(collection0 != null) {
            if(f0 != null) {
                if(k0 != null) {
                    if(f0 != null) {
                        if(collection0 != null) {
                            List list0 = s0.filter(collection0, new p(f0));
                            if(list0 != null) {
                                boolean z = list0.isEmpty();
                                if(!z) {
                                    collection0 = list0;
                                }
                                boolean z1 = false;
                                boolean z2 = false;
                                boolean z3 = false;
                                for(Object object0: collection0) {
                                    c c0 = (c)object0;
                                    switch(s.c[c0.getModality().ordinal()]) {
                                        case 1: {
                                            modality0 = Modality.FINAL;
                                            if(modality0 != null) {
                                                modality1 = modality0;
                                                goto label_65;
                                            }
                                            u.a(90);
                                            throw null;
                                        }
                                        case 2: {
                                            throw new IllegalStateException("Member cannot have SEALED modality: " + c0);
                                        }
                                        case 3: {
                                            z2 = true;
                                            break;
                                        }
                                        case 4: {
                                            z3 = true;
                                        }
                                    }
                                }
                                if(f0.isExpect() && f0.getModality() != Modality.ABSTRACT && f0.getModality() != Modality.SEALED) {
                                    z1 = true;
                                }
                                if(z2 && !z3) {
                                    modality0 = Modality.OPEN;
                                    if(modality0 != null) {
                                        modality1 = modality0;
                                        goto label_65;
                                    }
                                    u.a(91);
                                    throw null;
                                }
                                if(!z2 && z3) {
                                    modality0 = z1 ? f0.getModality() : Modality.ABSTRACT;
                                    if(modality0 == null) {
                                        u.a(92);
                                        throw null;
                                    }
                                    modality1 = modality0;
                                    goto label_65;
                                }
                                HashSet hashSet0 = new HashSet();
                                for(Object object1: collection0) {
                                    hashSet0.addAll(u.getOverriddenDeclarations(((c)object1)));
                                }
                                Set set0 = u.filterOutOverridden(hashSet0);
                                Modality modality2 = f0.getModality();
                                if(set0 != null) {
                                    if(modality2 != null) {
                                        Modality modality3 = Modality.ABSTRACT;
                                        for(Object object2: set0) {
                                            c c1 = (c)object2;
                                            Modality modality4 = !z1 || c1.getModality() != Modality.ABSTRACT ? c1.getModality() : modality2;
                                            if(modality4.compareTo(modality3) < 0) {
                                                modality3 = modality4;
                                            }
                                        }
                                        if(modality3 != null) {
                                            modality1 = modality3;
                                        label_65:
                                            c c2 = ((c)u.selectMostSpecificMember(collection0, new o())).copy(f0, modality1, (z ? F.INVISIBLE_FAKE : F.INHERITED), CallableMemberDescriptor.Kind.FAKE_OVERRIDE, false);  // 初始化器: Ljava/lang/Object;-><init>()V
                                            k0.setOverriddenDescriptors(c2, collection0);
                                            k0.addFakeOverride(c2);
                                            return;
                                        }
                                        u.a(0x5F);
                                        throw null;
                                    }
                                    u.a(94);
                                    throw null;
                                }
                                u.a(93);
                                throw null;
                            }
                            u.a(98);
                            throw null;
                        }
                        u.a(97);
                        throw null;
                    }
                    u.a(0x60);
                    throw null;
                }
                u.a(87);
                throw null;
            }
            u.a(86);
            throw null;
        }
        u.a(85);
        throw null;
    }

    public static Collection extractMembersOverridableInBothWays(Object object0, Collection collection0, U7.l l0, U7.l l1) {
        if(object0 != null) {
            if(collection0 != null) {
                if(l0 != null) {
                    if(l1 != null) {
                        Collection collection1 = new ArrayList();
                        ((ArrayList)collection1).add(object0);
                        b b0 = (b)l0.invoke(object0);
                        Iterator iterator0 = collection0.iterator();
                        while(iterator0.hasNext()) {
                            Object object1 = iterator0.next();
                            b b1 = (b)l0.invoke(object1);
                            if(object0 == object1) {
                                iterator0.remove();
                            }
                            else {
                                OverridingUtil.OverrideCompatibilityInfo.Result overridingUtil$OverrideCompatibilityInfo$Result0 = u.getBothWaysOverridability(b0, b1);
                                if(overridingUtil$OverrideCompatibilityInfo$Result0 == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE) {
                                    ((ArrayList)collection1).add(object1);
                                    iterator0.remove();
                                }
                                else if(overridingUtil$OverrideCompatibilityInfo$Result0 == OverridingUtil.OverrideCompatibilityInfo.Result.CONFLICT) {
                                    l1.invoke(object1);
                                    iterator0.remove();
                                }
                            }
                        }
                        return collection1;
                    }
                    u.a(102);
                    throw null;
                }
                u.a(101);
                throw null;
            }
            u.a(100);
            throw null;
        }
        u.a(99);
        throw null;
    }

    public final w0 f(List list0, List list1) {
        if(list0 != null) {
            if(list1 != null) {
                if(list0.isEmpty()) {
                    w0 w00 = new w(null, this.c, this.a, this.b, null).newTypeCheckerState(true, true);
                    if(w00 != null) {
                        return w00;
                    }
                    u.a(44);
                    throw null;
                }
                HashMap hashMap0 = new HashMap();
                for(int v = 0; v < list0.size(); ++v) {
                    hashMap0.put(((v0)list0.get(v)).getTypeConstructor(), ((v0)list1.get(v)).getTypeConstructor());
                }
                w0 w01 = new w(hashMap0, this.c, this.a, this.b, null).newTypeCheckerState(true, true);
                if(w01 != null) {
                    return w01;
                }
                u.a(45);
                throw null;
            }
            u.a(43);
            throw null;
        }
        u.a(42);
        throw null;
    }

    public static Set filterOutOverridden(Set set0) {
        if(set0 != null) {
            if(!set0.isEmpty()) {
                Object object0 = set0.iterator().next();
                return DescriptorUtilsKt.isTypeRefinementEnabled(DescriptorUtilsKt.getModule(((m)object0))) ? u.filterOverrides(set0, true, null, new kotlin.reflect.jvm.internal.impl.resolve.m()) : u.filterOverrides(set0, false, null, new kotlin.reflect.jvm.internal.impl.resolve.m());  // 初始化器: Ljava/lang/Object;-><init>()V / 初始化器: Ljava/lang/Object;-><init>()V
            }
            return u.filterOverrides(set0, false, null, new kotlin.reflect.jvm.internal.impl.resolve.m());  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        u.a(8);
        throw null;
    }

    public static Set filterOverrides(Set set0, boolean z, a a0, U7.p p0) {
        if(set0 != null) {
            if(p0 != null) {
                if(set0.size() <= 1) {
                    return set0;
                }
                Set set1 = new LinkedHashSet();
                Iterator iterator0 = set0.iterator();
            label_6:
                while(iterator0.hasNext()) {
                    Object object0 = iterator0.next();
                    if(a0 != null) {
                        a0.invoke();
                    }
                    Iterator iterator1 = set1.iterator();
                    while(iterator1.hasNext()) {
                        Object object1 = iterator1.next();
                        Pair pair0 = (Pair)p0.invoke(object0, object1);
                        b b0 = (b)pair0.component1();
                        b b1 = (b)pair0.component2();
                        if(u.overrides(b0, b1, z, true)) {
                            iterator1.remove();
                        }
                        else {
                            if(u.overrides(b1, b0, z, true)) {
                                continue label_6;
                            }
                            if(false) {
                                break;
                            }
                        }
                    }
                    set1.add(object0);
                }
                return set1;
            }
            u.a(10);
            throw null;
        }
        u.a(9);
        throw null;
    }

    public static G findMaxVisibility(Collection collection0) {
        G g1;
        G g0;
        if(collection0 != null) {
            if(collection0.isEmpty()) {
                return F.DEFAULT_VISIBILITY;
            }
            Iterator iterator0 = collection0.iterator();
            do {
                g0 = null;
            label_5:
                if(!iterator0.hasNext()) {
                    goto label_14;
                }
                Object object0 = iterator0.next();
                g1 = ((c)object0).getVisibility();
                if(g0 == null) {
                    g0 = g1;
                    goto label_5;
                }
                Integer integer0 = F.compare(g1, g0);
            }
            while(integer0 == null);
            if(((int)integer0) <= 0) {
                goto label_5;
            }
            g0 = g1;
            goto label_5;
        label_14:
            if(g0 == null) {
                return null;
            }
            for(Object object1: collection0) {
                Integer integer1 = F.compare(g0, ((c)object1).getVisibility());
                if(integer1 == null || ((int)integer1) < 0) {
                    return null;
                }
                if(false) {
                    break;
                }
            }
            return g0;
        }
        u.a(109);
        throw null;
    }

    public static boolean g(b b0, L l0, b b1, L l1, w0 w00) {
        if(b0 != null) {
            if(l0 != null) {
                if(b1 != null) {
                    if(l1 != null) {
                        if(w00 != null) {
                            U0 u00 = l0.unwrap();
                            U0 u01 = l1.unwrap();
                            return h.INSTANCE.isSubtypeOf(w00, u00, u01);
                        }
                        u.a(77);
                        throw null;
                    }
                    u.a(76);
                    throw null;
                }
                u.a(75);
                throw null;
            }
            u.a(74);
            throw null;
        }
        u.a(73);
        throw null;
    }

    public void generateOverridesInFunctionGroup(kotlin.reflect.jvm.internal.impl.name.i i0, Collection collection0, Collection collection1, f f0, kotlin.reflect.jvm.internal.impl.resolve.k k0) {
        boolean z;
        if(i0 != null) {
            if(collection0 != null) {
                if(collection1 != null) {
                    if(f0 != null) {
                        if(k0 != null) {
                            LinkedHashSet linkedHashSet0 = new LinkedHashSet(collection0);
                            Iterator iterator0 = collection1.iterator();
                            while(true) {
                                z = true;
                                if(!iterator0.hasNext()) {
                                    goto label_44;
                                }
                                Object object0 = iterator0.next();
                                c c0 = (c)object0;
                                if(c0 == null) {
                                    u.a(59);
                                    throw null;
                                }
                                if(collection0 == null) {
                                    u.a(60);
                                    throw null;
                                }
                                if(f0 == null) {
                                    u.a(61);
                                    throw null;
                                }
                                if(k0 == null) {
                                    break;
                                }
                                ArrayList arrayList0 = new ArrayList(collection0.size());
                                t t0 = t.create();
                                for(Object object1: collection0) {
                                    c c1 = (c)object1;
                                    OverridingUtil.OverrideCompatibilityInfo.Result overridingUtil$OverrideCompatibilityInfo$Result0 = this.isOverridableBy(c1, c0, f0).getResult();
                                    boolean z1 = u.isVisibleForOverride(c0, c1, false);
                                    switch(s.b[overridingUtil$OverrideCompatibilityInfo$Result0.ordinal()]) {
                                        case 1: {
                                            if(z1) {
                                                t0.add(c1);
                                            }
                                            arrayList0.add(c1);
                                            continue;
                                        }
                                        case 2: {
                                            if(z1) {
                                                k0.overrideConflict(c1, c0);
                                            }
                                            break;
                                        }
                                        default: {
                                            continue;
                                        }
                                    }
                                    arrayList0.add(c1);
                                }
                                k0.setOverriddenDescriptors(c0, t0);
                                linkedHashSet0.removeAll(arrayList0);
                            }
                            u.a(62);
                            throw null;
                        label_44:
                            if(f0 != null) {
                                if(k0 != null) {
                                    if(linkedHashSet0.size() >= 2) {
                                        Object object2 = linkedHashSet0.iterator().next();
                                        z = s0.all(linkedHashSet0, new n(((c)object2).getContainingDeclaration()));
                                    }
                                    if(z) {
                                        for(Object object3: linkedHashSet0) {
                                            u.e(Collections.singleton(((c)object3)), f0, k0);
                                        }
                                        return;
                                    }
                                    LinkedList linkedList0 = new LinkedList(linkedHashSet0);
                                    while(!linkedList0.isEmpty()) {
                                        c c2 = z.findMemberWithMaxVisibility(linkedList0);
                                        if(c2 != null) {
                                            u.e(u.extractMembersOverridableInBothWays(c2, linkedList0, new q(), new r(k0, c2)), f0, k0);  // 初始化器: Ljava/lang/Object;-><init>()V
                                            continue;
                                        }
                                        u.a(104);
                                        throw null;
                                    }
                                    return;
                                }
                                u.a(66);
                                throw null;
                            }
                            u.a(0x40);
                            throw null;
                        }
                        u.a(56);
                        throw null;
                    }
                    u.a(55);
                    throw null;
                }
                u.a(54);
                throw null;
            }
            u.a(53);
            throw null;
        }
        u.a(52);
        throw null;
    }

    public static kotlin.reflect.jvm.internal.impl.resolve.t getBasicOverridabilityProblem(b b0, b b1) {
        kotlin.reflect.jvm.internal.impl.resolve.t t0;
        int v = 0;
        if(b0 != null) {
            if(b1 != null) {
                if(b0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.L && !(b1 instanceof kotlin.reflect.jvm.internal.impl.descriptors.L) || b0 instanceof h0 && !(b1 instanceof h0)) {
                    return kotlin.reflect.jvm.internal.impl.resolve.t.incompatible("Member kind mismatch");
                }
                if(!(b0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.L) && !(b0 instanceof h0)) {
                    throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + b0);
                }
                if(!b0.getName().equals(b1.getName())) {
                    return kotlin.reflect.jvm.internal.impl.resolve.t.incompatible("Name mismatch");
                }
                int v1 = b0.getExtensionReceiverParameter() == null ? 1 : 0;
                if(b1.getExtensionReceiverParameter() == null) {
                    v = 1;
                }
                if(v1 != v) {
                    t0 = kotlin.reflect.jvm.internal.impl.resolve.t.incompatible("Receiver presence mismatch");
                    return t0 == null ? null : t0;
                }
                t0 = b0.getValueParameters().size() == b1.getValueParameters().size() ? null : kotlin.reflect.jvm.internal.impl.resolve.t.incompatible("Value parameter number mismatch");
                return t0 == null ? null : t0;
            }
            u.a(41);
            throw null;
        }
        u.a(40);
        throw null;
    }

    public static OverridingUtil.OverrideCompatibilityInfo.Result getBothWaysOverridability(b b0, b b1) {
        OverridingUtil.OverrideCompatibilityInfo.Result overridingUtil$OverrideCompatibilityInfo$Result0 = u.DEFAULT.isOverridableBy(b1, b0, null).getResult();
        OverridingUtil.OverrideCompatibilityInfo.Result overridingUtil$OverrideCompatibilityInfo$Result1 = u.DEFAULT.isOverridableBy(b0, b1, null).getResult();
        OverridingUtil.OverrideCompatibilityInfo.Result overridingUtil$OverrideCompatibilityInfo$Result2 = OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE;
        if(overridingUtil$OverrideCompatibilityInfo$Result0 != overridingUtil$OverrideCompatibilityInfo$Result2 || overridingUtil$OverrideCompatibilityInfo$Result1 != overridingUtil$OverrideCompatibilityInfo$Result2) {
            return overridingUtil$OverrideCompatibilityInfo$Result0 == OverridingUtil.OverrideCompatibilityInfo.Result.CONFLICT || overridingUtil$OverrideCompatibilityInfo$Result1 == OverridingUtil.OverrideCompatibilityInfo.Result.CONFLICT ? OverridingUtil.OverrideCompatibilityInfo.Result.CONFLICT : OverridingUtil.OverrideCompatibilityInfo.Result.INCOMPATIBLE;
        }
        return overridingUtil$OverrideCompatibilityInfo$Result2;
    }

    public static Set getOverriddenDeclarations(c c0) {
        if(c0 != null) {
            Set set0 = new LinkedHashSet();
            u.c(c0, ((LinkedHashSet)set0));
            return set0;
        }
        u.a(15);
        throw null;
    }

    public static boolean h(b b0, b b1) {
        if(b0 != null) {
            if(b1 != null) {
                Integer integer0 = F.compare(b0.getVisibility(), b1.getVisibility());
                return integer0 == null || ((int)integer0) >= 0;
            }
            u.a(70);
            throw null;
        }
        u.a(69);
        throw null;
    }

    public static boolean isMoreSpecific(b b0, b b1) {
        if(b0 != null) {
            if(b1 != null) {
                L l0 = b0.getReturnType();
                L l1 = b1.getReturnType();
                if(!u.h(b0, b1)) {
                    return false;
                }
                List list0 = b0.getTypeParameters();
                List list1 = b1.getTypeParameters();
                w0 w00 = u.DEFAULT.f(list0, list1);
                if(b0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.L) {
                    return u.g(b0, l0, b1, l1, w00);
                }
                if(!(b0 instanceof h0)) {
                    throw new IllegalArgumentException("Unexpected callable: " + b0.getClass());
                }
                kotlin.reflect.jvm.internal.impl.descriptors.j0 j00 = ((h0)b0).getSetter();
                kotlin.reflect.jvm.internal.impl.descriptors.j0 j01 = ((h0)b1).getSetter();
                if(!(j00 == null || j01 == null ? true : u.h(j00, j01))) {
                    return false;
                }
                if(((h0)b0).isVar() && ((h0)b1).isVar()) {
                    U0 u00 = l0.unwrap();
                    U0 u01 = l1.unwrap();
                    return h.INSTANCE.equalTypes(w00, u00, u01);
                }
                return (((h0)b0).isVar() || !((h0)b1).isVar()) && u.g(b0, l0, b1, l1, w00);
            }
            u.a(68);
            throw null;
        }
        u.a(67);
        throw null;
    }

    public kotlin.reflect.jvm.internal.impl.resolve.t isOverridableBy(b b0, b b1, f f0) {
        if(b0 != null) {
            if(b1 != null) {
                kotlin.reflect.jvm.internal.impl.resolve.t t0 = this.isOverridableBy(b0, b1, f0, false);
                if(t0 != null) {
                    return t0;
                }
                u.a(21);
                throw null;
            }
            u.a(20);
            throw null;
        }
        u.a(19);
        throw null;
    }

    public kotlin.reflect.jvm.internal.impl.resolve.t isOverridableBy(b b0, b b1, f f0, boolean z) {
        if(b0 != null) {
            if(b1 != null) {
                kotlin.reflect.jvm.internal.impl.resolve.t t0 = this.isOverridableByWithoutExternalConditions(b0, b1, z);
                boolean z1 = t0.getResult() == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE;
                List list0 = u.d;
                for(Object object0: list0) {
                    kotlin.reflect.jvm.internal.impl.resolve.g g0 = (kotlin.reflect.jvm.internal.impl.resolve.g)object0;
                    if(g0.getContract() != ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY && (!z1 || g0.getContract() != ExternalOverridabilityCondition.Contract.SUCCESS_ONLY)) {
                        switch(s.a[g0.isOverridable(b0, b1, f0).ordinal()]) {
                            case 1: {
                                z1 = true;
                                break;
                            }
                            case 2: {
                                kotlin.reflect.jvm.internal.impl.resolve.t t1 = kotlin.reflect.jvm.internal.impl.resolve.t.conflict("External condition failed");
                                if(t1 != null) {
                                    return t1;
                                }
                                u.a(24);
                                throw null;
                            }
                            case 3: {
                                kotlin.reflect.jvm.internal.impl.resolve.t t2 = kotlin.reflect.jvm.internal.impl.resolve.t.incompatible("External condition");
                                if(t2 != null) {
                                    return t2;
                                }
                                u.a(25);
                                throw null;
                            }
                        }
                    }
                }
                if(!z1) {
                    return t0;
                }
                for(Object object1: list0) {
                    kotlin.reflect.jvm.internal.impl.resolve.g g1 = (kotlin.reflect.jvm.internal.impl.resolve.g)object1;
                    if(g1.getContract() != ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY) {
                        continue;
                    }
                    switch(s.a[g1.isOverridable(b0, b1, f0).ordinal()]) {
                        case 1: {
                            throw new IllegalStateException("Contract violation in " + g1.getClass().getName() + " condition. It\'s not supposed to end with success");
                        }
                        case 2: {
                            kotlin.reflect.jvm.internal.impl.resolve.t t3 = kotlin.reflect.jvm.internal.impl.resolve.t.conflict("External condition failed");
                            if(t3 != null) {
                                return t3;
                            }
                            u.a(27);
                            throw null;
                        }
                        case 3: {
                            break;
                        }
                        default: {
                            continue;
                        }
                    }
                    kotlin.reflect.jvm.internal.impl.resolve.t t4 = kotlin.reflect.jvm.internal.impl.resolve.t.incompatible("External condition");
                    if(t4 != null) {
                        return t4;
                    }
                    u.a(28);
                    throw null;
                }
                kotlin.reflect.jvm.internal.impl.resolve.t t5 = kotlin.reflect.jvm.internal.impl.resolve.t.success();
                if(t5 != null) {
                    return t5;
                }
                u.a(29);
                throw null;
            }
            u.a(23);
            throw null;
        }
        u.a(22);
        throw null;
    }

    public kotlin.reflect.jvm.internal.impl.resolve.t isOverridableByWithoutExternalConditions(b b0, b b1, boolean z) {
        if(b0 != null) {
            if(b1 != null) {
                kotlin.reflect.jvm.internal.impl.resolve.t t0 = u.getBasicOverridabilityProblem(b0, b1);
                if(t0 != null) {
                    return t0;
                }
                ArrayList arrayList0 = u.d(b0);
                ArrayList arrayList1 = u.d(b1);
                List list0 = b0.getTypeParameters();
                List list1 = b1.getTypeParameters();
                int v = 0;
                if(list0.size() != list1.size()) {
                    while(v < arrayList0.size()) {
                        L l0 = (L)arrayList0.get(v);
                        L l1 = (L)arrayList1.get(v);
                        if(!((kotlin.reflect.jvm.internal.impl.types.checker.q)kotlin.reflect.jvm.internal.impl.types.checker.h.DEFAULT).equalTypes(l0, l1)) {
                            kotlin.reflect.jvm.internal.impl.resolve.t t1 = kotlin.reflect.jvm.internal.impl.resolve.t.incompatible("Type parameter number mismatch");
                            if(t1 != null) {
                                return t1;
                            }
                            u.a(33);
                            throw null;
                        }
                        ++v;
                    }
                    kotlin.reflect.jvm.internal.impl.resolve.t t2 = kotlin.reflect.jvm.internal.impl.resolve.t.conflict("Type parameter number mismatch");
                    if(t2 != null) {
                        return t2;
                    }
                    u.a(34);
                    throw null;
                }
                w0 w00 = this.f(list0, list1);
                int v1 = 0;
                while(v1 < list0.size()) {
                    v0 v00 = (v0)list0.get(v1);
                    v0 v01 = (v0)list1.get(v1);
                    if(v00 != null) {
                        if(v01 != null) {
                            List list2 = v00.getUpperBounds();
                            ArrayList arrayList2 = new ArrayList(v01.getUpperBounds());
                            if(list2.size() == arrayList2.size()) {
                                Iterator iterator0 = list2.iterator();
                            label_38:
                                while(iterator0.hasNext()) {
                                    Object object0 = iterator0.next();
                                    ListIterator listIterator0 = arrayList2.listIterator();
                                    while(true) {
                                        if(!listIterator0.hasNext()) {
                                            goto label_47;
                                        }
                                        if(!u.b(((L)object0), ((L)listIterator0.next()), w00)) {
                                            continue;
                                        }
                                        listIterator0.remove();
                                        continue label_38;
                                    }
                                }
                                ++v1;
                                continue;
                            }
                        label_47:
                            kotlin.reflect.jvm.internal.impl.resolve.t t3 = kotlin.reflect.jvm.internal.impl.resolve.t.incompatible("Type parameter bounds mismatch");
                            if(t3 != null) {
                                return t3;
                            }
                            u.a(35);
                            throw null;
                        }
                        u.a(50);
                        throw null;
                    }
                    u.a(49);
                    throw null;
                }
                while(v < arrayList0.size()) {
                    if(!u.b(((L)arrayList0.get(v)), ((L)arrayList1.get(v)), w00)) {
                        kotlin.reflect.jvm.internal.impl.resolve.t t4 = kotlin.reflect.jvm.internal.impl.resolve.t.incompatible("Value parameter type mismatch");
                        if(t4 != null) {
                            return t4;
                        }
                        u.a(36);
                        throw null;
                    }
                    ++v;
                }
                if(b0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.L && b1 instanceof kotlin.reflect.jvm.internal.impl.descriptors.L && ((kotlin.reflect.jvm.internal.impl.descriptors.L)b0).isSuspend() != ((kotlin.reflect.jvm.internal.impl.descriptors.L)b1).isSuspend()) {
                    kotlin.reflect.jvm.internal.impl.resolve.t t5 = kotlin.reflect.jvm.internal.impl.resolve.t.conflict("Incompatible suspendability");
                    if(t5 != null) {
                        return t5;
                    }
                    u.a(37);
                    throw null;
                }
                if(z) {
                    L l2 = b0.getReturnType();
                    L l3 = b1.getReturnType();
                    if(l2 != null && l3 != null && (!N.isError(l3) || !N.isError(l2))) {
                        U0 u00 = l3.unwrap();
                        U0 u01 = l2.unwrap();
                        if(!h.INSTANCE.isSubtypeOf(w00, u00, u01)) {
                            kotlin.reflect.jvm.internal.impl.resolve.t t6 = kotlin.reflect.jvm.internal.impl.resolve.t.conflict("Return type mismatch");
                            if(t6 != null) {
                                return t6;
                            }
                            u.a(38);
                            throw null;
                        }
                    }
                }
                kotlin.reflect.jvm.internal.impl.resolve.t t7 = kotlin.reflect.jvm.internal.impl.resolve.t.success();
                if(t7 != null) {
                    return t7;
                }
                u.a(39);
                throw null;
            }
            u.a(0x1F);
            throw null;
        }
        u.a(30);
        throw null;
    }

    public static boolean isVisibleForOverride(O o0, O o1, boolean z) {
        if(o0 != null) {
            if(o1 != null) {
                return !F.isPrivate(o1.getVisibility()) && F.isVisibleIgnoringReceiver(o1, o0, z);
            }
            u.a(58);
            throw null;
        }
        u.a(57);
        throw null;
    }

    public static boolean overrides(b b0, b b1, boolean z, boolean z1) {
        if(b0 != null) {
            if(b1 != null) {
                if(!b0.equals(b1)) {
                    b b2 = b0.getOriginal();
                    b b3 = b1.getOriginal();
                    if(DescriptorEquivalenceForOverrides.INSTANCE.areEquivalent(b2, b3, z, z1)) {
                        return true;
                    }
                }
                b b4 = b1.getOriginal();
                for(Object object0: kotlin.reflect.jvm.internal.impl.resolve.f.getAllOverriddenDescriptors(b0)) {
                    if(DescriptorEquivalenceForOverrides.INSTANCE.areEquivalent(b4, ((b)object0), z, z1)) {
                        return true;
                    }
                    if(false) {
                        break;
                    }
                }
                return false;
            }
            u.a(14);
            throw null;
        }
        u.a(13);
        throw null;
    }

    public static void resolveUnknownVisibilityForMember(c c0, U7.l l0) {
        G g1;
        if(c0 != null) {
            for(Object object0: c0.getOverriddenDescriptors()) {
                c c1 = (c)object0;
                if(c1.getVisibility() == F.INHERITED) {
                    u.resolveUnknownVisibilityForMember(c1, l0);
                }
            }
            if(c0.getVisibility() != F.INHERITED) {
                return;
            }
            Collection collection0 = c0.getOverriddenDescriptors();
            G g0 = u.findMaxVisibility(collection0);
            if(g0 == null) {
                g0 = null;
            }
            else if(c0.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
                for(Object object1: collection0) {
                    if(((c)object1).getModality() != Modality.ABSTRACT && !((c)object1).getVisibility().equals(g0)) {
                        g0 = null;
                        break;
                    }
                }
            }
            else {
                g0 = g0.normalize();
            }
            if(g0 == null) {
                if(l0 != null) {
                    l0.invoke(c0);
                }
                g1 = F.PUBLIC;
            }
            else {
                g1 = g0;
            }
            if(c0 instanceof X) {
                ((X)c0).setVisibility(g1);
                for(Object object2: ((h0)c0).getAccessors()) {
                    u.resolveUnknownVisibilityForMember(((g0)object2), (g0 == null ? null : l0));
                }
                return;
            }
            if(c0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.impl.F) {
                ((kotlin.reflect.jvm.internal.impl.descriptors.impl.F)c0).setVisibility(g1);
                return;
            }
            ((V)c0).setVisibility(g1);
            if(g1 != ((V)c0).getCorrespondingProperty().getVisibility()) {
                ((V)c0).setDefault(false);
            }
            return;
        }
        u.a(107);
        throw null;
    }

    public static Object selectMostSpecificMember(Collection collection0, U7.l l0) {
        if(collection0 != null) {
            if(l0 != null) {
                if(collection0.size() == 1) {
                    Object object0 = s0.first(collection0);
                    if(object0 != null) {
                        return object0;
                    }
                    u.a(80);
                    throw null;
                }
                ArrayList arrayList0 = new ArrayList(2);
                List list0 = s0.map(collection0, l0);
                Object object1 = s0.first(collection0);
                b b0 = (b)l0.invoke(object1);
                for(Object object2: collection0) {
                    b b1 = (b)l0.invoke(object2);
                    if(b1 != null) {
                        if(list0 != null) {
                            for(Object object3: list0) {
                                if(u.isMoreSpecific(b1, ((b)object3))) {
                                    continue;
                                }
                                goto label_24;
                            }
                            arrayList0.add(object2);
                        label_24:
                            if(!u.isMoreSpecific(b1, b0) || u.isMoreSpecific(b0, b1)) {
                                continue;
                            }
                            object1 = object2;
                            continue;
                        }
                        u.a(72);
                        throw null;
                    }
                    u.a(71);
                    throw null;
                }
                if(arrayList0.isEmpty()) {
                    if(object1 != null) {
                        return object1;
                    }
                    u.a(81);
                    throw null;
                }
                if(arrayList0.size() == 1) {
                    Object object4 = s0.first(arrayList0);
                    if(object4 != null) {
                        return object4;
                    }
                    u.a(82);
                    throw null;
                }
                Object object5 = null;
                for(Object object6: arrayList0) {
                    if(!I.isFlexible(((b)l0.invoke(object6)).getReturnType())) {
                        object5 = object6;
                        break;
                    }
                }
                if(object5 != null) {
                    return object5;
                }
                Object object7 = s0.first(arrayList0);
                if(object7 != null) {
                    return object7;
                }
                u.a(84);
                throw null;
            }
            u.a(0x4F);
            throw null;
        }
        u.a(78);
        throw null;
    }
}

