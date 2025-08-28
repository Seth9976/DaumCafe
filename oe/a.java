package oe;

public interface a extends b, c {
    @Override  // oe.c
    void onComplete();

    @Override  // oe.c
    void onError(Throwable arg1);

    @Override  // oe.c
    void onNext(Object arg1);

    @Override  // oe.c
    void onSubscribe(d arg1);

    @Override  // oe.b
    void subscribe(c arg1);
}

