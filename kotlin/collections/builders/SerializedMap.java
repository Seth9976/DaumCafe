package kotlin.collections.builders;

import java.io.Externalizable;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.F0;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0017\u0012\u000E\u0010\u0002\u001A\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0010\u0010\u0007\u001A\u00020\b2\u0006\u0010\t\u001A\u00020\nH\u0016J\u0010\u0010\u000B\u001A\u00020\b2\u0006\u0010\f\u001A\u00020\rH\u0016J\b\u0010\u000E\u001A\u00020\u000FH\u0002R\u0016\u0010\u0002\u001A\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0003X\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lkotlin/collections/builders/SerializedMap;", "Ljava/io/Externalizable;", "map", "", "<init>", "(Ljava/util/Map;)V", "()V", "writeExternal", "", "output", "Ljava/io/ObjectOutput;", "readExternal", "input", "Ljava/io/ObjectInput;", "readResolve", "", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
final class SerializedMap implements Externalizable {
    public static final p Companion;
    private Map map;
    private static final long serialVersionUID;

    static {
        SerializedMap.Companion = new p(null);
    }

    public SerializedMap() {
        this(G0.emptyMap());
    }

    public SerializedMap(Map map0) {
        A.checkNotNullParameter(map0, "map");
        super();
        this.map = map0;
    }

    @Override
    public void readExternal(ObjectInput objectInput0) {
        A.checkNotNullParameter(objectInput0, "input");
        int v = objectInput0.readByte();
        if(v != 0) {
            throw new InvalidObjectException("Unsupported flags value: " + v);
        }
        int v1 = objectInput0.readInt();
        if(v1 < 0) {
            throw new InvalidObjectException("Illegal size value: " + v1 + '.');
        }
        Map map0 = F0.createMapBuilder(v1);
        for(int v2 = 0; v2 < v1; ++v2) {
            map0.put(objectInput0.readObject(), objectInput0.readObject());
        }
        this.map = F0.build(map0);
    }

    private final Object readResolve() {
        return this.map;
    }

    @Override
    public void writeExternal(ObjectOutput objectOutput0) {
        A.checkNotNullParameter(objectOutput0, "output");
        objectOutput0.writeByte(0);
        objectOutput0.writeInt(this.map.size());
        for(Object object0: this.map.entrySet()) {
            objectOutput0.writeObject(((Map.Entry)object0).getKey());
            objectOutput0.writeObject(((Map.Entry)object0).getValue());
        }
    }
}

