package io.reactivex.internal.disposables;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.functions.N;
import java.util.concurrent.atomic.AtomicReference;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class DisposableHelper extends Enum implements b {
    private static final DisposableHelper[] $VALUES;
    public static final enum DisposableHelper DISPOSED;

    static {
        DisposableHelper.DISPOSED = new DisposableHelper("DISPOSED", 0);
        DisposableHelper.$VALUES = new DisposableHelper[]{DisposableHelper.DISPOSED};
    }

    private DisposableHelper(String s, int v) {
        super(s, v);
    }

    public static boolean dispose(AtomicReference atomicReference0) {
        b b0 = (b)atomicReference0.get();
        DisposableHelper disposableHelper0 = DisposableHelper.DISPOSED;
        if(b0 != disposableHelper0) {
            b b1 = (b)atomicReference0.getAndSet(disposableHelper0);
            if(b1 != disposableHelper0) {
                if(b1 != null) {
                    b1.dispose();
                }
                return true;
            }
        }
        return false;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
    }

    public static boolean isDisposed(b b0) {
        return b0 == DisposableHelper.DISPOSED;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return true;
    }

    public static boolean replace(AtomicReference atomicReference0, b b0) {
        while(true) {
            b b1 = (b)atomicReference0.get();
            if(b1 == DisposableHelper.DISPOSED) {
                if(b0 != null) {
                    b0.dispose();
                }
                return false;
            }
            do {
                if(atomicReference0.compareAndSet(b1, b0)) {
                    return true;
                }
            }
            while(atomicReference0.get() == b1);
        }
    }

    public static void reportDisposableSet() {
        a.onError(new ProtocolViolationException("Disposable already set!"));
    }

    public static boolean set(AtomicReference atomicReference0, b b0) {
        while(true) {
            b b1 = (b)atomicReference0.get();
            if(b1 == DisposableHelper.DISPOSED) {
                if(b0 != null) {
                    b0.dispose();
                }
                return false;
            }
            do {
                if(atomicReference0.compareAndSet(b1, b0)) {
                    if(b1 != null) {
                        b1.dispose();
                    }
                    return true;
                }
            }
            while(atomicReference0.get() == b1);
        }
    }

    public static boolean setOnce(AtomicReference atomicReference0, b b0) {
        N.requireNonNull(b0, "d is null");
        do {
            if(atomicReference0.compareAndSet(null, b0)) {
                return true;
            }
        }
        while(atomicReference0.get() == null);
        b0.dispose();
        if(atomicReference0.get() != DisposableHelper.DISPOSED) {
            DisposableHelper.reportDisposableSet();
        }
        return false;
    }

    public static boolean trySet(AtomicReference atomicReference0, b b0) {
        do {
            if(atomicReference0.compareAndSet(null, b0)) {
                return true;
            }
        }
        while(atomicReference0.get() == null);
        if(atomicReference0.get() == DisposableHelper.DISPOSED) {
            b0.dispose();
        }
        return false;
    }

    public static boolean validate(b b0, b b1) {
        if(b1 == null) {
            a.onError(new NullPointerException("next is null"));
            return false;
        }
        if(b0 != null) {
            b1.dispose();
            DisposableHelper.reportDisposableSet();
            return false;
        }
        return true;
    }

    public static DisposableHelper valueOf(String s) {
        return (DisposableHelper)Enum.valueOf(DisposableHelper.class, s);
    }

    public static DisposableHelper[] values() {
        return (DisposableHelper[])DisposableHelper.$VALUES.clone();
    }
}

