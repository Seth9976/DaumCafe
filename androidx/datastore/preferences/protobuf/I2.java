package androidx.datastore.preferences.protobuf;

import java.util.Collections;
import java.util.List;
import java.util.Map.Entry;

public final class i2 extends o2 {
    public i2() {
        super();
        this.b = Collections.emptyList();
        this.c = Collections.emptyMap();
        this.f = Collections.emptyMap();
    }

    @Override  // androidx.datastore.preferences.protobuf.o2
    public void makeImmutable() {
        if(!this.isImmutable()) {
            for(int v = 0; v < this.getNumArrayEntries(); ++v) {
                Map.Entry map$Entry0 = this.getArrayEntryAt(v);
                if(((W0)(((N0)map$Entry0.getKey()))).isRepeated()) {
                    map$Entry0.setValue(Collections.unmodifiableList(((List)map$Entry0.getValue())));
                }
            }
            for(Object object0: this.getOverflowEntries()) {
                Map.Entry map$Entry1 = (Map.Entry)object0;
                if(((W0)(((N0)map$Entry1.getKey()))).isRepeated()) {
                    map$Entry1.setValue(Collections.unmodifiableList(((List)map$Entry1.getValue())));
                }
            }
        }
        super.makeImmutable();
    }

    @Override  // androidx.datastore.preferences.protobuf.o2
    public Object put(Object object0, Object object1) {
        return super.put(((Comparable)object0), object1);
    }
}

