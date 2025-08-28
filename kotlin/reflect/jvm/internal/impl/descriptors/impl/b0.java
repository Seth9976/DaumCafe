package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.K;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.p;

public class b0 extends F implements m0 {
    public b0(m m0, m0 m00, i i0, kotlin.reflect.jvm.internal.impl.name.i i1, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, o0 o00) {
        if(m0 != null) {
            if(i0 != null) {
                if(i1 != null) {
                    if(callableMemberDescriptor$Kind0 != null) {
                        if(o00 != null) {
                            super(m0, m00, callableMemberDescriptor$Kind0, i1, i0, o00);
                            return;
                        }
                        b0.a(4);
                        throw null;
                    }
                    b0.a(3);
                    throw null;
                }
                b0.a(2);
                throw null;
            }
            b0.a(1);
            throw null;
        }
        b0.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F
    public static void a(int v) {
        IllegalStateException illegalStateException0;
        int v1;
        String s;
        switch(v) {
            case 13: 
            case 18: 
            case 23: 
            case 24: 
            case 29: 
            case 30: {
                s = "@NotNull method %s.%s must not return null";
                break;
            }
            default: {
                s = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
            }
        }
        switch(v) {
            case 13: 
            case 18: 
            case 23: 
            case 24: 
            case 29: 
            case 30: {
                v1 = 2;
                break;
            }
            default: {
                v1 = 3;
            }
        }
        Object[] arr_object = new Object[v1];
        switch(v) {
            case 2: 
            case 7: {
                arr_object[0] = "name";
                break;
            }
            case 14: 
            case 19: {
                arr_object[0] = "contextReceiverParameters";
                break;
            }
            case 10: 
            case 15: 
            case 20: {
                arr_object[0] = "typeParameters";
                break;
            }
            case 11: 
            case 16: 
            case 21: {
                arr_object[0] = "unsubstitutedValueParameters";
                break;
            }
            case 12: 
            case 17: 
            case 22: {
                arr_object[0] = "visibility";
                break;
            }
            case 25: {
                arr_object[0] = "newOwner";
                break;
            }
            case 3: 
            case 8: 
            case 26: {
                arr_object[0] = "kind";
                break;
            }
            case 1: 
            case 6: 
            case 27: {
                arr_object[0] = "annotations";
                break;
            }
            case 4: 
            case 9: 
            case 28: {
                arr_object[0] = "source";
                break;
            }
            case 13: 
            case 18: 
            case 23: 
            case 24: 
            case 29: 
            case 30: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                break;
            }
            default: {
                arr_object[0] = "containingDeclaration";
            }
        }
        switch(v) {
            case 13: 
            case 18: 
            case 23: {
                arr_object[1] = "initialize";
                break;
            }
            case 24: {
                arr_object[1] = "getOriginal";
                break;
            }
            case 29: {
                arr_object[1] = "copy";
                break;
            }
            case 30: {
                arr_object[1] = "newCopyBuilder";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
            }
        }
        switch(v) {
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: {
                arr_object[2] = "create";
                break;
            }
            case 10: 
            case 11: 
            case 12: 
            case 14: 
            case 15: 
            case 16: 
            case 17: 
            case 19: 
            case 20: 
            case 21: 
            case 22: {
                arr_object[2] = "initialize";
                break;
            }
            case 25: 
            case 26: 
            case 27: 
            case 28: {
                arr_object[2] = "createSubstitutedCopy";
                break;
            }
            case 13: 
            case 18: 
            case 23: 
            case 24: 
            case 29: 
            case 30: {
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s1 = String.format(s, arr_object);
        switch(v) {
            case 13: 
            case 18: 
            case 23: 
            case 24: 
            case 29: 
            case 30: {
                illegalStateException0 = new IllegalStateException(s1);
                break;
            }
            default: {
                illegalStateException0 = new IllegalArgumentException(s1);
            }
        }
        throw illegalStateException0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F
    public L copy(m m0, Modality modality0, G g0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, boolean z) {
        return this.copy(m0, modality0, g0, callableMemberDescriptor$Kind0, z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.m0
    public c copy(m m0, Modality modality0, G g0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, boolean z) {
        return this.copy(m0, modality0, g0, callableMemberDescriptor$Kind0, z);
    }

    public m0 copy(m m0, Modality modality0, G g0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, boolean z) {
        m0 m00 = (m0)super.copy(m0, modality0, g0, callableMemberDescriptor$Kind0, z);
        if(m00 != null) {
            return m00;
        }
        b0.a(29);
        throw null;
    }

    public static b0 create(m m0, i i0, kotlin.reflect.jvm.internal.impl.name.i i1, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, o0 o00) {
        if(m0 != null) {
            if(i0 != null) {
                if(i1 != null) {
                    if(callableMemberDescriptor$Kind0 != null) {
                        if(o00 != null) {
                            return new b0(m0, null, i0, i1, callableMemberDescriptor$Kind0, o00);
                        }
                        b0.a(9);
                        throw null;
                    }
                    b0.a(8);
                    throw null;
                }
                b0.a(7);
                throw null;
            }
            b0.a(6);
            throw null;
        }
        b0.a(5);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F
    public F createSubstitutedCopy(m m0, L l0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, kotlin.reflect.jvm.internal.impl.name.i i0, i i1, o0 o00) {
        if(m0 != null) {
            if(callableMemberDescriptor$Kind0 != null) {
                if(i1 != null) {
                    return i0 == null ? new b0(m0, ((m0)l0), i1, this.getName(), callableMemberDescriptor$Kind0, o00) : new b0(m0, ((m0)l0), i1, i0, callableMemberDescriptor$Kind0, o00);
                }
                b0.a(27);
                throw null;
            }
            b0.a(26);
            throw null;
        }
        b0.a(25);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.m0
    public L getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.m0
    public b getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.m0
    public c getOriginal() {
        return this.getOriginal();
    }

    public m0 getOriginal() {
        m0 m00 = (m0)super.getOriginal();
        if(m00 != null) {
            return m00;
        }
        b0.a(24);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.m0
    public m getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F
    public p getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F
    public F initialize(k0 k00, k0 k01, List list0, List list1, List list2, kotlin.reflect.jvm.internal.impl.types.L l0, Modality modality0, G g0) {
        return this.initialize(k00, k01, list0, list1, list2, l0, modality0, g0);
    }

    public b0 initialize(k0 k00, k0 k01, List list0, List list1, List list2, kotlin.reflect.jvm.internal.impl.types.L l0, Modality modality0, G g0) {
        if(list0 != null) {
            if(list1 != null) {
                if(list2 != null) {
                    if(g0 != null) {
                        b0 b00 = this.initialize(k00, k01, list0, list1, list2, l0, modality0, g0, null);
                        if(b00 != null) {
                            return b00;
                        }
                        b0.a(18);
                        throw null;
                    }
                    b0.a(17);
                    throw null;
                }
                b0.a(16);
                throw null;
            }
            b0.a(15);
            throw null;
        }
        b0.a(14);
        throw null;
    }

    public b0 initialize(k0 k00, k0 k01, List list0, List list1, List list2, kotlin.reflect.jvm.internal.impl.types.L l0, Modality modality0, G g0, Map map0) {
        if(list0 != null) {
            if(list1 != null) {
                if(list2 != null) {
                    if(g0 != null) {
                        super.initialize(k00, k01, list0, list1, list2, l0, modality0, g0);
                        if(map0 != null && !map0.isEmpty()) {
                            this.E = new LinkedHashMap(map0);
                        }
                        return this;
                    }
                    b0.a(22);
                    throw null;
                }
                b0.a(21);
                throw null;
            }
            b0.a(20);
            throw null;
        }
        b0.a(19);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.m0
    public K newCopyBuilder() {
        K k0 = super.newCopyBuilder();
        if(k0 != null) {
            return k0;
        }
        b0.a(30);
        throw null;
    }
}

