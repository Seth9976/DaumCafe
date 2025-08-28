package N4;

public final class n implements g {
    public final h b;

    public n(h h0) {
        super();
        this.b = h0;
    }

    @Override  // N4.g
    public final void onSuccess(Object object0) {
        Void void0 = (Void)object0;
        ((K)this.b).onCanceled();
    }
}

