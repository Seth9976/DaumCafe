package kotlin.coroutines;

import U7.p;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001A\u00020\tH\u0002J(\u0010\n\u001A\u0004\u0018\u0001H\u000B\"\b\b\u0000\u0010\u000B*\u00020\f2\f\u0010\r\u001A\b\u0012\u0004\u0012\u0002H\u000B0\u000EH\u0096\u0002¢\u0006\u0002\u0010\u000FJ5\u0010\u0010\u001A\u0002H\u0011\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u0012\u001A\u0002H\u00112\u0018\u0010\u0013\u001A\u0014\u0012\u0004\u0012\u0002H\u0011\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u0002H\u00110\u0014H\u0016¢\u0006\u0002\u0010\u0015J\u0011\u0010\u0016\u001A\u00020\u00012\u0006\u0010\u0017\u001A\u00020\u0001H\u0096\u0002J\u0014\u0010\u0018\u001A\u00020\u00012\n\u0010\r\u001A\u0006\u0012\u0002\b\u00030\u000EH\u0016J\b\u0010\u0019\u001A\u00020\u001AH\u0016J\b\u0010\u001B\u001A\u00020\u001CH\u0016R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001D"}, d2 = {"Lkotlin/coroutines/EmptyCoroutineContext;", "Lkotlin/coroutines/CoroutineContext;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", "serialVersionUID", "", "readResolve", "", "get", "E", "Lkotlin/coroutines/CoroutineContext$Element;", "key", "Lkotlin/coroutines/CoroutineContext$Key;", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "fold", "R", "initial", "operation", "Lkotlin/Function2;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "plus", "context", "minusKey", "hashCode", "", "toString", "", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class EmptyCoroutineContext implements Serializable, m {
    public static final EmptyCoroutineContext INSTANCE;
    private static final long serialVersionUID;

    static {
        EmptyCoroutineContext.INSTANCE = new EmptyCoroutineContext();
    }

    private EmptyCoroutineContext() {
        super();
    }

    @Override  // kotlin.coroutines.m
    public Object fold(Object object0, p p0) {
        A.checkNotNullParameter(p0, "operation");
        return object0;
    }

    @Override  // kotlin.coroutines.m
    public k get(l l0) {
        A.checkNotNullParameter(l0, "key");
        return null;
    }

    @Override
    public int hashCode() {
        return 0;
    }

    @Override  // kotlin.coroutines.m
    public m minusKey(l l0) {
        A.checkNotNullParameter(l0, "key");
        return this;
    }

    @Override  // kotlin.coroutines.m
    public m plus(m m0) {
        A.checkNotNullParameter(m0, "context");
        return m0;
    }

    private final Object readResolve() {
        return EmptyCoroutineContext.INSTANCE;
    }

    @Override
    public String toString() {
        return "EmptyCoroutineContext";
    }
}

