package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.K;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.a;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.types.K0;

public final class E implements K {
    public K0 a;
    public m b;
    public Modality c;
    public G d;
    public L e;
    public CallableMemberDescriptor.Kind f;
    public List g;
    public final List h;
    public k0 i;
    public k0 j;
    public kotlin.reflect.jvm.internal.impl.types.L k;
    public i l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public List r;
    public kotlin.reflect.jvm.internal.impl.descriptors.annotations.i s;
    public boolean t;
    public final LinkedHashMap u;
    public Boolean v;
    public boolean w;
    public final F x;

    public E(F f0, K0 k00, m m0, Modality modality0, G g0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, List list0, List list1, k0 k01, kotlin.reflect.jvm.internal.impl.types.L l0, i i0) {
        if(k00 != null) {
            if(m0 != null) {
                if(modality0 != null) {
                    if(g0 != null) {
                        if(callableMemberDescriptor$Kind0 != null) {
                            if(list0 != null) {
                                if(list1 != null) {
                                    if(l0 != null) {
                                        this.x = f0;
                                        super();
                                        this.e = null;
                                        this.j = f0.k;
                                        this.m = true;
                                        this.n = false;
                                        this.o = false;
                                        this.p = false;
                                        this.q = f0.isHiddenToOvercomeSignatureClash();
                                        this.r = null;
                                        this.s = null;
                                        this.t = f0.isHiddenForResolutionEverywhereBesideSupercalls();
                                        this.u = new LinkedHashMap();
                                        this.v = null;
                                        this.w = false;
                                        this.a = k00;
                                        this.b = m0;
                                        this.c = modality0;
                                        this.d = g0;
                                        this.f = callableMemberDescriptor$Kind0;
                                        this.g = list0;
                                        this.h = list1;
                                        this.i = k01;
                                        this.k = l0;
                                        this.l = i0;
                                        return;
                                    }
                                    E.a(7);
                                    throw null;
                                }
                                E.a(6);
                                throw null;
                            }
                            E.a(5);
                            throw null;
                        }
                        E.a(4);
                        throw null;
                    }
                    E.a(3);
                    throw null;
                }
                E.a(2);
                throw null;
            }
            E.a(1);
            throw null;
        }
        E.a(0);
        throw null;
    }

    public static void a(int v) {
        IllegalArgumentException illegalArgumentException0;
        int v1;
        String s;
        switch(v) {
            case 9: 
            case 11: 
            case 13: 
            case 15: 
            case 16: 
            case 18: 
            case 20: 
            case 22: 
            case 24: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 30: 
            case 0x1F: 
            case 0x20: 
            case 33: 
            case 34: 
            case 36: 
            case 38: 
            case 40: 
            case 41: 
            case 42: {
                s = "@NotNull method %s.%s must not return null";
                break;
            }
            default: {
                s = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
            }
        }
        switch(v) {
            case 9: 
            case 11: 
            case 13: 
            case 15: 
            case 16: 
            case 18: 
            case 20: 
            case 22: 
            case 24: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 30: 
            case 0x1F: 
            case 0x20: 
            case 33: 
            case 34: 
            case 36: 
            case 38: 
            case 40: 
            case 41: 
            case 42: {
                v1 = 2;
                break;
            }
            default: {
                v1 = 3;
            }
        }
        Object[] arr_object = new Object[v1];
        switch(v) {
            case 1: {
                arr_object[0] = "newOwner";
                break;
            }
            case 2: {
                arr_object[0] = "newModality";
                break;
            }
            case 3: {
                arr_object[0] = "newVisibility";
                break;
            }
            case 5: {
                arr_object[0] = "newValueParameterDescriptors";
                break;
            }
            case 6: {
                arr_object[0] = "newContextReceiverParameters";
                break;
            }
            case 7: {
                arr_object[0] = "newReturnType";
                break;
            }
            case 8: {
                arr_object[0] = "owner";
                break;
            }
            case 10: {
                arr_object[0] = "modality";
                break;
            }
            case 12: {
                arr_object[0] = "visibility";
                break;
            }
            case 4: 
            case 14: {
                arr_object[0] = "kind";
                break;
            }
            case 17: {
                arr_object[0] = "name";
                break;
            }
            case 19: 
            case 21: {
                arr_object[0] = "parameters";
                break;
            }
            case 23: {
                arr_object[0] = "type";
                break;
            }
            case 25: {
                arr_object[0] = "contextReceiverParameters";
                break;
            }
            case 35: {
                arr_object[0] = "additionalAnnotations";
                break;
            }
            case 39: {
                arr_object[0] = "userDataKey";
                break;
            }
            case 9: 
            case 11: 
            case 13: 
            case 15: 
            case 16: 
            case 18: 
            case 20: 
            case 22: 
            case 24: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 30: 
            case 0x1F: 
            case 0x20: 
            case 33: 
            case 34: 
            case 36: 
            case 38: 
            case 40: 
            case 41: 
            case 42: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                break;
            }
            default: {
                arr_object[0] = "substitution";
            }
        }
        switch(v) {
            case 9: {
                arr_object[1] = "setOwner";
                break;
            }
            case 11: {
                arr_object[1] = "setModality";
                break;
            }
            case 13: {
                arr_object[1] = "setVisibility";
                break;
            }
            case 15: {
                arr_object[1] = "setKind";
                break;
            }
            case 16: {
                arr_object[1] = "setCopyOverrides";
                break;
            }
            case 18: {
                arr_object[1] = "setName";
                break;
            }
            case 20: {
                arr_object[1] = "setValueParameters";
                break;
            }
            case 22: {
                arr_object[1] = "setTypeParameters";
                break;
            }
            case 24: {
                arr_object[1] = "setReturnType";
                break;
            }
            case 26: {
                arr_object[1] = "setContextReceiverParameters";
                break;
            }
            case 27: {
                arr_object[1] = "setExtensionReceiverParameter";
                break;
            }
            case 28: {
                arr_object[1] = "setDispatchReceiverParameter";
                break;
            }
            case 29: {
                arr_object[1] = "setOriginal";
                break;
            }
            case 30: {
                arr_object[1] = "setSignatureChange";
                break;
            }
            case 0x1F: {
                arr_object[1] = "setPreserveSourceElement";
                break;
            }
            case 0x20: {
                arr_object[1] = "setDropOriginalInContainingParts";
                break;
            }
            case 33: {
                arr_object[1] = "setHiddenToOvercomeSignatureClash";
                break;
            }
            case 34: {
                arr_object[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                break;
            }
            case 36: {
                arr_object[1] = "setAdditionalAnnotations";
                break;
            }
            case 38: {
                arr_object[1] = "setSubstitution";
                break;
            }
            case 40: {
                arr_object[1] = "putUserData";
                break;
            }
            case 41: {
                arr_object[1] = "getSubstitution";
                break;
            }
            case 42: {
                arr_object[1] = "setJustForTypeSubstitution";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
            }
        }
        switch(v) {
            case 8: {
                arr_object[2] = "setOwner";
                break;
            }
            case 10: {
                arr_object[2] = "setModality";
                break;
            }
            case 12: {
                arr_object[2] = "setVisibility";
                break;
            }
            case 14: {
                arr_object[2] = "setKind";
                break;
            }
            case 17: {
                arr_object[2] = "setName";
                break;
            }
            case 19: {
                arr_object[2] = "setValueParameters";
                break;
            }
            case 21: {
                arr_object[2] = "setTypeParameters";
                break;
            }
            case 23: {
                arr_object[2] = "setReturnType";
                break;
            }
            case 25: {
                arr_object[2] = "setContextReceiverParameters";
                break;
            }
            case 35: {
                arr_object[2] = "setAdditionalAnnotations";
                break;
            }
            case 37: {
                arr_object[2] = "setSubstitution";
                break;
            }
            case 39: {
                arr_object[2] = "putUserData";
                break;
            }
            case 9: 
            case 11: 
            case 13: 
            case 15: 
            case 16: 
            case 18: 
            case 20: 
            case 22: 
            case 24: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 30: 
            case 0x1F: 
            case 0x20: 
            case 33: 
            case 34: 
            case 36: 
            case 38: 
            case 40: 
            case 41: 
            case 42: {
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s1 = String.format(s, arr_object);
        switch(v) {
            case 9: 
            case 11: 
            case 13: 
            case 15: 
            case 16: 
            case 18: 
            case 20: 
            case 22: 
            case 24: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 30: 
            case 0x1F: 
            case 0x20: 
            case 33: 
            case 34: 
            case 36: 
            case 38: 
            case 40: 
            case 41: 
            case 42: {
                illegalArgumentException0 = new IllegalStateException(s1);
                break;
            }
            default: {
                illegalArgumentException0 = new IllegalArgumentException(s1);
            }
        }
        throw illegalArgumentException0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public L build() {
        return this.x.b(this);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K putUserData(a a0, Object object0) {
        if(a0 != null) {
            this.u.put(a0, object0);
            return this;
        }
        E.a(39);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setAdditionalAnnotations(kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0) {
        return this.setAdditionalAnnotations(i0);
    }

    public E setAdditionalAnnotations(kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0) {
        if(i0 != null) {
            this.s = i0;
            return this;
        }
        E.a(35);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setCopyOverrides(boolean z) {
        return this.setCopyOverrides(z);
    }

    public E setCopyOverrides(boolean z) {
        this.m = z;
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setDispatchReceiverParameter(k0 k00) {
        return this.setDispatchReceiverParameter(k00);
    }

    public E setDispatchReceiverParameter(k0 k00) {
        this.j = k00;
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setDropOriginalInContainingParts() {
        return this.setDropOriginalInContainingParts();
    }

    public E setDropOriginalInContainingParts() {
        this.p = true;
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setExtensionReceiverParameter(k0 k00) {
        return this.setExtensionReceiverParameter(k00);
    }

    public E setExtensionReceiverParameter(k0 k00) {
        this.i = k00;
        return this;
    }

    public E setHasSynthesizedParameterNames(boolean z) {
        this.v = Boolean.valueOf(z);
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setHiddenForResolutionEverywhereBesideSupercalls() {
        return this.setHiddenForResolutionEverywhereBesideSupercalls();
    }

    public E setHiddenForResolutionEverywhereBesideSupercalls() {
        this.t = true;
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setHiddenToOvercomeSignatureClash() {
        return this.setHiddenToOvercomeSignatureClash();
    }

    public E setHiddenToOvercomeSignatureClash() {
        this.q = true;
        return this;
    }

    public E setJustForTypeSubstitution(boolean z) {
        this.w = z;
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setKind(CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0) {
        return this.setKind(callableMemberDescriptor$Kind0);
    }

    public E setKind(CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0) {
        if(callableMemberDescriptor$Kind0 != null) {
            this.f = callableMemberDescriptor$Kind0;
            return this;
        }
        E.a(14);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setModality(Modality modality0) {
        return this.setModality(modality0);
    }

    public E setModality(Modality modality0) {
        if(modality0 != null) {
            this.c = modality0;
            return this;
        }
        E.a(10);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setName(i i0) {
        return this.setName(i0);
    }

    public E setName(i i0) {
        if(i0 != null) {
            this.l = i0;
            return this;
        }
        E.a(17);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setOriginal(c c0) {
        return this.setOriginal(c0);
    }

    public E setOriginal(c c0) {
        this.e = (L)c0;
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setOwner(m m0) {
        return this.setOwner(m0);
    }

    public E setOwner(m m0) {
        if(m0 != null) {
            this.b = m0;
            return this;
        }
        E.a(8);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setPreserveSourceElement() {
        return this.setPreserveSourceElement();
    }

    public E setPreserveSourceElement() {
        this.o = true;
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setReturnType(kotlin.reflect.jvm.internal.impl.types.L l0) {
        return this.setReturnType(l0);
    }

    public E setReturnType(kotlin.reflect.jvm.internal.impl.types.L l0) {
        if(l0 != null) {
            this.k = l0;
            return this;
        }
        E.a(23);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setSignatureChange() {
        return this.setSignatureChange();
    }

    public E setSignatureChange() {
        this.n = true;
        return this;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setSubstitution(K0 k00) {
        return this.setSubstitution(k00);
    }

    public E setSubstitution(K0 k00) {
        if(k00 != null) {
            this.a = k00;
            return this;
        }
        E.a(37);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setTypeParameters(List list0) {
        return this.setTypeParameters(list0);
    }

    public E setTypeParameters(List list0) {
        if(list0 != null) {
            this.r = list0;
            return this;
        }
        E.a(21);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setValueParameters(List list0) {
        return this.setValueParameters(list0);
    }

    public E setValueParameters(List list0) {
        if(list0 != null) {
            this.g = list0;
            return this;
        }
        E.a(19);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.K
    public K setVisibility(G g0) {
        return this.setVisibility(g0);
    }

    public E setVisibility(G g0) {
        if(g0 != null) {
            this.d = g0;
            return this;
        }
        E.a(12);
        throw null;
    }
}

