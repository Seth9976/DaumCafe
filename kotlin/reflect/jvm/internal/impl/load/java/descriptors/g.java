package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.b;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.V;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.X;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Y;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.s;
import kotlin.reflect.jvm.internal.impl.descriptors.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.j;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.t;
import kotlin.reflect.jvm.internal.impl.resolve.e;
import kotlin.reflect.jvm.internal.impl.types.L;

public class g extends X implements a {
    public final boolean D;
    public final Pair E;

    public g(m m0, i i0, Modality modality0, G g0, boolean z, kotlin.reflect.jvm.internal.impl.name.i i1, o0 o00, h0 h00, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, boolean z1, Pair pair0) {
        if(m0 != null) {
            if(i0 != null) {
                if(modality0 != null) {
                    if(g0 != null) {
                        if(i1 != null) {
                            if(o00 != null) {
                                if(callableMemberDescriptor$Kind0 != null) {
                                    super(m0, h00, i0, modality0, g0, z, i1, callableMemberDescriptor$Kind0, o00, false, false, false, false, false, false);
                                    this.D = z1;
                                    this.E = pair0;
                                    return;
                                }
                                g.a(6);
                                throw null;
                            }
                            g.a(5);
                            throw null;
                        }
                        g.a(4);
                        throw null;
                    }
                    g.a(3);
                    throw null;
                }
                g.a(2);
                throw null;
            }
            g.a(1);
            throw null;
        }
        g.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.X
    public static void a(int v) {
        Object[] arr_object = new Object[(v == 21 ? 2 : 3)];
        switch(v) {
            case 1: 
            case 8: {
                arr_object[0] = "annotations";
                break;
            }
            case 2: 
            case 9: {
                arr_object[0] = "modality";
                break;
            }
            case 3: 
            case 10: {
                arr_object[0] = "visibility";
                break;
            }
            case 4: 
            case 11: {
                arr_object[0] = "name";
                break;
            }
            case 13: {
                arr_object[0] = "newOwner";
                break;
            }
            case 14: {
                arr_object[0] = "newModality";
                break;
            }
            case 15: {
                arr_object[0] = "newVisibility";
                break;
            }
            case 6: 
            case 16: {
                arr_object[0] = "kind";
                break;
            }
            case 17: {
                arr_object[0] = "newName";
                break;
            }
            case 5: 
            case 12: 
            case 18: {
                arr_object[0] = "source";
                break;
            }
            case 19: {
                arr_object[0] = "enhancedValueParameterTypes";
                break;
            }
            case 20: {
                arr_object[0] = "enhancedReturnType";
                break;
            }
            case 21: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            }
            case 22: {
                arr_object[0] = "inType";
                break;
            }
            default: {
                arr_object[0] = "containingDeclaration";
            }
        }
        arr_object[1] = v == 21 ? "enhance" : "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        switch(v) {
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 12: {
                arr_object[2] = "create";
                break;
            }
            case 13: 
            case 14: 
            case 15: 
            case 16: 
            case 17: 
            case 18: {
                arr_object[2] = "createSubstitutedCopy";
                break;
            }
            case 19: 
            case 20: {
                arr_object[2] = "enhance";
                break;
            }
            case 21: {
                break;
            }
            case 22: {
                arr_object[2] = "setInType";
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s = String.format((v == 21 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalArgumentException illegalArgumentException0 = v == 21 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalArgumentException0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.X
    public final X b(m m0, Modality modality0, G g0, h0 h00, CallableMemberDescriptor.Kind callableMemberDescriptor$Kind0, kotlin.reflect.jvm.internal.impl.name.i i0, o0 o00) {
        if(m0 != null) {
            if(modality0 != null) {
                if(g0 != null) {
                    if(callableMemberDescriptor$Kind0 != null) {
                        if(i0 != null) {
                            if(o00 != null) {
                                return new g(m0, this.getAnnotations(), modality0, g0, this.isVar(), i0, o00, h00, callableMemberDescriptor$Kind0, this.D, this.E);
                            }
                            g.a(18);
                            throw null;
                        }
                        g.a(17);
                        throw null;
                    }
                    g.a(16);
                    throw null;
                }
                g.a(15);
                throw null;
            }
            g.a(14);
            throw null;
        }
        g.a(13);
        throw null;
    }

    public static g create(m m0, i i0, Modality modality0, G g0, boolean z, kotlin.reflect.jvm.internal.impl.name.i i1, o0 o00, boolean z1) {
        if(m0 != null) {
            if(i0 != null) {
                if(modality0 != null) {
                    if(g0 != null) {
                        if(i1 != null) {
                            if(o00 != null) {
                                return new g(m0, i0, modality0, g0, z, i1, o00, null, CallableMemberDescriptor.Kind.DECLARATION, z1, null);
                            }
                            g.a(12);
                            throw null;
                        }
                        g.a(11);
                        throw null;
                    }
                    g.a(10);
                    throw null;
                }
                g.a(9);
                throw null;
            }
            g.a(8);
            throw null;
        }
        g.a(7);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.descriptors.a
    public a enhance(L l0, List list0, L l1, Pair pair0) {
        j0 j01;
        Y y1;
        if(list0 != null) {
            if(l1 != null) {
                h0 h00 = this.getOriginal() == this ? null : this.getOriginal();
                g g0 = new g(this.getContainingDeclaration(), this.getAnnotations(), this.getModality(), this.getVisibility(), this.isVar(), this.getName(), this.getSource(), h00, this.getKind(), this.D, pair0);
                Y y0 = this.getGetter();
                if(y0 == null) {
                    y1 = null;
                }
                else {
                    y1 = new Y(g0, y0.getAnnotations(), y0.getModality(), y0.getVisibility(), y0.isDefault(), y0.isExternal(), y0.isInline(), this.getKind(), (h00 == null ? null : h00.getGetter()), y0.getSource());
                    y1.setInitialSignatureDescriptor(y0.getInitialSignatureDescriptor());
                    y1.initialize(l1);
                }
                j0 j00 = this.getSetter();
                if(j00 == null) {
                    j01 = null;
                }
                else {
                    Z z0 = new Z(g0, ((b)j00).getAnnotations(), ((V)j00).getModality(), ((V)j00).getVisibility(), ((V)j00).isDefault(), ((V)j00).isExternal(), ((V)j00).isInline(), this.getKind(), (h00 == null ? null : h00.getSetter()), ((s)j00).getSource());
                    z0.setInitialSignatureDescriptor(z0.getInitialSignatureDescriptor());
                    z0.initialize(((z0)((Z)j00).getValueParameters().get(0)));
                    j01 = z0;
                }
                g0.initialize(y1, j01, this.getBackingField(), this.getDelegateField());
                g0.setSetterProjectedOut(this.isSetterProjectedOut());
                U7.a a0 = this.i;
                if(a0 != null) {
                    g0.setCompileTimeInitializer(this.h, a0);
                }
                g0.setOverriddenDescriptors(this.getOverriddenDescriptors());
                k0 k00 = l0 == null ? null : e.createExtensionReceiverParameterForCallable(this, l0, i.Companion.getEMPTY());
                g0.setType(l1, this.getTypeParameters(), this.getDispatchReceiverParameter(), k00, kotlin.collections.h0.emptyList());
                return g0;
            }
            g.a(20);
            throw null;
        }
        g.a(19);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.X, kotlin.reflect.jvm.internal.impl.load.java.descriptors.a
    public Object getUserData(kotlin.reflect.jvm.internal.impl.descriptors.a a0) {
        return this.E == null || !((kotlin.reflect.jvm.internal.impl.descriptors.a)this.E.getFirst()).equals(a0) ? null : this.E.getSecond();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.descriptors.a, kotlin.reflect.jvm.internal.impl.descriptors.h0, kotlin.reflect.jvm.internal.impl.descriptors.impl.j0
    public boolean hasSynthesizedParameterNames() {
        return false;
    }

    // 去混淆评级： 低(20)
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.X
    public boolean isConst() {
        L l0 = this.getType();
        return this.D && j.canBeUsedForConstVal(l0) && (!t.hasEnhancedNullability(l0) || n.isString(l0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.X
    public void setInType(L l0) {
        if(l0 != null) {
            return;
        }
        g.a(22);
        throw null;
    }
}

