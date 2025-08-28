package y4;

import androidx.collection.f;
import androidx.collection.h;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public abstract class g {
    public static Map a(int v) {
        return v <= 0x100 ? new f(v) : new HashMap(v, 1.0f);
    }

    public static Set b(int v, boolean z) {
        return v <= (z ? 0x80 : 0x100) ? new h(v) : new HashSet(v, (z ? 0.75f : 1.0f));
    }

    public static boolean isEmpty(Collection collection0) {
        return collection0 == null ? true : collection0.isEmpty();
    }

    @Deprecated
    public static List listOf() {
        return Collections.emptyList();
    }

    @Deprecated
    public static List listOf(Object object0) {
        return Collections.singletonList(object0);
    }

    @Deprecated
    public static List listOf(Object[] arr_object) {
        switch(arr_object.length) {
            case 0: {
                return g.listOf();
            }
            case 1: {
                return g.listOf(arr_object[0]);
            }
            default: {
                return Collections.unmodifiableList(Arrays.asList(arr_object));
            }
        }
    }

    public static Map mapOf(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5) {
        Map map0 = g.a(3);
        map0.put(object0, object1);
        map0.put(object2, object3);
        map0.put(object4, object5);
        return Collections.unmodifiableMap(map0);
    }

    public static Map mapOf(Object object0, Object object1, Object object2, Object object3, Object object4, Object object5, Object object6, Object object7, Object object8, Object object9, Object object10, Object object11) {
        Map map0 = g.a(6);
        map0.put(object0, object1);
        map0.put(object2, object3);
        map0.put(object4, object5);
        map0.put(object6, object7);
        map0.put(object8, object9);
        map0.put(object10, object11);
        return Collections.unmodifiableMap(map0);
    }

    public static Map mapOfKeyValueArrays(Object[] arr_object, Object[] arr_object1) {
        if(arr_object.length == arr_object1.length) {
            switch(arr_object.length) {
                case 0: {
                    return Collections.emptyMap();
                }
                case 1: {
                    return Collections.singletonMap(arr_object[0], arr_object1[0]);
                }
                default: {
                    Map map0 = g.a(arr_object.length);
                    for(int v = 0; v < arr_object.length; ++v) {
                        map0.put(arr_object[v], arr_object1[v]);
                    }
                    return Collections.unmodifiableMap(map0);
                }
            }
        }
        throw new IllegalArgumentException("Key and values array lengths not equal: " + arr_object.length + " != " + arr_object1.length);
    }

    public static Set mutableSetOfWithSize(int v) {
        return v == 0 ? new h() : g.b(v, true);
    }

    @Deprecated
    public static Set setOf(Object object0, Object object1, Object object2) {
        Set set0 = g.b(3, false);
        set0.add(object0);
        set0.add(object1);
        set0.add(object2);
        return Collections.unmodifiableSet(set0);
    }

    @Deprecated
    public static Set setOf(Object[] arr_object) {
        switch(arr_object.length) {
            case 0: {
                return Collections.emptySet();
            }
            case 1: {
                return Collections.singleton(arr_object[0]);
            }
            case 2: {
                Object object0 = arr_object[0];
                Object object1 = arr_object[1];
                Set set1 = g.b(2, false);
                set1.add(object0);
                set1.add(object1);
                return Collections.unmodifiableSet(set1);
            }
            case 3: {
                return g.setOf(arr_object[0], arr_object[1], arr_object[2]);
            }
            case 4: {
                Object object2 = arr_object[0];
                Object object3 = arr_object[1];
                Object object4 = arr_object[2];
                Object object5 = arr_object[3];
                Set set2 = g.b(4, false);
                set2.add(object2);
                set2.add(object3);
                set2.add(object4);
                set2.add(object5);
                return Collections.unmodifiableSet(set2);
            }
            default: {
                Set set0 = g.b(arr_object.length, false);
                Collections.addAll(set0, arr_object);
                return Collections.unmodifiableSet(set0);
            }
        }
    }
}

