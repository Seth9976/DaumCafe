package kotlin.collections;

import V7.g;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public abstract class p extends AbstractMap implements g, Map {
    @Override
    public final Set entrySet() {
        return this.getEntries();
    }

    public abstract Set getEntries();

    public Set getKeys() {
        return super.keySet();
    }

    public int getSize() {
        return super.size();
    }

    public Collection getValues() {
        return super.values();
    }

    @Override
    public final Set keySet() {
        return this.getKeys();
    }

    @Override
    public abstract Object put(Object arg1, Object arg2);

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public final Collection values() {
        return this.getValues();
    }
}

