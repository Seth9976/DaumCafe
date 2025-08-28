package n6;

import G5.p;
import T5.a;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class b implements i {
    public final String a;
    public final c b;

    public b(Set set0, c c0) {
        super();
        this.a = b.a(set0);
        this.b = c0;
    }

    public static String a(Set set0) {
        StringBuilder stringBuilder0 = new StringBuilder();
        Iterator iterator0 = set0.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            stringBuilder0.append(((e)object0).getLibraryName());
            stringBuilder0.append('/');
            stringBuilder0.append(((e)object0).getVersion());
            if(iterator0.hasNext()) {
                stringBuilder0.append(' ');
            }
        }
        return stringBuilder0.toString();
    }

    public static G5.c component() {
        return G5.c.builder(i.class).add(p.setOf(e.class)).factory(new a(7)).build();
    }

    @Override  // n6.i
    public String getUserAgent() {
        Set set1;
        c c0 = this.b;
        HashSet hashSet0 = c0.a;
        __monitor_enter(hashSet0);
        try {
            Set set0 = Collections.unmodifiableSet(c0.a);
        }
        catch(Throwable throwable0) {
            __monitor_exit(hashSet0);
            throw throwable0;
        }
        __monitor_exit(hashSet0);
        String s = this.a;
        if(set0.isEmpty()) {
            return s;
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(s);
        stringBuilder0.append(' ');
        HashSet hashSet1 = c0.a;
        __monitor_enter(hashSet1);
        try {
            set1 = Collections.unmodifiableSet(c0.a);
        }
        catch(Throwable throwable1) {
            __monitor_exit(hashSet1);
            throw throwable1;
        }
        __monitor_exit(hashSet1);
        stringBuilder0.append(b.a(set1));
        return stringBuilder0.toString();
    }
}

