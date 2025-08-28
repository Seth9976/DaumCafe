package N4;

public interface r extends d, f, g {
    @Override  // N4.d
    void onCanceled();

    @Override  // N4.f
    void onFailure(Exception arg1);

    @Override  // N4.g
    void onSuccess(Object arg1);
}

