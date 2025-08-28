package G5;

import Bd.e;
import Z5.a;
import Z5.b;
import Z5.c;
import Z5.d;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

public final class q implements c, d {
    public final HashMap a;
    public ArrayDeque b;
    public final Executor c;

    public q(Executor executor0) {
        super();
        this.a = new HashMap();
        this.b = new ArrayDeque();
        this.c = executor0;
    }

    @Override  // Z5.c
    public void publish(a a0) {
        v.checkNotNull(a0);
        __monitor_enter(this);
        try {
            ArrayDeque arrayDeque0 = this.b;
            if(arrayDeque0 != null) {
                arrayDeque0.add(a0);
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_9:
        __monitor_exit(this);
        return;
    label_11:
        __monitor_exit(this);
        __monitor_enter(this);
        try {
            Map map0 = (Map)this.a.get(a0.getType());
            Set set0 = map0 == null ? Collections.emptySet() : map0.entrySet();
        }
        catch(Throwable throwable1) {
            __monitor_exit(this);
            throw throwable1;
        }
        __monitor_exit(this);
        for(Object object0: set0) {
            ((Executor)((Map.Entry)object0).getValue()).execute(new e(3, ((Map.Entry)object0), a0));
        }
    }

    @Override  // Z5.d
    public void subscribe(Class class0, b b0) {
        this.subscribe(class0, this.c, b0);
    }

    @Override  // Z5.d
    public void subscribe(Class class0, Executor executor0, b b0) {
        __monitor_enter(this);
        try {
            v.checkNotNull(class0);
            v.checkNotNull(b0);
            v.checkNotNull(executor0);
            if(!this.a.containsKey(class0)) {
                ConcurrentHashMap concurrentHashMap0 = new ConcurrentHashMap();
                this.a.put(class0, concurrentHashMap0);
            }
            ((ConcurrentHashMap)this.a.get(class0)).put(b0, executor0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // Z5.d
    public void unsubscribe(Class class0, b b0) {
        __monitor_enter(this);
        try {
            v.checkNotNull(class0);
            v.checkNotNull(b0);
            if(this.a.containsKey(class0)) {
                ConcurrentHashMap concurrentHashMap0 = (ConcurrentHashMap)this.a.get(class0);
                concurrentHashMap0.remove(b0);
                if(concurrentHashMap0.isEmpty()) {
                    this.a.remove(class0);
                }
                goto label_12;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_12:
        __monitor_exit(this);
        return;
    label_14:
        __monitor_exit(this);
    }
}

