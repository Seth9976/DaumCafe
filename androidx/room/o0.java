package androidx.room;

import androidx.lifecycle.S;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;

public abstract class o0 extends S {
    public final RoomDatabase a;
    public final u b;
    public final boolean c;
    public final n0 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;
    public final m h;

    public o0(RoomDatabase roomDatabase0, u u0, boolean z, String[] arr_s, s s0) {
        super();
        m m0;
        this.a = roomDatabase0;
        this.b = u0;
        this.c = z;
        this.d = new n0(arr_s, this);
        this.e = new AtomicBoolean(true);
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        if(!roomDatabase0.inCompatibilityMode$room_runtime_release()) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        else if(z) {
            m0 = roomDatabase0.getTransactionContext$room_runtime_release();
        }
        else {
            m0 = roomDatabase0.getQueryContext();
        }
        this.h = m0;
    }

    public static final void access$invalidated(o0 o00) {
        boolean z = o00.hasActiveObservers();
        if(o00.e.compareAndSet(false, true) && z) {
            V v0 = o00.a.getCoroutineScope();
            RoomTrackingLiveData.invalidated.1 roomTrackingLiveData$invalidated$10 = new RoomTrackingLiveData.invalidated.1(o00, null);
            l.launch$default(v0, o00.h, null, roomTrackingLiveData$invalidated$10, 2, null);
        }
    }

    public static final Object access$refresh(o0 o00, d d0) {
        o0 o01;
        int v1;
        RoomTrackingLiveData.refresh.1 roomTrackingLiveData$refresh$10;
        o00.getClass();
        if(d0 instanceof RoomTrackingLiveData.refresh.1) {
            roomTrackingLiveData$refresh$10 = (RoomTrackingLiveData.refresh.1)d0;
            int v = roomTrackingLiveData$refresh$10.label;
            if((v & 0x80000000) == 0) {
                roomTrackingLiveData$refresh$10 = new RoomTrackingLiveData.refresh.1(o00, d0);
            }
            else {
                roomTrackingLiveData$refresh$10.label = v ^ 0x80000000;
            }
        }
        else {
            roomTrackingLiveData$refresh$10 = new RoomTrackingLiveData.refresh.1(o00, d0);
        }
        Object object0 = roomTrackingLiveData$refresh$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(roomTrackingLiveData$refresh$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(o00.g.compareAndSet(false, true)) {
                    o00.a.getInvalidationTracker().addWeakObserver(o00.d);
                }
                goto label_27;
            }
            case 1: {
                v1 = roomTrackingLiveData$refresh$10.I$0;
                o01 = (o0)roomTrackingLiveData$refresh$10.L$0;
                try {
                    try {
                        r.throwOnFailure(object0);
                    }
                    catch(Exception exception0) {
                        throw new RuntimeException("Exception while computing database live data.", exception0);
                    }
                    while(true) {
                    label_21:
                        if(!o01.e.compareAndSet(true, false)) {
                            if(v1 != 0) {
                                o01.postValue(object0);
                            }
                            break alab1;
                        }
                        goto label_36;
                    }
                }
                catch(Throwable throwable0) {
                    o01.f.set(false);
                    throw throwable0;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        o01.f.set(false);
        while(v1 != 0 && o01.e.get()) {
            o00 = o01;
        label_27:
            if(o00.f.compareAndSet(false, true)) {
                object0 = null;
                o01 = o00;
                v1 = 0;
                goto label_21;
            }
            o01 = o00;
            v1 = 0;
        }
        return L.INSTANCE;
        try {
            try {
            label_36:
                roomTrackingLiveData$refresh$10.L$0 = o01;
                roomTrackingLiveData$refresh$10.I$0 = 1;
                roomTrackingLiveData$refresh$10.label = 1;
                object0 = o01.compute(roomTrackingLiveData$refresh$10);
            }
            catch(Exception exception0) {
                throw new RuntimeException("Exception while computing database live data.", exception0);
            }
        }
        catch(Throwable throwable0) {
            o01.f.set(false);
            throw throwable0;
        }
        if(object0 != object1) {
            v1 = 1;
            goto label_21;
        }
        return object1;
    }

    public abstract Object compute(d arg1);

    @Override  // androidx.lifecycle.S
    public final void onActive() {
        super.onActive();
        this.b.onActive(this);
        V v0 = this.a.getCoroutineScope();
        RoomTrackingLiveData.onActive.1 roomTrackingLiveData$onActive$10 = new RoomTrackingLiveData.onActive.1(this, null);
        l.launch$default(v0, this.h, null, roomTrackingLiveData$onActive$10, 2, null);
    }

    @Override  // androidx.lifecycle.S
    public final void onInactive() {
        super.onInactive();
        this.b.onInactive(this);
    }
}

