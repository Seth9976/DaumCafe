package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.A;
import t8.h;

public abstract class G {
    public final Integer compareTo(G g0) {
        A.checkNotNullParameter(g0, "visibility");
        return this.getDelegate().compareTo(g0.getDelegate());
    }

    public abstract N0 getDelegate();

    public abstract String getInternalDisplayName();

    public final boolean isPublicAPI() {
        return this.getDelegate().isPublicAPI();
    }

    public abstract boolean isVisible(h arg1, q arg2, m arg3, boolean arg4);

    public abstract G normalize();

    @Override
    public final String toString() {
        return this.getDelegate().toString();
    }
}

