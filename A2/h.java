package a2;

import java.util.List;
import kotlin.jvm.internal.A;

public final class h extends q {
    public final List a;

    public h(List list0) {
        A.checkNotNullParameter(list0, "kdPhoto");
        super(0);
        this.a = list0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof h ? A.areEqual(this.a, ((h)object0).a) : false;
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public final String toString() {
        return "HistoryLoaded(kdPhoto=" + this.a + ")";
    }
}

