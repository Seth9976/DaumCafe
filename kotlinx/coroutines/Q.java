package kotlinx.coroutines;

public abstract class q {
    public static boolean cancel$default(r r0, Throwable throwable0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
        }
        if((v & 1) != 0) {
            throwable0 = null;
        }
        return r0.cancel(throwable0);
    }

    public static Object tryResume$default(r r0, Object object0, Object object1, int v, Object object2) {
        if(object2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryResume");
        }
        if((v & 2) != 0) {
            object1 = null;
        }
        return r0.tryResume(object0, object1);
    }
}

