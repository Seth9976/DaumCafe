package com.kakao.kphotopicker.util;

import android.util.Log;
import androidx.lifecycle.F;
import androidx.lifecycle.X;
import androidx.lifecycle.Y;
import com.kakao.kphotopicker.d;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u0013*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0013B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\'\u0010\n\u001A\u00020\t2\u0006\u0010\u0006\u001A\u00020\u00052\u000E\u0010\b\u001A\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0007H\u0017¢\u0006\u0004\b\n\u0010\u000BJ\u0019\u0010\r\u001A\u00020\t2\b\u0010\f\u001A\u0004\u0018\u00018\u0000H\u0017¢\u0006\u0004\b\r\u0010\u000EJ\u000F\u0010\u000F\u001A\u00020\tH\u0007¢\u0006\u0004\b\u000F\u0010\u0004R\u0014\u0010\u0011\u001A\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/kakao/kphotopicker/util/SingleLiveEvent;", "T", "Landroidx/lifecycle/X;", "<init>", "()V", "Landroidx/lifecycle/F;", "owner", "Landroidx/lifecycle/Y;", "observer", "Lkotlin/L;", "observe", "(Landroidx/lifecycle/F;Landroidx/lifecycle/Y;)V", "t", "setValue", "(Ljava/lang/Object;)V", "call", "Ljava/util/concurrent/atomic/AtomicBoolean;", "pending", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Companion", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class SingleLiveEvent extends X {
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/kakao/kphotopicker/util/SingleLiveEvent$Companion;", "", "()V", "TAG", "", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion = null;
    private static final String TAG = "SingleLiveEvent";
    private final AtomicBoolean pending;

    static {
        SingleLiveEvent.Companion = new Companion(null);
    }

    public SingleLiveEvent() {
        super();
        this.pending = new AtomicBoolean(false);
    }

    public static void b(SingleLiveEvent singleLiveEvent0, Y y0, Object object0) {
        SingleLiveEvent.observe$lambda$0(singleLiveEvent0, y0, object0);
    }

    public final void call() {
        this.setValue(null);
    }

    @Override  // androidx.lifecycle.S
    public void observe(F f0, Y y0) {
        A.checkNotNullParameter(f0, "owner");
        A.checkNotNullParameter(y0, "observer");
        if(this.hasActiveObservers()) {
            Log.w("SingleLiveEvent", "Multiple observers registered but only one will be notified of changes.");
        }
        super.observe(f0, new d(2, this, y0));
    }

    private static final void observe$lambda$0(SingleLiveEvent singleLiveEvent0, Y y0, Object object0) {
        A.checkNotNullParameter(singleLiveEvent0, "this$0");
        A.checkNotNullParameter(y0, "$observer");
        if(singleLiveEvent0.pending.compareAndSet(true, false)) {
            y0.onChanged(object0);
        }
    }

    @Override  // androidx.lifecycle.X
    public void setValue(Object object0) {
        this.pending.set(true);
        super.setValue(object0);
    }
}

