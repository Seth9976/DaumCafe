package okhttp3.internal.connection;

import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;
import okhttp3.I0;

public final class t {
    public final List a;
    public int b;

    public t(List list0) {
        A.checkNotNullParameter(list0, "routes");
        super();
        this.a = list0;
    }

    public final List getRoutes() {
        return this.a;
    }

    public final boolean hasNext() {
        return this.b < this.a.size();
    }

    public final I0 next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        int v = this.b;
        this.b = v + 1;
        return (I0)this.a.get(v);
    }
}

