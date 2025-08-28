package C7;

import io.reactivex.disposables.b;

public interface j extends k, b {
    @Override  // C7.k
    void clear();

    @Override  // io.reactivex.disposables.b
    void dispose();

    @Override  // io.reactivex.disposables.b
    boolean isDisposed();

    @Override  // C7.k
    boolean isEmpty();

    @Override  // C7.k
    boolean offer(Object arg1);

    @Override  // C7.k
    boolean offer(Object arg1, Object arg2);

    @Override  // C7.k
    Object poll();

    @Override  // C7.k
    int requestFusion(int arg1);
}

