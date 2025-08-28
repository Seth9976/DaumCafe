package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.s0;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.storage.E;

public final class n extends b {
    public final f c;
    public final List d;
    public final Collection e;

    public n(f f0, List list0, Collection collection0, E e0) {
        if(f0 != null) {
            if(list0 != null) {
                if(collection0 != null) {
                    if(e0 != null) {
                        super(e0);
                        this.c = f0;
                        this.d = Collections.unmodifiableList(new ArrayList(list0));
                        this.e = Collections.unmodifiableCollection(collection0);
                        return;
                    }
                    n.h(3);
                    throw null;
                }
                n.h(2);
                throw null;
            }
            n.h(1);
            throw null;
        }
        n.h(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    public final Collection b() {
        Collection collection0 = this.e;
        if(collection0 != null) {
            return collection0;
        }
        n.h(6);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
    public final t0 e() {
        t0 t00 = s0.INSTANCE;
        if(t00 != null) {
            return t00;
        }
        n.h(7);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.b
    public f getDeclarationDescriptor() {
        f f0 = this.c;
        if(f0 != null) {
            return f0;
        }
        n.h(5);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.b
    public h getDeclarationDescriptor() {
        return this.getDeclarationDescriptor();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.b
    public List getParameters() {
        List list0 = this.d;
        if(list0 != null) {
            return list0;
        }
        n.h(4);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.b
    public static void h(int v) {
        Object[] arr_object = new Object[(v == 4 || v == 5 || v == 6 || v == 7 ? 2 : 3)];
        switch(v) {
            case 1: {
                arr_object[0] = "parameters";
                break;
            }
            case 2: {
                arr_object[0] = "supertypes";
                break;
            }
            case 3: {
                arr_object[0] = "storageManager";
                break;
            }
            case 4: 
            case 5: 
            case 6: 
            case 7: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
                break;
            }
            default: {
                arr_object[0] = "classDescriptor";
            }
        }
        switch(v) {
            case 4: {
                arr_object[1] = "getParameters";
                break;
            }
            case 5: {
                arr_object[1] = "getDeclarationDescriptor";
                break;
            }
            case 6: {
                arr_object[1] = "computeSupertypes";
                break;
            }
            case 7: {
                arr_object[1] = "getSupertypeLoopChecker";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/types/ClassTypeConstructorImpl";
            }
        }
        if(v != 4 && v != 5 && v != 6 && v != 7) {
            arr_object[2] = "<init>";
        }
        String s = String.format((v == 4 || v == 5 || v == 6 || v == 7 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 4 || v == 5 || v == 6 || v == 7 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.b
    public boolean isDenotable() {
        return true;
    }

    @Override
    public String toString() {
        return kotlin.reflect.jvm.internal.impl.resolve.f.getFqName(this.c).asString();
    }
}

