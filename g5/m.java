package G5;

import U5.a;
import android.util.Log;
import c6.b;
import com.bumptech.glide.h;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import com.google.firebase.components.MissingDependencyException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

public final class m implements d, a {
    public final HashMap a;
    public final HashMap b;
    public final HashMap c;
    public final ArrayList d;
    public final HashSet e;
    public final q f;
    public final AtomicReference g;
    public final j h;
    public static final k i;

    static {
        m.i = new k(0);
    }

    @Deprecated
    public m(Executor executor0, Iterable iterable0, c[] arr_c) {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: iterable0) {
            arrayList0.add(new e(((ComponentRegistrar)object0), 1));
        }
        this(executor0, arrayList0, Arrays.asList(arr_c), j.NOOP);
    }

    public m(Executor executor0, ArrayList arrayList0, List list0, j j0) {
        super();
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.e = new HashSet();
        this.g = new AtomicReference();
        q q0 = new q(executor0);
        this.f = q0;
        this.h = j0;
        ArrayList arrayList1 = new ArrayList();
        arrayList1.add(c.of(q0, q.class, new Class[]{Z5.d.class, Z5.c.class}));
        arrayList1.add(c.of(this, a.class, new Class[0]));
        for(Object object0: list0) {
            c c0 = (c)object0;
            if(c0 != null) {
                arrayList1.add(c0);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for(Object object1: arrayList0) {
            arrayList2.add(object1);
        }
        this.d = arrayList2;
        this.a(arrayList1);
    }

    public final void a(ArrayList arrayList0) {
        Iterator iterator0;
        ArrayList arrayList1 = new ArrayList();
        __monitor_enter(this);
        try {
            iterator0 = this.d.iterator();
            while(true) {
            label_3:
                if(!iterator0.hasNext()) {
                    Iterator iterator1 = arrayList0.iterator();
                    while(iterator1.hasNext()) {
                        Object object0 = iterator1.next();
                        Object[] arr_object = ((c)object0).getProvidedInterfaces().toArray();
                        int v = 0;
                    label_9:
                        if(v >= arr_object.length) {
                            continue;
                        }
                        Object object1 = arr_object[v];
                        if(object1.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if(!this.e.contains(object1.toString())) {
                                this.e.add(object1.toString());
                                ++v;
                                goto label_9;
                            }
                            iterator1.remove();
                            continue;
                        }
                        ++v;
                        goto label_9;
                    }
                    if(this.a.isEmpty()) {
                        h.v(arrayList0);
                    }
                    else {
                        ArrayList arrayList2 = new ArrayList(this.a.keySet());
                        arrayList2.addAll(arrayList0);
                        h.v(arrayList2);
                    }
                    for(Object object2: arrayList0) {
                        r r0 = new r(new A5.d(1, this, ((c)object2)));
                        this.a.put(((c)object2), r0);
                    }
                    arrayList1.addAll(this.d(arrayList0));
                    arrayList1.addAll(this.e());
                    this.c();
                    break;
                }
                goto label_44;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        for(Object object3: arrayList1) {
            ((Runnable)object3).run();
        }
        Boolean boolean0 = (Boolean)this.g.get();
        if(boolean0 != null) {
            this.b(this.a, boolean0.booleanValue());
        }
        return;
        try {
        label_44:
            Object object4 = iterator0.next();
            c6.c c0 = (c6.c)object4;
            try {
                ComponentRegistrar componentRegistrar0 = (ComponentRegistrar)c0.get();
                if(componentRegistrar0 == null) {
                    goto label_3;
                }
                arrayList0.addAll(this.h.processRegistrar(componentRegistrar0));
                iterator0.remove();
            }
            catch(InvalidRegistrarException invalidRegistrarException0) {
                iterator0.remove();
                Log.w("ComponentDiscovery", "Invalid component registrar.", invalidRegistrarException0);
            }
            goto label_3;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    }

    public final void b(HashMap hashMap0, boolean z) {
        for(Object object0: hashMap0.entrySet()) {
            c c0 = (c)((Map.Entry)object0).getKey();
            c6.c c1 = (c6.c)((Map.Entry)object0).getValue();
            if(c0.isAlwaysEager() || c0.isEagerInDefaultApp() && z) {
                c1.get();
            }
        }
        q q0 = this.f;
        __monitor_enter(q0);
        ArrayDeque arrayDeque0 = q0.b;
        if(arrayDeque0 == null) {
            arrayDeque0 = null;
        }
        else {
            q0.b = null;
        }
        __monitor_exit(q0);
        if(arrayDeque0 != null) {
            for(Object object1: arrayDeque0) {
                q0.publish(((Z5.a)object1));
            }
        }
    }

    public static l builder(Executor executor0) {
        return new l(executor0);
    }

    public final void c() {
        for(Object object0: this.a.keySet()) {
            c c0 = (c)object0;
            for(Object object1: c0.getDependencies()) {
                p p0 = (p)object1;
                if(p0.isSet()) {
                    HashMap hashMap0 = this.c;
                    if(!hashMap0.containsKey(p0.getInterface())) {
                        Set set0 = Collections.emptySet();
                        s s0 = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
                        s0.b = null;
                        s0.a = Collections.newSetFromMap(new ConcurrentHashMap());
                        s0.a.addAll(set0);
                        hashMap0.put(p0.getInterface(), s0);
                        continue;
                    }
                }
                HashMap hashMap1 = this.b;
                if(!hashMap1.containsKey(p0.getInterface())) {
                    if(p0.isRequired()) {
                        throw new MissingDependencyException("Unsatisfied dependency for component " + c0 + ": " + p0.getInterface());
                    }
                    if(!p0.isSet()) {
                        hashMap1.put(p0.getInterface(), new u(u.c, u.d));
                    }
                }
            }
        }
    }

    public final ArrayList d(ArrayList arrayList0) {
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: arrayList0) {
            c c0 = (c)object0;
            if(c0.isValue()) {
                c6.c c1 = (c6.c)this.a.get(c0);
                for(Object object1: c0.getProvidedInterfaces()) {
                    x x0 = (x)object1;
                    HashMap hashMap0 = this.b;
                    if(hashMap0.containsKey(x0)) {
                        arrayList1.add(new Bd.e(1, ((u)(((c6.c)hashMap0.get(x0)))), c1));
                    }
                    else {
                        hashMap0.put(x0, c1);
                    }
                }
            }
        }
        return arrayList1;
    }

    @Override  // U5.a
    public void discoverComponents() {
        __monitor_enter(this);
        try {
            if(this.d.isEmpty()) {
                goto label_6;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_6:
        __monitor_exit(this);
        return;
    label_8:
        __monitor_exit(this);
        this.a(new ArrayList());
    }

    public final ArrayList e() {
        ArrayList arrayList0 = new ArrayList();
        HashMap hashMap0 = new HashMap();
        for(Object object0: this.a.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            c c0 = (c)map$Entry0.getKey();
            if(!c0.isValue()) {
                c6.c c1 = (c6.c)map$Entry0.getValue();
                for(Object object1: c0.getProvidedInterfaces()) {
                    x x0 = (x)object1;
                    if(!hashMap0.containsKey(x0)) {
                        hashMap0.put(x0, new HashSet());
                    }
                    ((Set)hashMap0.get(x0)).add(c1);
                }
            }
        }
        for(Object object2: hashMap0.entrySet()) {
            Map.Entry map$Entry1 = (Map.Entry)object2;
            Object object3 = map$Entry1.getKey();
            HashMap hashMap1 = this.c;
            if(hashMap1.containsKey(object3)) {
                s s1 = (s)hashMap1.get(map$Entry1.getKey());
                for(Object object4: ((Set)map$Entry1.getValue())) {
                    arrayList0.add(new Bd.e(2, s1, ((c6.c)object4)));
                }
            }
            else {
                x x1 = (x)map$Entry1.getKey();
                Set set0 = (Set)(((Collection)map$Entry1.getValue()));
                s s0 = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
                s0.b = null;
                s0.a = Collections.newSetFromMap(new ConcurrentHashMap());
                s0.a.addAll(set0);
                hashMap1.put(x1, s0);
            }
        }
        return arrayList0;
    }

    @Override  // G5.d
    public Object get(x x0) {
        return d.super.get(x0);
    }

    @Override  // G5.d
    public Object get(Class class0) {
        return d.super.get(class0);
    }

    @Override  // G5.d
    public b getDeferred(x x0) {
        c6.c c0 = this.getProvider(x0);
        if(c0 == null) {
            return new u(u.c, u.d);
        }
        return c0 instanceof u ? ((u)c0) : new u(null, c0);
    }

    @Override  // G5.d
    public b getDeferred(Class class0) {
        return d.super.getDeferred(class0);
    }

    @Override  // G5.d
    public c6.c getProvider(x x0) {
        c6.c c0;
        __monitor_enter(this);
        try {
            v.checkNotNull(x0, "Null interface requested.");
            c0 = (c6.c)this.b.get(x0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return c0;
    }

    @Override  // G5.d
    public c6.c getProvider(Class class0) {
        return d.super.getProvider(class0);
    }

    public void initializeAllComponentsForTests() {
        for(Object object0: this.a.values()) {
            ((c6.c)object0).get();
        }
    }

    public void initializeEagerComponents(boolean z) {
        HashMap hashMap0;
        AtomicReference atomicReference0 = this.g;
        Boolean boolean0 = Boolean.valueOf(z);
        do {
            if(atomicReference0.compareAndSet(null, boolean0)) {
                __monitor_enter(this);
                try {
                    hashMap0 = new HashMap(this.a);
                }
                catch(Throwable throwable0) {
                    __monitor_exit(this);
                    throw throwable0;
                }
                __monitor_exit(this);
                this.b(hashMap0, z);
                return;
            }
        }
        while(atomicReference0.get() == null);
    }

    @Override  // G5.d
    public Set setOf(x x0) {
        return d.super.setOf(x0);
    }

    @Override  // G5.d
    public Set setOf(Class class0) {
        return d.super.setOf(class0);
    }

    @Override  // G5.d
    public c6.c setOfProvider(x x0) {
        c6.c c0;
        __monitor_enter(this);
        try {
            c0 = (s)this.c.get(x0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        if(c0 != null) {
            __monitor_exit(this);
            return c0;
        }
        __monitor_exit(this);
        return m.i;
    }

    @Override  // G5.d
    public c6.c setOfProvider(Class class0) {
        return d.super.setOfProvider(class0);
    }
}

