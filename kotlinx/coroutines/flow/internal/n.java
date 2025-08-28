package kotlinx.coroutines.flow.internal;

public abstract class n {
    public static final int checkIndexOverflow(int v) {
        if(v < 0) {
            throw new ArithmeticException("Index overflow has happened");
        }
        return v;
    }

    public static final void checkOwnership(AbortFlowException abortFlowException0, Object object0) {
        if(abortFlowException0.owner != object0) {
            throw abortFlowException0;
        }
    }
}

