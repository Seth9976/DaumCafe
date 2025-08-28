package C7;

import oe.d;

public interface l extends k, d {
    @Override  // oe.d
    void cancel();

    @Override  // C7.k
    void clear();

    @Override  // C7.k
    boolean isEmpty();

    @Override  // C7.k
    boolean offer(Object arg1);

    @Override  // C7.k
    boolean offer(Object arg1, Object arg2);

    @Override  // C7.k
    Object poll();

    @Override  // oe.d
    void request(long arg1);

    @Override  // C7.k
    int requestFusion(int arg1);
}

