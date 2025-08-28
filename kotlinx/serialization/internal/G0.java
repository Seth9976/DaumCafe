package kotlinx.serialization.internal;

import J8.e;
import J8.f;
import J8.h;
import J8.l;
import Z7.B;
import Z7.n;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.p;
import kotlinx.serialization.descriptors.r;

public abstract class g0 extends a {
    public final b a;
    public final b b;

    public g0(b b0, b b1, s s0) {
        super(null);
        this.a = b0;
        this.b = b1;
    }

    public final void a(f f0, int v, Map map0, boolean z) {
        int v1;
        A.checkNotNullParameter(f0, "decoder");
        A.checkNotNullParameter(map0, "builder");
        Object object0 = e.decodeSerializableElement$default(f0, this.getDescriptor(), v, this.a, null, 8, null);
        if(z) {
            v1 = f0.decodeElementIndex(this.getDescriptor());
            if(v1 != v + 1) {
                throw new IllegalArgumentException(("Value must follow key in a map, index for key: " + v + ", returned index for value: " + v1).toString());
            }
        }
        else {
            v1 = v + 1;
        }
        map0.put(object0, (!map0.containsKey(object0) || this.b.getDescriptor().getKind() instanceof p ? e.decodeSerializableElement$default(f0, this.getDescriptor(), v1, this.b, null, 8, null) : f0.decodeSerializableElement(this.getDescriptor(), v1, this.b, G0.getValue(map0, object0))));
    }

    @Override  // kotlinx.serialization.internal.a
    public abstract r getDescriptor();

    public final b getKeySerializer() {
        return this.a;
    }

    public final b getValueSerializer() {
        return this.b;
    }

    @Override  // kotlinx.serialization.internal.a
    public void readAll(f f0, Object object0, int v, int v1) {
        A.checkNotNullParameter(f0, "decoder");
        A.checkNotNullParameter(((Map)object0), "builder");
        if(v1 < 0) {
            throw new IllegalArgumentException("Size must be known in advance when using READ_ALL");
        }
        n n0 = B.step(B.until(0, v1 * 2), 2);
        int v2 = n0.getFirst();
        int v3 = n0.getLast();
        int v4 = n0.getStep();
        if(v4 > 0 && v2 <= v3 || v4 < 0 && v3 <= v2) {
            while(true) {
                this.a(f0, v + v2, ((Map)object0), false);
                if(v2 == v3) {
                    break;
                }
                v2 += v4;
            }
        }
    }

    @Override  // kotlinx.serialization.internal.a
    public void readElement(f f0, int v, Object object0, boolean z) {
        this.a(f0, v, ((Map)object0), z);
    }

    @Override  // kotlinx.serialization.internal.a
    public void serialize(l l0, Object object0) {
        A.checkNotNullParameter(l0, "encoder");
        int v = this.collectionSize(object0);
        r r0 = this.getDescriptor();
        h h0 = l0.beginCollection(r0, v);
        int v1 = 0;
        Iterator iterator0 = this.collectionIterator(object0);
        while(iterator0.hasNext()) {
            Object object1 = iterator0.next();
            Object object2 = ((Map.Entry)object1).getKey();
            Object object3 = ((Map.Entry)object1).getValue();
            int v2 = v1 + 1;
            h0.encodeSerializableElement(this.getDescriptor(), v1, this.getKeySerializer(), object2);
            v1 += 2;
            h0.encodeSerializableElement(this.getDescriptor(), v2, this.getValueSerializer(), object3);
        }
        h0.endStructure(r0);
    }
}

