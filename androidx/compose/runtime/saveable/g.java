package androidx.compose.runtime.saveable;

import U7.a;
import U7.l;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.collections.h0;

public final class g implements e {
    public final l a;
    public final Map b;
    public final LinkedHashMap c;

    public g(Map map0, l l0) {
        super();
        Map map1;
        this.a = l0;
        if(map0 == null) {
            map1 = new LinkedHashMap();
        }
        else {
            map1 = G0.toMutableMap(map0);
            if(map1 == null) {
                map1 = new LinkedHashMap();
            }
        }
        this.b = map1;
        this.c = new LinkedHashMap();
    }

    public static final Map access$getValueProviders$p(g g0) {
        return g0.c;
    }

    @Override  // androidx.compose.runtime.saveable.e
    public boolean canBeSaved(Object object0) {
        return ((Boolean)this.a.invoke(object0)).booleanValue();
    }

    @Override  // androidx.compose.runtime.saveable.e
    public Object consumeRestored(String s) {
        Map map0 = this.b;
        List list0 = (List)map0.remove(s);
        if(list0 != null && !list0.isEmpty()) {
            if(list0.size() > 1) {
                map0.put(s, list0.subList(1, list0.size()));
            }
            return list0.get(0);
        }
        return null;
    }

    @Override  // androidx.compose.runtime.saveable.e
    public Map performSave() {
        Map map0 = G0.toMutableMap(this.b);
        for(Object object0: this.c.entrySet()) {
            String s = (String)((Map.Entry)object0).getKey();
            List list0 = (List)((Map.Entry)object0).getValue();
            if(list0.size() == 1) {
                Object object1 = ((a)list0.get(0)).invoke();
                if(object1 == null) {
                    continue;
                }
                if(!this.canBeSaved(object1)) {
                    throw new IllegalStateException((object1 + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().").toString());
                }
                map0.put(s, h0.arrayListOf(new Object[]{object1}));
            }
            else {
                int v1 = list0.size();
                ArrayList arrayList0 = new ArrayList(v1);
                for(int v = 0; v < v1; ++v) {
                    Object object2 = ((a)list0.get(v)).invoke();
                    if(object2 != null && !this.canBeSaved(object2)) {
                        throw new IllegalStateException((object2 + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().").toString());
                    }
                    arrayList0.add(object2);
                }
                map0.put(s, arrayList0);
            }
        }
        return map0;
    }

    @Override  // androidx.compose.runtime.saveable.e
    public d registerProvider(String s, a a0) {
        if(h.access$fastIsBlank(s)) {
            throw new IllegalArgumentException("Registered key is empty or blank");
        }
        LinkedHashMap linkedHashMap0 = this.c;
        Object object0 = linkedHashMap0.get(s);
        if(object0 == null) {
            object0 = new ArrayList();
            linkedHashMap0.put(s, object0);
        }
        ((List)object0).add(a0);
        return new f(this, s, a0);
    }
}

