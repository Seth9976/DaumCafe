package androidx.compose.ui.text.font;

public interface q {
    public static final o Companion = null;
    public static final long MaximumAsyncTimeoutMillis = 15000L;

    static {
        q.Companion = o.a;
    }

    default int getLoadingStrategy-PKNRLFQ() {
        return E.Companion.getBlocking-PKNRLFQ();
    }

    int getStyle-_-LCdwA();

    T getWeight();
}

