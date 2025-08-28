package kotlin.reflect.jvm.internal.impl.utils;

import U7.l;
import java.util.Collection;

public abstract class i {
    public static void a(int v) {
        Object[] arr_object = new Object[3];
        switch(v) {
            case 9: {
                arr_object[0] = "predicate";
                break;
            }
            case 10: 
            case 14: {
                arr_object[0] = "node";
                break;
            }
            case 22: {
                arr_object[0] = "current";
                break;
            }
            case 1: 
            case 5: 
            case 8: 
            case 11: 
            case 15: 
            case 18: 
            case 21: 
            case 23: {
                arr_object[0] = "neighbors";
                break;
            }
            case 2: 
            case 12: 
            case 16: 
            case 19: 
            case 24: {
                arr_object[0] = "visited";
                break;
            }
            case 3: 
            case 6: 
            case 13: 
            case 25: {
                arr_object[0] = "handler";
                break;
            }
            default: {
                arr_object[0] = "nodes";
            }
        }
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch(v) {
            case 7: 
            case 8: 
            case 9: {
                arr_object[2] = "ifAny";
                break;
            }
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 14: 
            case 15: 
            case 16: {
                arr_object[2] = "dfsFromNode";
                break;
            }
            case 17: 
            case 18: 
            case 19: 
            case 20: 
            case 21: {
                arr_object[2] = "topologicalOrder";
                break;
            }
            case 22: 
            case 23: 
            case 24: 
            case 25: {
                arr_object[2] = "doDfs";
                break;
            }
            default: {
                arr_object[2] = "dfs";
            }
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    public static Object dfs(Collection collection0, e e0, f f0) {
        if(collection0 != null) {
            if(e0 != null) {
                if(f0 != null) {
                    return i.dfs(collection0, e0, new h(), f0);
                }
                i.a(6);
                throw null;
            }
            i.a(5);
            throw null;
        }
        i.a(4);
        throw null;
    }

    public static Object dfs(Collection collection0, e e0, g g0, f f0) {
        if(collection0 != null) {
            if(e0 != null) {
                if(g0 != null) {
                    if(f0 != null) {
                        for(Object object0: collection0) {
                            i.doDfs(object0, e0, g0, f0);
                        }
                        return f0.result();
                    }
                    i.a(3);
                    throw null;
                }
                i.a(2);
                throw null;
            }
            i.a(1);
            throw null;
        }
        i.a(0);
        throw null;
    }

    public static void doDfs(Object object0, e e0, g g0, f f0) {
        if(object0 != null) {
            if(e0 != null) {
                if(g0 != null) {
                    if(f0 != null) {
                        if(!((h)g0).checkAndMarkVisited(object0)) {
                            return;
                        }
                        if(!f0.beforeChildren(object0)) {
                            return;
                        }
                        for(Object object1: e0.getNeighbors(object0)) {
                            i.doDfs(object1, e0, ((h)g0), f0);
                        }
                        f0.afterChildren(object0);
                        return;
                    }
                    i.a(25);
                    throw null;
                }
                i.a(24);
                throw null;
            }
            i.a(23);
            throw null;
        }
        i.a(22);
        throw null;
    }

    public static Boolean ifAny(Collection collection0, e e0, l l0) {
        if(collection0 != null) {
            if(e0 != null) {
                if(l0 != null) {
                    return (Boolean)i.dfs(collection0, e0, new b(new boolean[1], l0));
                }
                i.a(9);
                throw null;
            }
            i.a(8);
            throw null;
        }
        i.a(7);
        throw null;
    }
}

