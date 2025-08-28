package kotlin.io;

import U7.p;
import java.io.File;
import java.io.IOException;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class s implements p {
    public final p b;

    public s(p p0) {
        super();
        this.b = p0;
    }

    @Override  // U7.p
    public final Object invoke(Object object0, Object object1) {
        A.checkNotNullParameter(((File)object0), "f");
        A.checkNotNullParameter(((IOException)object1), "e");
        if(this.b.invoke(((File)object0), ((IOException)object1)) == OnErrorAction.TERMINATE) {
            throw new TerminateException(((File)object0));
        }
        return L.INSTANCE;
    }
}

