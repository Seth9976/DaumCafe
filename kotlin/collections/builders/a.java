package kotlin.collections.builders;

import java.util.Map.Entry;
import kotlin.collections.q;
import kotlin.jvm.internal.A;

public abstract class a extends q {
    public a() {
        super();
    }

    @Override
    public final boolean contains(Object object0) {
        return object0 instanceof Map.Entry ? this.contains(((Map.Entry)object0)) : false;
    }

    public final boolean contains(Map.Entry map$Entry0) {
        A.checkNotNullParameter(map$Entry0, "element");
        return this.containsEntry(map$Entry0);
    }

    public abstract boolean containsEntry(Map.Entry arg1);

    @Override
    public final boolean remove(Object object0) {
        return object0 instanceof Map.Entry ? this.remove(((Map.Entry)object0)) : false;
    }

    public boolean remove(Map.Entry map$Entry0) {
        return super.remove(map$Entry0);
    }
}

