package kotlin.reflect.jvm.internal;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.A;

public final class a0 {
    public final WeakReference a;
    public final int b;

    public a0(ClassLoader classLoader0) {
        A.checkNotNullParameter(classLoader0, "classLoader");
        super();
        this.a = new WeakReference(classLoader0);
        this.b = System.identityHashCode(classLoader0);
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof a0 && this.a.get() == ((a0)object0).a.get();
    }

    @Override
    public int hashCode() {
        return this.b;
    }

    public final void setTemporaryStrongRef(ClassLoader classLoader0) {
    }

    @Override
    public String toString() {
        ClassLoader classLoader0 = (ClassLoader)this.a.get();
        if(classLoader0 != null) {
            String s = classLoader0.toString();
            return s == null ? "<null>" : s;
        }
        return "<null>";
    }
}

