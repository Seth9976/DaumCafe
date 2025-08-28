package io.reactivex.exceptions;

import io.reactivex.internal.util.h;

public abstract class c {
    public static RuntimeException propagate(Throwable throwable0) {
        throw h.wrapOrThrow(throwable0);
    }

    public static void throwIfFatal(Throwable throwable0) {
        if(throwable0 instanceof VirtualMachineError) {
            throw (VirtualMachineError)throwable0;
        }
        if(throwable0 instanceof ThreadDeath) {
            throw (ThreadDeath)throwable0;
        }
        if(throwable0 instanceof LinkageError) {
            throw (LinkageError)throwable0;
        }
    }
}

