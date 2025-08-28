package kotlin.collections.builders;

import java.io.Externalizable;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.S0;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001E\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u001B\u0012\n\u0010\u0002\u001A\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ\u0010\u0010\t\u001A\u00020\n2\u0006\u0010\u000B\u001A\u00020\fH\u0016J\u0010\u0010\r\u001A\u00020\n2\u0006\u0010\u000E\u001A\u00020\u000FH\u0016J\b\u0010\u0010\u001A\u00020\u0011H\u0002R\u0012\u0010\u0002\u001A\u0006\u0012\u0002\b\u00030\u0003X\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lkotlin/collections/builders/SerializedCollection;", "Ljava/io/Externalizable;", "collection", "", "tag", "", "<init>", "(Ljava/util/Collection;I)V", "()V", "writeExternal", "", "output", "Ljava/io/ObjectOutput;", "readExternal", "input", "Ljava/io/ObjectInput;", "readResolve", "", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SerializedCollection implements Externalizable {
    public static final o Companion = null;
    private Collection collection;
    private static final long serialVersionUID = 0L;
    private final int tag;
    public static final int tagList = 0;
    public static final int tagSet = 1;

    static {
        SerializedCollection.Companion = new o(null);
    }

    public SerializedCollection() {
        this(h0.emptyList(), 0);
    }

    public SerializedCollection(Collection collection0, int v) {
        A.checkNotNullParameter(collection0, "collection");
        super();
        this.collection = collection0;
        this.tag = v;
    }

    @Override
    public void readExternal(ObjectInput objectInput0) {
        Collection collection0;
        A.checkNotNullParameter(objectInput0, "input");
        int v = objectInput0.readByte();
        if((v & -2) != 0) {
            throw new InvalidObjectException("Unsupported flags value: " + v + '.');
        }
        int v1 = 0;
        int v2 = objectInput0.readInt();
        if(v2 < 0) {
            throw new InvalidObjectException("Illegal size value: " + v2 + '.');
        }
        switch(v & 1) {
            case 0: {
                List list0 = f0.createListBuilder(v2);
                while(v1 < v2) {
                    list0.add(objectInput0.readObject());
                    ++v1;
                }
                collection0 = f0.build(list0);
                break;
            }
            case 1: {
                Set set0 = S0.createSetBuilder(v2);
                while(v1 < v2) {
                    set0.add(objectInput0.readObject());
                    ++v1;
                }
                collection0 = S0.build(set0);
                break;
            }
            default: {
                throw new InvalidObjectException("Unsupported collection type tag: " + (v & 1) + '.');
            }
        }
        this.collection = collection0;
    }

    private final Object readResolve() {
        return this.collection;
    }

    @Override
    public void writeExternal(ObjectOutput objectOutput0) {
        A.checkNotNullParameter(objectOutput0, "output");
        objectOutput0.writeByte(this.tag);
        objectOutput0.writeInt(this.collection.size());
        for(Object object0: this.collection) {
            objectOutput0.writeObject(object0);
        }
    }
}

