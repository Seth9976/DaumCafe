package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.F;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.e;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.w0;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.n;
import kotlin.reflect.jvm.internal.impl.types.x0;

public class p extends o {
    public final Modality i;
    public final ClassKind j;
    public final n k;
    public kotlin.reflect.jvm.internal.impl.resolve.scopes.o l;
    public Set m;
    public e n;

    public p(m m0, i i0, Modality modality0, ClassKind classKind0, Collection collection0, o0 o00, boolean z, E e0) {
        if(m0 != null) {
            if(i0 != null) {
                if(modality0 != null) {
                    if(classKind0 != null) {
                        if(collection0 != null) {
                            if(o00 != null) {
                                if(e0 != null) {
                                    super(e0, m0, i0, o00, z);
                                    this.i = modality0;
                                    this.j = classKind0;
                                    this.k = new n(this, Collections.emptyList(), collection0, e0);
                                    return;
                                }
                                p.a(6);
                                throw null;
                            }
                            p.a(5);
                            throw null;
                        }
                        p.a(4);
                        throw null;
                    }
                    p.a(3);
                    throw null;
                }
                p.a(2);
                throw null;
            }
            p.a(1);
            throw null;
        }
        p.a(0);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public static void a(int v) {
        IllegalArgumentException illegalArgumentException0;
        int v1;
        String s;
        switch(v) {
            case 9: 
            case 10: 
            case 11: 
            case 13: 
            case 14: 
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: {
                s = "@NotNull method %s.%s must not return null";
                break;
            }
            default: {
                s = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
            }
        }
        switch(v) {
            case 9: 
            case 10: 
            case 11: 
            case 13: 
            case 14: 
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: {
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
                arr_object[0] = "name";
                break;
            }
            case 2: {
                arr_object[0] = "modality";
                break;
            }
            case 3: {
                arr_object[0] = "kind";
                break;
            }
            case 4: {
                arr_object[0] = "supertypes";
                break;
            }
            case 5: {
                arr_object[0] = "source";
                break;
            }
            case 6: {
                arr_object[0] = "storageManager";
                break;
            }
            case 7: {
                arr_object[0] = "unsubstitutedMemberScope";
                break;
            }
            case 8: {
                arr_object[0] = "constructors";
                break;
            }
            case 12: {
                arr_object[0] = "kotlinTypeRefiner";
                break;
            }
            case 9: 
            case 10: 
            case 11: 
            case 13: 
            case 14: 
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            }
            default: {
                arr_object[0] = "containingDeclaration";
            }
        }
        switch(v) {
            case 9: {
                arr_object[1] = "getAnnotations";
                break;
            }
            case 10: {
                arr_object[1] = "getTypeConstructor";
                break;
            }
            case 11: {
                arr_object[1] = "getConstructors";
                break;
            }
            case 13: {
                arr_object[1] = "getUnsubstitutedMemberScope";
                break;
            }
            case 14: {
                arr_object[1] = "getStaticScope";
                break;
            }
            case 15: {
                arr_object[1] = "getKind";
                break;
            }
            case 16: {
                arr_object[1] = "getModality";
                break;
            }
            case 17: {
                arr_object[1] = "getVisibility";
                break;
            }
            case 18: {
                arr_object[1] = "getDeclaredTypeParameters";
                break;
            }
            case 19: {
                arr_object[1] = "getSealedSubclasses";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
            }
        }
        switch(v) {
            case 7: 
            case 8: {
                arr_object[2] = "initialize";
                break;
            }
            case 12: {
                arr_object[2] = "getUnsubstitutedMemberScope";
                break;
            }
            case 9: 
            case 10: 
            case 11: 
            case 13: 
            case 14: 
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: {
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s1 = String.format(s, arr_object);
        switch(v) {
            case 9: 
            case 10: 
            case 11: 
            case 13: 
            case 14: 
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: {
                illegalArgumentException0 = new IllegalStateException(s1);
                break;
            }
            default: {
                illegalArgumentException0 = new IllegalArgumentException(s1);
            }
        }
        throw illegalArgumentException0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public kotlin.reflect.jvm.internal.impl.descriptors.annotations.i getAnnotations() {
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.i i0 = kotlin.reflect.jvm.internal.impl.descriptors.annotations.i.Companion.getEMPTY();
        if(i0 != null) {
            return i0;
        }
        p.a(9);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public f getCompanionObjectDescriptor() {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public Collection getConstructors() {
        Collection collection0 = this.m;
        if(collection0 != null) {
            return collection0;
        }
        p.a(11);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public List getDeclaredTypeParameters() {
        List list0 = Collections.emptyList();
        if(list0 != null) {
            return list0;
        }
        p.a(18);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public ClassKind getKind() {
        ClassKind classKind0 = this.j;
        if(classKind0 != null) {
            return classKind0;
        }
        p.a(15);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public Modality getModality() {
        Modality modality0 = this.i;
        if(modality0 != null) {
            return modality0;
        }
        p.a(16);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public Collection getSealedSubclasses() {
        Collection collection0 = Collections.emptyList();
        if(collection0 != null) {
            return collection0;
        }
        p.a(19);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public kotlin.reflect.jvm.internal.impl.resolve.scopes.o getStaticScope() {
        kotlin.reflect.jvm.internal.impl.resolve.scopes.o o0 = kotlin.reflect.jvm.internal.impl.resolve.scopes.n.INSTANCE;
        if(o0 != null) {
            return o0;
        }
        p.a(14);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public x0 getTypeConstructor() {
        x0 x00 = this.k;
        if(x00 != null) {
            return x00;
        }
        p.a(10);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.L
    public kotlin.reflect.jvm.internal.impl.resolve.scopes.o getUnsubstitutedMemberScope(k k0) {
        if(k0 != null) {
            kotlin.reflect.jvm.internal.impl.resolve.scopes.o o0 = this.l;
            if(o0 != null) {
                return o0;
            }
            p.a(13);
            throw null;
        }
        p.a(12);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public e getUnsubstitutedPrimaryConstructor() {
        return this.n;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public w0 getValueClassRepresentation() {
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public G getVisibility() {
        G g0 = F.PUBLIC;
        if(g0 != null) {
            return g0;
        }
        p.a(17);
        throw null;
    }

    public final void initialize(kotlin.reflect.jvm.internal.impl.resolve.scopes.o o0, Set set0, e e0) {
        if(o0 != null) {
            if(set0 != null) {
                this.l = o0;
                this.m = set0;
                this.n = e0;
                return;
            }
            p.a(8);
            throw null;
        }
        p.a(7);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public boolean isActual() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public boolean isCompanionObject() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public boolean isData() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public boolean isExpect() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public boolean isFun() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public boolean isInline() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public boolean isInner() {
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.o
    public boolean isValue() {
        return false;
    }

    @Override
    public String toString() {
        return "class " + this.getName();
    }
}

