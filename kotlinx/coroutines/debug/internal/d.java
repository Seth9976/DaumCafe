package kotlinx.coroutines.debug.internal;

import V7.f;
import java.util.Map.Entry;
import kotlin.KotlinNothingValueException;

public final class d implements f, Map.Entry {
    public final Object b;
    public final Object c;

    public d(Object object0, Object object1) {
        super();
        this.b = object0;
        this.c = object1;
    }

    @Override
    public Object getKey() {
        return this.b;
    }

    @Override
    public Object getValue() {
        return this.c;
    }

    @Override
    public Object setValue(Object object0) {
        kotlinx.coroutines.debug.internal.f.access$noImpl();
        throw new KotlinNothingValueException();
    }
}

