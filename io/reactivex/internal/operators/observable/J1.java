package io.reactivex.internal.operators.observable;

public interface j1 {
    void innerClose(boolean arg1, ObservableGroupJoin.LeftRightEndObserver arg2);

    void innerCloseError(Throwable arg1);

    void innerComplete(ObservableGroupJoin.LeftRightObserver arg1);

    void innerError(Throwable arg1);

    void innerValue(boolean arg1, Object arg2);
}

