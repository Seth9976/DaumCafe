package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.l;
import g8.b;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.p;
import kotlin.reflect.jvm.internal.impl.resolve.u;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.t;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.w;
import kotlin.reflect.jvm.internal.impl.storage.y;

public final class z extends p {
    public final w a;
    public final w b;
    public final y c;
    public final A d;

    public z(A a0, E e0) {
        if(e0 != null) {
            this.d = a0;
            super();
            this.a = ((v)e0).createMemoizedFunction(new kotlin.reflect.jvm.internal.impl.descriptors.impl.v(this));
            this.b = ((v)e0).createMemoizedFunction(new kotlin.reflect.jvm.internal.impl.descriptors.impl.w(this));
            this.c = ((v)e0).createLazyValue(new x(this));
            return;
        }
        z.a(0);
        throw null;
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 3 || v == 7 || v == 9 || v == 12 || (v == 15 || v == 16 || v == 17 || v == 18 || v == 19) ? 2 : 3)];
        switch(v) {
            case 2: 
            case 6: {
                arr_object[0] = "location";
                break;
            }
            case 1: 
            case 4: 
            case 5: 
            case 8: 
            case 10: {
                arr_object[0] = "name";
                break;
            }
            case 11: {
                arr_object[0] = "fromSupertypes";
                break;
            }
            case 13: {
                arr_object[0] = "kindFilter";
                break;
            }
            case 14: {
                arr_object[0] = "nameFilter";
                break;
            }
            case 3: 
            case 7: 
            case 9: 
            case 12: 
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                break;
            }
            case 20: {
                arr_object[0] = "p";
                break;
            }
            default: {
                arr_object[0] = "storageManager";
            }
        }
        switch(v) {
            case 3: {
                arr_object[1] = "getContributedVariables";
                break;
            }
            case 7: {
                arr_object[1] = "getContributedFunctions";
                break;
            }
            case 9: {
                arr_object[1] = "getSupertypeScope";
                break;
            }
            case 12: {
                arr_object[1] = "resolveFakeOverrides";
                break;
            }
            case 15: {
                arr_object[1] = "getContributedDescriptors";
                break;
            }
            case 16: {
                arr_object[1] = "computeAllDeclarations";
                break;
            }
            case 17: {
                arr_object[1] = "getFunctionNames";
                break;
            }
            case 18: {
                arr_object[1] = "getClassifierNames";
                break;
            }
            case 19: {
                arr_object[1] = "getVariableNames";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
            }
        }
        switch(v) {
            case 1: 
            case 2: {
                arr_object[2] = "getContributedVariables";
                break;
            }
            case 4: {
                arr_object[2] = "computeProperties";
                break;
            }
            case 5: 
            case 6: {
                arr_object[2] = "getContributedFunctions";
                break;
            }
            case 8: {
                arr_object[2] = "computeFunctions";
                break;
            }
            case 10: 
            case 11: {
                arr_object[2] = "resolveFakeOverrides";
                break;
            }
            case 13: 
            case 14: {
                arr_object[2] = "getContributedDescriptors";
                break;
            }
            case 3: 
            case 7: 
            case 9: 
            case 12: 
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: {
                break;
            }
            case 20: {
                arr_object[2] = "printScopeStructure";
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s = String.format((v == 3 || v == 7 || v == 9 || v == 12 || (v == 15 || v == 16 || v == 17 || v == 18 || v == 19) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 3 || v == 7 || v == 9 || v == 12 || (v == 15 || v == 16 || v == 17 || v == 18 || v == 19) ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public final LinkedHashSet b(i i0, Collection collection0) {
        if(i0 != null) {
            if(collection0 != null) {
                LinkedHashSet linkedHashSet0 = new LinkedHashSet();
                Set set0 = Collections.emptySet();
                kotlin.reflect.jvm.internal.impl.descriptors.impl.y y0 = new kotlin.reflect.jvm.internal.impl.descriptors.impl.y(linkedHashSet0);
                u.DEFAULT.generateOverridesInFunctionGroup(i0, collection0, set0, this.d, y0);
                return linkedHashSet0;
            }
            z.a(11);
            throw null;
        }
        z.a(10);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Set getClassifierNames() {
        Set set0 = Collections.emptySet();
        if(set0 != null) {
            return set0;
        }
        z.a(18);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Collection getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i i0, l l0) {
        if(i0 != null) {
            if(l0 != null) {
                Collection collection0 = (Collection)this.c.invoke();
                if(collection0 != null) {
                    return collection0;
                }
                z.a(15);
                throw null;
            }
            z.a(14);
            throw null;
        }
        z.a(13);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Collection getContributedFunctions(i i0, b b0) {
        if(i0 != null) {
            if(b0 != null) {
                Collection collection0 = (Collection)((t)this.a).invoke(i0);
                if(collection0 != null) {
                    return collection0;
                }
                z.a(7);
                throw null;
            }
            z.a(6);
            throw null;
        }
        z.a(5);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Collection getContributedVariables(i i0, b b0) {
        if(i0 != null) {
            if(b0 != null) {
                Collection collection0 = (Collection)((t)this.b).invoke(i0);
                if(collection0 != null) {
                    return collection0;
                }
                z.a(3);
                throw null;
            }
            z.a(2);
            throw null;
        }
        z.a(1);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Set getFunctionNames() {
        Set set0 = (Set)this.d.k.invoke();
        if(set0 != null) {
            return set0;
        }
        z.a(17);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.p
    public Set getVariableNames() {
        Set set0 = (Set)this.d.k.invoke();
        if(set0 != null) {
            return set0;
        }
        z.a(19);
        throw null;
    }
}

