package kotlin.jvm.internal;

import kotlin.reflect.d;
import kotlin.reflect.g;

public class FunctionReferenceImpl extends FunctionReference {
    public FunctionReferenceImpl(int v, Class class0, String s, String s1, int v1) {
        super(v, CallableReference.NO_RECEIVER, class0, s, s1, v1);
    }

    public FunctionReferenceImpl(int v, Object object0, Class class0, String s, String s1, int v1) {
        super(v, object0, class0, s, s1, v1);
    }

    public FunctionReferenceImpl(int v, g g0, String s, String s1) {
        Class class0 = ((o)g0).getJClass();
        super(v, CallableReference.NO_RECEIVER, class0, s, s1, !(g0 instanceof d));
    }
}

