package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.o;
import kotlin.reflect.jvm.internal.impl.descriptors.p;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.x0;

public abstract class m extends s implements v0 {
    public final Variance f;
    public final boolean g;
    public final int h;
    public final y i;
    public final y j;
    public final v k;

    public m(E e0, kotlin.reflect.jvm.internal.impl.descriptors.m m0, i i0, kotlin.reflect.jvm.internal.impl.name.i i1, Variance variance0, boolean z, int v, o0 o00, t0 t00) {
        if(e0 != null) {
            if(m0 != null) {
                if(i0 != null) {
                    if(i1 != null) {
                        if(variance0 != null) {
                            if(o00 != null) {
                                if(t00 != null) {
                                    super(m0, i0, i1, o00);
                                    this.f = variance0;
                                    this.g = z;
                                    this.h = v;
                                    this.i = ((v)e0).createLazyValue(new kotlin.reflect.jvm.internal.impl.descriptors.impl.i(this, e0, t00));
                                    this.j = ((v)e0).createLazyValue(new k(this, i1));
                                    this.k = (v)e0;
                                    return;
                                }
                                m.a(6);
                                throw null;
                            }
                            m.a(5);
                            throw null;
                        }
                        m.a(4);
                        throw null;
                    }
                    m.a(3);
                    throw null;
                }
                m.a(2);
                throw null;
            }
            m.a(1);
            throw null;
        }
        m.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.s
    public static void a(int v) {
        IllegalArgumentException illegalArgumentException0;
        int v1;
        String s;
        switch(v) {
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 13: 
            case 14: {
                s = "@NotNull method %s.%s must not return null";
                break;
            }
            default: {
                s = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
            }
        }
        switch(v) {
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 13: 
            case 14: {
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
                arr_object[0] = "containingDeclaration";
                break;
            }
            case 2: {
                arr_object[0] = "annotations";
                break;
            }
            case 3: {
                arr_object[0] = "name";
                break;
            }
            case 4: {
                arr_object[0] = "variance";
                break;
            }
            case 5: {
                arr_object[0] = "source";
                break;
            }
            case 6: {
                arr_object[0] = "supertypeLoopChecker";
                break;
            }
            case 12: {
                arr_object[0] = "bounds";
                break;
            }
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 13: 
            case 14: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                break;
            }
            default: {
                arr_object[0] = "storageManager";
            }
        }
        switch(v) {
            case 7: {
                arr_object[1] = "getVariance";
                break;
            }
            case 8: {
                arr_object[1] = "getUpperBounds";
                break;
            }
            case 9: {
                arr_object[1] = "getTypeConstructor";
                break;
            }
            case 10: {
                arr_object[1] = "getDefaultType";
                break;
            }
            case 11: {
                arr_object[1] = "getOriginal";
                break;
            }
            case 13: {
                arr_object[1] = "processBoundsWithoutCycles";
                break;
            }
            case 14: {
                arr_object[1] = "getStorageManager";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
            }
        }
        switch(v) {
            case 12: {
                arr_object[2] = "processBoundsWithoutCycles";
                break;
            }
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 13: 
            case 14: {
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s1 = String.format(s, arr_object);
        switch(v) {
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: 
            case 13: 
            case 14: {
                illegalArgumentException0 = new IllegalStateException(s1);
                break;
            }
            default: {
                illegalArgumentException0 = new IllegalArgumentException(s1);
            }
        }
        throw illegalArgumentException0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.s, kotlin.reflect.jvm.internal.impl.descriptors.v0
    public Object accept(o o0, Object object0) {
        return o0.visitTypeParameterDescriptor(this, object0);
    }

    public List b(List list0) {
        if(list0 != null) {
            return list0;
        }
        m.a(12);
        throw null;
    }

    public abstract List c();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public T getDefaultType() {
        T t0 = (T)this.j.invoke();
        if(t0 != null) {
            return t0;
        }
        m.a(10);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public int getIndex() {
        return this.h;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public h getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.s, kotlin.reflect.jvm.internal.impl.descriptors.v0
    public kotlin.reflect.jvm.internal.impl.descriptors.m getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.s
    public p getOriginal() {
        return this.getOriginal();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public v0 getOriginal() {
        v0 v00 = (v0)super.getOriginal();
        if(v00 != null) {
            return v00;
        }
        m.a(11);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public E getStorageManager() {
        E e0 = this.k;
        if(e0 != null) {
            return e0;
        }
        m.a(14);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public final x0 getTypeConstructor() {
        x0 x00 = (x0)this.i.invoke();
        if(x00 != null) {
            return x00;
        }
        m.a(9);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public List getUpperBounds() {
        List list0 = ((l)this.getTypeConstructor()).getSupertypes();
        if(list0 != null) {
            return list0;
        }
        m.a(8);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public Variance getVariance() {
        Variance variance0 = this.f;
        if(variance0 != null) {
            return variance0;
        }
        m.a(7);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public boolean isCapturedFromOuterDeclaration() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.v0
    public boolean isReified() {
        return this.g;
    }

    public abstract void reportSupertypeLoopError(L arg1);
}

