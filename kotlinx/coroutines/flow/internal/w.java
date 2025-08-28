package kotlinx.coroutines.flow.internal;

import kotlin.jvm.internal.A;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.X;
import kotlinx.coroutines.flow.Y;
import kotlinx.coroutines.flow.e0;

public final class w extends X implements e0 {
    public w(int v) {
        super(1, 0x7FFFFFFF, BufferOverflow.DROP_OLDEST);
        this.tryEmit(v);
    }

    public Integer getValue() {
        Integer integer0;
        __monitor_enter(this);
        try {
            Object[] arr_object = this.i;
            A.checkNotNull(arr_object);
            integer0 = ((Number)Y.access$getBufferAt(arr_object, this.j + ((long)(((int)(this.j() + ((long)this.l) - this.j)))) - 1L)).intValue();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return integer0;
    }

    @Override  // kotlinx.coroutines.flow.e0
    public Object getValue() {
        return this.getValue();
    }

    public final boolean increment(int v) {
        boolean z;
        __monitor_enter(this);
        try {
            Object[] arr_object = this.i;
            A.checkNotNull(arr_object);
            z = this.tryEmit(((int)(((Number)Y.access$getBufferAt(arr_object, this.j + ((long)(((int)(this.j() + ((long)this.l) - this.j)))) - 1L)).intValue() + v)));
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return z;
    }
}

