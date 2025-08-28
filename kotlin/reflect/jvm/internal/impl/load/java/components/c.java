package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Collection;
import java.util.LinkedHashSet;
import kotlin.reflect.jvm.internal.impl.descriptors.e;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.F;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.u;

public abstract class c {
    public static void a(int v) {
        Object[] arr_object = new Object[(v == 18 ? 2 : 3)];
        switch(v) {
            case 1: 
            case 7: 
            case 13: {
                arr_object[0] = "membersFromSupertypes";
                break;
            }
            case 2: 
            case 8: 
            case 14: {
                arr_object[0] = "membersFromCurrent";
                break;
            }
            case 3: 
            case 9: 
            case 15: {
                arr_object[0] = "classDescriptor";
                break;
            }
            case 4: 
            case 10: 
            case 16: {
                arr_object[0] = "errorReporter";
                break;
            }
            case 5: 
            case 11: 
            case 17: {
                arr_object[0] = "overridingUtil";
                break;
            }
            case 18: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            }
            case 20: {
                arr_object[0] = "annotationClass";
                break;
            }
            default: {
                arr_object[0] = "name";
            }
        }
        arr_object[1] = v == 18 ? "resolveOverrides" : "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        switch(v) {
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: {
                arr_object[2] = "resolveOverridesForStaticMembers";
                break;
            }
            case 12: 
            case 13: 
            case 14: 
            case 15: 
            case 16: 
            case 17: {
                arr_object[2] = "resolveOverrides";
                break;
            }
            case 18: {
                break;
            }
            case 19: 
            case 20: {
                arr_object[2] = "getAnnotationParameterByName";
                break;
            }
            default: {
                arr_object[2] = "resolveOverridesForNonStaticMembers";
            }
        }
        String s = String.format((v == 18 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalArgumentException illegalArgumentException0 = v == 18 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalArgumentException0;
    }

    public static LinkedHashSet b(i i0, Collection collection0, Collection collection1, f f0, u u0, kotlin.reflect.jvm.internal.impl.resolve.u u1, boolean z) {
        if(i0 != null) {
            if(collection0 != null) {
                if(collection1 != null) {
                    if(f0 != null) {
                        if(u0 != null) {
                            if(u1 != null) {
                                LinkedHashSet linkedHashSet0 = new LinkedHashSet();
                                u1.generateOverridesInFunctionGroup(i0, collection0, collection1, f0, new b(u0, linkedHashSet0, z));
                                return linkedHashSet0;
                            }
                            c.a(17);
                            throw null;
                        }
                        c.a(16);
                        throw null;
                    }
                    c.a(15);
                    throw null;
                }
                c.a(14);
                throw null;
            }
            c.a(13);
            throw null;
        }
        c.a(12);
        throw null;
    }

    public static z0 getAnnotationParameterByName(i i0, f f0) {
        if(i0 != null) {
            if(f0 != null) {
                Collection collection0 = f0.getConstructors();
                if(collection0.size() != 1) {
                    return null;
                }
                Object object0 = collection0.iterator().next();
                for(Object object1: ((F)(((e)object0))).getValueParameters()) {
                    z0 z00 = (z0)object1;
                    if(((r)z00).getName().equals(i0)) {
                        return z00;
                    }
                    if(false) {
                        break;
                    }
                }
                return null;
            }
            c.a(20);
            throw null;
        }
        c.a(19);
        throw null;
    }

    public static Collection resolveOverridesForNonStaticMembers(i i0, Collection collection0, Collection collection1, f f0, u u0, kotlin.reflect.jvm.internal.impl.resolve.u u1) {
        if(i0 != null) {
            if(collection0 != null) {
                if(collection1 != null) {
                    if(f0 != null) {
                        if(u0 != null) {
                            if(u1 != null) {
                                return c.b(i0, collection0, collection1, f0, u0, u1, false);
                            }
                            c.a(5);
                            throw null;
                        }
                        c.a(4);
                        throw null;
                    }
                    c.a(3);
                    throw null;
                }
                c.a(2);
                throw null;
            }
            c.a(1);
            throw null;
        }
        c.a(0);
        throw null;
    }

    public static Collection resolveOverridesForStaticMembers(i i0, Collection collection0, Collection collection1, f f0, u u0, kotlin.reflect.jvm.internal.impl.resolve.u u1) {
        if(i0 != null) {
            if(collection0 != null) {
                if(collection1 != null) {
                    if(f0 != null) {
                        if(u0 != null) {
                            if(u1 != null) {
                                return c.b(i0, collection0, collection1, f0, u0, u1, true);
                            }
                            c.a(11);
                            throw null;
                        }
                        c.a(10);
                        throw null;
                    }
                    c.a(9);
                    throw null;
                }
                c.a(8);
                throw null;
            }
            c.a(7);
            throw null;
        }
        c.a(6);
        throw null;
    }
}

