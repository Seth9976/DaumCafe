package androidx.datastore.preferences.protobuf;

import java.util.Map.Entry;

public final class n1 implements Map.Entry {
    public Map.Entry b;

    public p1 getField() {
        return (p1)this.b.getValue();
    }

    @Override
    public Object getKey() {
        return this.b.getKey();
    }

    @Override
    public Object getValue() {
        p1 p10 = (p1)this.b.getValue();
        return p10 == null ? null : p10.getValue();
    }

    @Override
    public Object setValue(Object object0) {
        if(!(object0 instanceof J1)) {
            throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
        }
        return ((p1)this.b.getValue()).setValue(((J1)object0));
    }
}

