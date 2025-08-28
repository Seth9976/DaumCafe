package androidx.window.layout;

import android.app.Activity;
import androidx.core.util.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

public final class G implements H {
    public static final D Companion = null;
    public static final boolean DEBUG = false;
    public h a;
    public final CopyOnWriteArrayList b;
    public static volatile G c;
    public static final ReentrantLock d;

    static {
        G.Companion = new D(null);
        G.d = new ReentrantLock();
    }

    public G(h h0) {
        super();
        this.a = h0;
        this.b = new CopyOnWriteArrayList();
        h h1 = this.a;
        if(h1 != null) {
            ((C)h1).setExtensionCallback(new E(this));
        }
    }

    public static final G access$getGlobalInstance$cp() {
        return G.c;
    }

    public static final ReentrantLock access$getGlobalLock$cp() {
        return G.d;
    }

    public static final void access$setGlobalInstance$cp(G g0) {
        G.c = g0;
    }

    public final h getWindowExtension() {
        return this.a;
    }

    public final CopyOnWriteArrayList getWindowLayoutChangeCallbacks() {
        return this.b;
    }

    public static void getWindowLayoutChangeCallbacks$annotations() {
    }

    @Override  // androidx.window.layout.H
    public void registerLayoutChangeCallback(Activity activity0, Executor executor0, a a0) {
        N n0;
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(executor0, "executor");
        A.checkNotNullParameter(a0, "callback");
        ReentrantLock reentrantLock0 = G.d;
        reentrantLock0.lock();
        try {
            h h0 = this.getWindowExtension();
            if(h0 != null) {
                CopyOnWriteArrayList copyOnWriteArrayList0 = this.b;
                boolean z = false;
                if(copyOnWriteArrayList0 == null || !copyOnWriteArrayList0.isEmpty()) {
                    for(Object object0: copyOnWriteArrayList0) {
                        if(A.areEqual(((F)object0).getActivity(), activity0)) {
                            z = true;
                            break;
                        }
                        if(false) {
                            break;
                        }
                    }
                }
                F f0 = new F(activity0, executor0, a0);
                this.getWindowLayoutChangeCallbacks().add(f0);
                if(z) {
                    Object object1 = null;
                    Iterator iterator1 = this.getWindowLayoutChangeCallbacks().iterator();
                    while(true) {
                        n0 = null;
                        if(!iterator1.hasNext()) {
                            break;
                        }
                        Object object2 = iterator1.next();
                        if(A.areEqual(activity0, ((F)object2).getActivity())) {
                            object1 = object2;
                            break;
                        }
                    }
                    if(((F)object1) != null) {
                        n0 = ((F)object1).getLastInfo();
                    }
                    if(n0 != null) {
                        f0.accept(n0);
                    }
                }
                else {
                    ((C)h0).onWindowLayoutChangeListenerAdded(activity0);
                }
                goto label_33;
            }
            goto label_35;
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
    label_33:
        reentrantLock0.unlock();
        return;
        try {
        label_35:
            a0.accept(new N(h0.emptyList()));
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
    }

    public final void setWindowExtension(h h0) {
        this.a = h0;
    }

    @Override  // androidx.window.layout.H
    public void unregisterLayoutChangeCallback(a a0) {
        A.checkNotNullParameter(a0, "callback");
        ReentrantLock reentrantLock0 = G.d;
        __monitor_enter(reentrantLock0);
        try {
            if(this.getWindowExtension() != null) {
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: this.getWindowLayoutChangeCallbacks()) {
                    F f0 = (F)object0;
                    if(f0.getCallback() == a0) {
                        A.checkNotNullExpressionValue(f0, "callbackWrapper");
                        arrayList0.add(f0);
                    }
                }
                this.getWindowLayoutChangeCallbacks().removeAll(arrayList0);
                Iterator iterator1 = arrayList0.iterator();
            alab1:
                while(true) {
                    if(!iterator1.hasNext()) {
                        goto label_32;
                    }
                    Object object1 = iterator1.next();
                    Activity activity0 = ((F)object1).getActivity();
                    CopyOnWriteArrayList copyOnWriteArrayList0 = this.b;
                    if(copyOnWriteArrayList0 == null || !copyOnWriteArrayList0.isEmpty()) {
                        for(Object object2: copyOnWriteArrayList0) {
                            if(A.areEqual(((F)object2).getActivity(), activity0)) {
                                continue alab1;
                            }
                            if(false) {
                                break;
                            }
                        }
                    }
                    h h0 = this.a;
                    if(h0 != null) {
                        ((C)h0).onWindowLayoutChangeListenerRemoved(activity0);
                    }
                }
            }
            goto label_34;
        }
        catch(Throwable throwable0) {
        }
        __monitor_exit(reentrantLock0);
        throw throwable0;
    label_32:
        __monitor_exit(reentrantLock0);
        return;
    label_34:
        __monitor_exit(reentrantLock0);
    }
}

