package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

public final class d {
    public final HashMap a;
    public final HashMap b;

    public d(HashMap hashMap0) {
        super();
        this.b = hashMap0;
        this.a = new HashMap();
        for(Object object0: hashMap0.entrySet()) {
            Lifecycle.Event lifecycle$Event0 = (Lifecycle.Event)((Map.Entry)object0).getValue();
            List list0 = (List)this.a.get(lifecycle$Event0);
            if(list0 == null) {
                list0 = new ArrayList();
                this.a.put(lifecycle$Event0, list0);
            }
            list0.add(((e)((Map.Entry)object0).getKey()));
        }
    }

    public static void a(List list0, F f0, Lifecycle.Event lifecycle$Event0, Object object0) {
        if(list0 != null) {
            for(int v = list0.size() - 1; v >= 0; --v) {
                e e0 = (e)list0.get(v);
                e0.getClass();
                try {
                    int v1 = e0.a;
                    Method method0 = e0.b;
                    switch(v1) {
                        case 0: {
                            method0.invoke(object0, null);
                            continue;
                        }
                        case 1: {
                            method0.invoke(object0, f0);
                            continue;
                        }
                        default: {
                            if(v1 == 2) {
                                method0.invoke(object0, f0, lifecycle$Event0);
                            }
                            continue;
                        }
                    }
                }
                catch(InvocationTargetException invocationTargetException0) {
                }
                catch(IllegalAccessException illegalAccessException0) {
                    throw new RuntimeException(illegalAccessException0);
                }
                throw new RuntimeException("Failed to call observer method", invocationTargetException0.getCause());
            }
        }
    }
}

