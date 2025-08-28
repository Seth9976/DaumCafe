package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.s0;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.f;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.N;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class g0 extends m {
    public final l l;
    public final ArrayList m;
    public boolean n;

    public g0(kotlin.reflect.jvm.internal.impl.descriptors.m m0, i i0, boolean z, Variance variance0, kotlin.reflect.jvm.internal.impl.name.i i1, int v, o0 o00, l l0, t0 t00, E e0) {
        if(m0 != null) {
            if(i0 != null) {
                if(variance0 != null) {
                    if(i1 != null) {
                        if(o00 != null) {
                            if(t00 != null) {
                                if(e0 != null) {
                                    super(e0, m0, i0, i1, variance0, z, v, o00, t00);
                                    this.m = new ArrayList(1);
                                    this.n = false;
                                    this.l = l0;
                                    return;
                                }
                                g0.a(25);
                                throw null;
                            }
                            g0.a(24);
                            throw null;
                        }
                        g0.a(23);
                        throw null;
                    }
                    g0.a(22);
                    throw null;
                }
                g0.a(21);
                throw null;
            }
            g0.a(20);
            throw null;
        }
        g0.a(19);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.m
    public static void a(int v) {
        Object[] arr_object = new Object[(v == 5 || v == 28 ? 2 : 3)];
        switch(v) {
            case 17: {
                arr_object[0] = "supertypeLoopsResolver";
                break;
            }
            case 1: 
            case 7: 
            case 13: 
            case 20: {
                arr_object[0] = "annotations";
                break;
            }
            case 2: 
            case 8: 
            case 14: 
            case 21: {
                arr_object[0] = "variance";
                break;
            }
            case 3: 
            case 9: 
            case 15: 
            case 22: {
                arr_object[0] = "name";
                break;
            }
            case 10: 
            case 16: 
            case 23: {
                arr_object[0] = "source";
                break;
            }
            case 24: {
                arr_object[0] = "supertypeLoopsChecker";
                break;
            }
            case 4: 
            case 11: 
            case 18: 
            case 25: {
                arr_object[0] = "storageManager";
                break;
            }
            case 26: {
                arr_object[0] = "bound";
                break;
            }
            case 27: {
                arr_object[0] = "type";
                break;
            }
            case 5: 
            case 28: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                break;
            }
            default: {
                arr_object[0] = "containingDeclaration";
            }
        }
        switch(v) {
            case 5: {
                arr_object[1] = "createWithDefaultBound";
                break;
            }
            case 28: {
                arr_object[1] = "resolveUpperBounds";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
            }
        }
        switch(v) {
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: 
            case 15: 
            case 16: 
            case 17: 
            case 18: {
                arr_object[2] = "createForFurtherModification";
                break;
            }
            case 19: 
            case 20: 
            case 21: 
            case 22: 
            case 23: 
            case 24: 
            case 25: {
                arr_object[2] = "<init>";
                break;
            }
            case 26: {
                arr_object[2] = "addUpperBound";
                break;
            }
            case 27: {
                arr_object[2] = "reportSupertypeLoopError";
                break;
            }
            case 5: 
            case 28: {
                break;
            }
            default: {
                arr_object[2] = "createWithDefaultBound";
            }
        }
        String s = String.format((v == 5 || v == 28 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 5 || v == 28 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public void addUpperBound(L l0) {
        if(l0 != null) {
            if(this.n) {
                throw new IllegalStateException("Type parameter descriptor is already initialized: " + this.d());
            }
            if(!N.isError(l0)) {
                this.m.add(l0);
            }
            return;
        }
        g0.a(26);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.m
    public final List c() {
        if(!this.n) {
            throw new IllegalStateException("Type parameter descriptor is not initialized: " + this.d());
        }
        List list0 = this.m;
        if(list0 != null) {
            return list0;
        }
        g0.a(28);
        throw null;
    }

    public static g0 createForFurtherModification(kotlin.reflect.jvm.internal.impl.descriptors.m m0, i i0, boolean z, Variance variance0, kotlin.reflect.jvm.internal.impl.name.i i1, int v, o0 o00, l l0, t0 t00, E e0) {
        if(m0 != null) {
            if(i0 != null) {
                if(variance0 != null) {
                    if(i1 != null) {
                        if(o00 != null) {
                            if(t00 != null) {
                                if(e0 != null) {
                                    return new g0(m0, i0, z, variance0, i1, v, o00, l0, t00, e0);
                                }
                                g0.a(18);
                                throw null;
                            }
                            g0.a(17);
                            throw null;
                        }
                        g0.a(16);
                        throw null;
                    }
                    g0.a(15);
                    throw null;
                }
                g0.a(14);
                throw null;
            }
            g0.a(13);
            throw null;
        }
        g0.a(12);
        throw null;
    }

    public static g0 createForFurtherModification(kotlin.reflect.jvm.internal.impl.descriptors.m m0, i i0, boolean z, Variance variance0, kotlin.reflect.jvm.internal.impl.name.i i1, int v, o0 o00, E e0) {
        if(m0 != null) {
            if(i0 != null) {
                if(variance0 != null) {
                    if(i1 != null) {
                        if(o00 != null) {
                            if(e0 != null) {
                                return g0.createForFurtherModification(m0, i0, z, variance0, i1, v, o00, null, s0.INSTANCE, e0);
                            }
                            g0.a(11);
                            throw null;
                        }
                        g0.a(10);
                        throw null;
                    }
                    g0.a(9);
                    throw null;
                }
                g0.a(8);
                throw null;
            }
            g0.a(7);
            throw null;
        }
        g0.a(6);
        throw null;
    }

    public static v0 createWithDefaultBound(kotlin.reflect.jvm.internal.impl.descriptors.m m0, i i0, boolean z, Variance variance0, kotlin.reflect.jvm.internal.impl.name.i i1, int v, E e0) {
        if(m0 != null) {
            if(i0 != null) {
                if(variance0 != null) {
                    if(i1 != null) {
                        if(e0 != null) {
                            v0 v00 = g0.createForFurtherModification(m0, i0, z, variance0, i1, v, o0.NO_SOURCE, e0);
                            ((g0)v00).addUpperBound(DescriptorUtilsKt.getBuiltIns(m0).getDefaultBound());
                            ((g0)v00).setInitialized();
                            return v00;
                        }
                        g0.a(4);
                        throw null;
                    }
                    g0.a(3);
                    throw null;
                }
                g0.a(2);
                throw null;
            }
            g0.a(1);
            throw null;
        }
        g0.a(0);
        throw null;
    }

    public final String d() {
        return this.getName() + " declared in " + f.getFqName(this.getContainingDeclaration());
    }

    public boolean isInitialized() {
        return this.n;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.m
    public final void reportSupertypeLoopError(L l0) {
        if(l0 != null) {
            l l1 = this.l;
            if(l1 == null) {
                return;
            }
            l1.invoke(l0);
            return;
        }
        g0.a(27);
        throw null;
    }

    public void setInitialized() {
        if(this.n) {
            throw new IllegalStateException("Type parameter descriptor is already initialized: " + this.d());
        }
        this.n = true;
    }
}

