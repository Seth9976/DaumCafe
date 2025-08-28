package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.F;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.n;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.resolve.e;

public final class b extends n implements a {
    public Boolean G;
    public Boolean H;

    public b(f f0, b b0, i i0, boolean z, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, o0 o00) {
        if(f0 != null) {
            if(i0 != null) {
                if(callableMemberDescriptor$Kind0 != null) {
                    if(o00 != null) {
                        super(f0, b0, i0, z, callableMemberDescriptor$Kind0, o00);
                        this.G = null;
                        this.H = null;
                        return;
                    }
                    b.a(3);
                    throw null;
                }
                b.a(2);
                throw null;
            }
            b.a(1);
            throw null;
        }
        b.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.n
    public static void a(int v) {
        Object[] arr_object = new Object[(v == 11 || v == 18 ? 2 : 3)];
        switch(v) {
            case 3: 
            case 6: 
            case 10: {
                arr_object[0] = "source";
                break;
            }
            case 7: 
            case 12: {
                arr_object[0] = "newOwner";
                break;
            }
            case 2: 
            case 8: 
            case 13: {
                arr_object[0] = "kind";
                break;
            }
            case 14: {
                arr_object[0] = "sourceElement";
                break;
            }
            case 1: 
            case 5: 
            case 9: 
            case 15: {
                arr_object[0] = "annotations";
                break;
            }
            case 16: {
                arr_object[0] = "enhancedValueParameterTypes";
                break;
            }
            case 17: {
                arr_object[0] = "enhancedReturnType";
                break;
            }
            case 11: 
            case 18: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            }
            default: {
                arr_object[0] = "containingDeclaration";
            }
        }
        switch(v) {
            case 11: {
                arr_object[1] = "createSubstitutedCopy";
                break;
            }
            case 18: {
                arr_object[1] = "enhance";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
            }
        }
        switch(v) {
            case 4: 
            case 5: 
            case 6: {
                arr_object[2] = "createJavaConstructor";
                break;
            }
            case 7: 
            case 8: 
            case 9: 
            case 10: {
                arr_object[2] = "createSubstitutedCopy";
                break;
            }
            case 12: 
            case 13: 
            case 14: 
            case 15: {
                arr_object[2] = "createDescriptor";
                break;
            }
            case 16: 
            case 17: {
                arr_object[2] = "enhance";
                break;
            }
            case 11: 
            case 18: {
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s = String.format((v == 11 || v == 18 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 11 || v == 18 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public static b createJavaConstructor(f f0, i i0, boolean z, o0 o00) {
        if(f0 != null) {
            if(i0 != null) {
                if(o00 != null) {
                    return new b(f0, null, i0, z, CallableMemberDescriptor.Kind.DECLARATION, o00);
                }
                b.a(6);
                throw null;
            }
            b.a(5);
            throw null;
        }
        b.a(4);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.n
    public final F createSubstitutedCopy(m m0, L l0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, kotlin.reflect.jvm.internal.impl.name.i i0, i i1, o0 o00) {
        return this.d(m0, l0, callableMemberDescriptor$Kind0, i1, o00);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.n
    public final n createSubstitutedCopy(m m0, L l0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, kotlin.reflect.jvm.internal.impl.name.i i0, i i1, o0 o00) {
        return this.d(m0, l0, callableMemberDescriptor$Kind0, i1, o00);
    }

    public final b d(m m0, L l0, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, i i0, o0 o00) {
        if(m0 != null) {
            if(callableMemberDescriptor$Kind0 != null) {
                if(i0 != null) {
                    if(o00 != null) {
                        if(callableMemberDescriptor$Kind0 != CallableMemberDescriptor.Kind.DECLARATION && callableMemberDescriptor$Kind0 != CallableMemberDescriptor.Kind.SYNTHESIZED) {
                            throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + m0 + "\nkind: " + callableMemberDescriptor$Kind0);
                        }
                        b b0 = new b(((f)m0), ((b)l0), i0, this.F, callableMemberDescriptor$Kind0, o00);
                        b0.setHasStableParameterNames(this.hasStableParameterNames());
                        b0.setHasSynthesizedParameterNames(this.hasSynthesizedParameterNames());
                        return b0;
                    }
                    b.a(10);
                    throw null;
                }
                b.a(9);
                throw null;
            }
            b.a(8);
            throw null;
        }
        b.a(7);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.descriptors.a
    public a enhance(kotlin.reflect.jvm.internal.impl.types.L l0, List list0, kotlin.reflect.jvm.internal.impl.types.L l1, Pair pair0) {
        return this.enhance(l0, list0, l1, pair0);
    }

    public b enhance(kotlin.reflect.jvm.internal.impl.types.L l0, List list0, kotlin.reflect.jvm.internal.impl.types.L l1, Pair pair0) {
        k0 k00 = null;
        if(list0 != null) {
            if(l1 != null) {
                b b0 = this.d(this.getContainingDeclaration(), null, this.getKind(), this.getAnnotations(), this.getSource());
                if(l0 != null) {
                    k00 = e.createExtensionReceiverParameterForCallable(b0, l0, i.Companion.getEMPTY());
                }
                b0.initialize(k00, this.getDispatchReceiverParameter(), h0.emptyList(), this.getTypeParameters(), kotlin.reflect.jvm.internal.impl.load.java.descriptors.i.copyValueParameters(list0, this.getValueParameters(), b0), l1, this.getModality(), this.getVisibility());
                if(pair0 != null) {
                    b0.putInUserDataMap(((kotlin.reflect.jvm.internal.impl.descriptors.a)pair0.getFirst()), pair0.getSecond());
                }
                return b0;
            }
            b.a(17);
            throw null;
        }
        b.a(16);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F
    public boolean hasStableParameterNames() {
        return this.G.booleanValue();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.descriptors.a, kotlin.reflect.jvm.internal.impl.descriptors.impl.F, kotlin.reflect.jvm.internal.impl.descriptors.e
    public boolean hasSynthesizedParameterNames() {
        return this.H.booleanValue();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F
    public void setHasStableParameterNames(boolean z) {
        this.G = Boolean.valueOf(z);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.F
    public void setHasSynthesizedParameterNames(boolean z) {
        this.H = Boolean.valueOf(z);
    }
}

