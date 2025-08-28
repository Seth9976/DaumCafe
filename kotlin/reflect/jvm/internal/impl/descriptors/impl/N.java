package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.e;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.l;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.o;
import kotlin.reflect.jvm.internal.impl.descriptors.p;
import kotlin.reflect.jvm.internal.impl.name.k;
import kotlin.reflect.jvm.internal.impl.types.O0;

public class n extends F implements e {
    public final boolean F;

    public n(f f0, l l0, i i0, boolean z, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, o0 o00) {
        if(f0 != null) {
            if(i0 != null) {
                if(callableMemberDescriptor$Kind0 != null) {
                    if(o00 != null) {
                        super(f0, l0, callableMemberDescriptor$Kind0, k.INIT, i0, o00);
                        this.F = z;
                        return;
                    }
                    n.a(3);
                    throw null;
                }
                n.a(2);
                throw null;
            }
            n.a(1);
            throw null;
        }
        n.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F
    public static void a(int v) {
        Object[] arr_object = new Object[(v == 21 || v == 27 || (v == 15 || v == 16 || v == 17 || v == 18 || v == 19) ? 2 : 3)];
        switch(v) {
            case 12: {
                arr_object[0] = "typeParameterDescriptors";
                break;
            }
            case 10: 
            case 13: {
                arr_object[0] = "unsubstitutedValueParameters";
                break;
            }
            case 11: 
            case 14: {
                arr_object[0] = "visibility";
                break;
            }
            case 20: {
                arr_object[0] = "originalSubstitutor";
                break;
            }
            case 22: {
                arr_object[0] = "overriddenDescriptors";
                break;
            }
            case 23: {
                arr_object[0] = "newOwner";
                break;
            }
            case 2: 
            case 24: {
                arr_object[0] = "kind";
                break;
            }
            case 1: 
            case 5: 
            case 8: 
            case 25: {
                arr_object[0] = "annotations";
                break;
            }
            case 3: 
            case 6: 
            case 9: 
            case 26: {
                arr_object[0] = "source";
                break;
            }
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: 
            case 21: 
            case 27: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                break;
            }
            default: {
                arr_object[0] = "containingDeclaration";
            }
        }
        switch(v) {
            case 15: 
            case 16: {
                arr_object[1] = "calculateContextReceiverParameters";
                break;
            }
            case 17: {
                arr_object[1] = "getContainingDeclaration";
                break;
            }
            case 18: {
                arr_object[1] = "getConstructedClass";
                break;
            }
            case 19: {
                arr_object[1] = "getOriginal";
                break;
            }
            case 21: {
                arr_object[1] = "getOverriddenDescriptors";
                break;
            }
            case 27: {
                arr_object[1] = "copy";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
            }
        }
        switch(v) {
            case 4: 
            case 5: 
            case 6: {
                arr_object[2] = "create";
                break;
            }
            case 7: 
            case 8: 
            case 9: {
                arr_object[2] = "createSynthesized";
                break;
            }
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: {
                arr_object[2] = "initialize";
                break;
            }
            case 20: {
                arr_object[2] = "substitute";
                break;
            }
            case 22: {
                arr_object[2] = "setOverriddenDescriptors";
                break;
            }
            case 23: 
            case 24: 
            case 25: 
            case 26: {
                arr_object[2] = "createSubstitutedCopy";
                break;
            }
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: 
            case 21: 
            case 27: {
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s = String.format((v == 21 || v == 27 || (v == 15 || v == 16 || v == 17 || v == 18 || v == 19) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 21 || v == 27 || (v == 15 || v == 16 || v == 17 || v == 18 || v == 19) ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.e
    public Object accept(o o0, Object object0) {
        return o0.visitConstructorDescriptor(this, object0);
    }

    public k0 calculateDispatchReceiverParameter() {
        f f0 = this.getContainingDeclaration();
        if(f0.isInner()) {
            m m0 = f0.getContainingDeclaration();
            return m0 instanceof f ? ((f)m0).getThisAsReceiverParameter() : null;
        }
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F
    public L copy(m m0, Modality modality0, G g0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, boolean z) {
        return this.copy(m0, modality0, g0, callableMemberDescriptor$Kind0, z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.e
    public c copy(m m0, Modality modality0, G g0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, boolean z) {
        return this.copy(m0, modality0, g0, callableMemberDescriptor$Kind0, z);
    }

    public e copy(m m0, Modality modality0, G g0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, boolean z) {
        e e0 = (e)super.copy(m0, modality0, g0, callableMemberDescriptor$Kind0, z);
        if(e0 != null) {
            return e0;
        }
        n.a(27);
        throw null;
    }

    public static n create(f f0, i i0, boolean z, o0 o00) {
        if(f0 != null) {
            if(i0 != null) {
                if(o00 != null) {
                    return new n(f0, null, i0, z, CallableMemberDescriptor.Kind.DECLARATION, o00);
                }
                n.a(6);
                throw null;
            }
            n.a(5);
            throw null;
        }
        n.a(4);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F
    public F createSubstitutedCopy(m m0, L l0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, kotlin.reflect.jvm.internal.impl.name.i i0, i i1, o0 o00) {
        return this.createSubstitutedCopy(m0, l0, callableMemberDescriptor$Kind0, i0, i1, o00);
    }

    public n createSubstitutedCopy(m m0, L l0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, kotlin.reflect.jvm.internal.impl.name.i i0, i i1, o0 o00) {
        if(m0 != null) {
            if(callableMemberDescriptor$Kind0 != null) {
                if(i1 != null) {
                    CallableMemberDescriptor.Kind callableMemberDescriptor$Kind1 = CallableMemberDescriptor.Kind.DECLARATION;
                    if(callableMemberDescriptor$Kind0 != callableMemberDescriptor$Kind1 && callableMemberDescriptor$Kind0 != CallableMemberDescriptor.Kind.SYNTHESIZED) {
                        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + m0 + "\nkind: " + callableMemberDescriptor$Kind0);
                    }
                    return new n(((f)m0), this, i1, this.F, callableMemberDescriptor$Kind1, o00);
                }
                n.a(25);
                throw null;
            }
            n.a(24);
            throw null;
        }
        n.a(23);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e
    public f getConstructedClass() {
        f f0 = this.getContainingDeclaration();
        if(f0 != null) {
            return f0;
        }
        n.a(18);
        throw null;
    }

    public f getContainingDeclaration() {
        f f0 = (f)super.getContainingDeclaration();
        if(f0 != null) {
            return f0;
        }
        n.a(17);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e
    public kotlin.reflect.jvm.internal.impl.descriptors.i getContainingDeclaration() {
        return this.getContainingDeclaration();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e, kotlin.reflect.jvm.internal.impl.descriptors.impl.s, kotlin.reflect.jvm.internal.impl.descriptors.L
    public m getContainingDeclaration() {
        return this.getContainingDeclaration();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.e
    public L getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.e
    public b getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.e
    public c getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e
    public e getOriginal() {
        e e0 = (e)super.getOriginal();
        if(e0 != null) {
            return e0;
        }
        n.a(19);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.e
    public m getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F
    public p getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.e
    public Collection getOverriddenDescriptors() {
        Collection collection0 = Collections.emptySet();
        if(collection0 != null) {
            return collection0;
        }
        n.a(21);
        throw null;
    }

    public n initialize(List list0, G g0) {
        if(list0 != null) {
            if(g0 != null) {
                this.initialize(list0, g0, this.getContainingDeclaration().getDeclaredTypeParameters());
                return this;
            }
            n.a(14);
            throw null;
        }
        n.a(13);
        throw null;
    }

    public n initialize(List list0, G g0, List list1) {
        List list2;
        if(list0 != null) {
            if(g0 != null) {
                if(list1 != null) {
                    k0 k00 = this.calculateDispatchReceiverParameter();
                    f f0 = this.getContainingDeclaration();
                    if(f0.getContextReceivers().isEmpty()) {
                        list2 = Collections.emptyList();
                        if(list2 == null) {
                            n.a(16);
                            throw null;
                        }
                    }
                    else {
                        list2 = f0.getContextReceivers();
                        if(list2 == null) {
                            n.a(15);
                            throw null;
                        }
                    }
                    this.initialize(null, k00, list2, list1, list0, null, Modality.FINAL, g0);
                    return this;
                }
                n.a(12);
                throw null;
            }
            n.a(11);
            throw null;
        }
        n.a(10);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e
    public boolean isPrimary() {
        return this.F;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.e
    public void setOverriddenDescriptors(Collection collection0) {
        if(collection0 != null) {
            return;
        }
        n.a(22);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.e
    public L substitute(O0 o00) {
        return this.substitute(o00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e
    public e substitute(O0 o00) {
        if(o00 != null) {
            return (e)super.substitute(o00);
        }
        n.a(20);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e
    public l substitute(O0 o00) {
        return this.substitute(o00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.e
    public kotlin.reflect.jvm.internal.impl.descriptors.n substitute(O0 o00) {
        return this.substitute(o00);
    }
}

