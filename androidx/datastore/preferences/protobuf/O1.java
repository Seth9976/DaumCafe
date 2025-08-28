package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map.Entry;

public final class o1 implements Iterator {
    public final Iterator b;

    public o1(Iterator iterator0) {
        super();
        this.b = iterator0;
    }

    @Override
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public Map.Entry next() {
        Object object0 = this.b.next();
        if(((Map.Entry)object0).getValue() instanceof p1) {
            Map.Entry map$Entry0 = new n1();  // 初始化器: Ljava/lang/Object;-><init>()V
            map$Entry0.b = (Map.Entry)object0;
            return map$Entry0;
        }
        return (Map.Entry)object0;
    }

    @Override
    public void remove() {
        this.b.remove();
    }
}

