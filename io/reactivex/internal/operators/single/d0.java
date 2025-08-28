package io.reactivex.internal.operators.single;

import A7.o;
import java.util.concurrent.Callable;

public abstract class d0 {
    public static Callable emptyThrower() {
        return SingleInternalHelper.NoSuchElementCallable.INSTANCE;
    }

    public static Iterable iterableToFlowable(Iterable iterable0) {
        return new b0(iterable0);
    }

    public static o toFlowable() {
        return SingleInternalHelper.ToFlowable.INSTANCE;
    }

    public static o toObservable() {
        return SingleInternalHelper.ToObservable.INSTANCE;
    }
}

