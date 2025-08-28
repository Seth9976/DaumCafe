package kotlin.enums;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.collections.b0;
import kotlin.collections.g;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u0000*\u000E\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u00042\u00060\u0005j\u0002`\u0006B\u0015\u0012\f\u0010\u0007\u001A\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u0010\u001A\u00028\u00002\u0006\u0010\u0011\u001A\u00020\rH\u0096\u0002¢\u0006\u0002\u0010\u0012J\u0016\u0010\u0013\u001A\u00020\u00142\u0006\u0010\u0015\u001A\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0016J\u0015\u0010\u0017\u001A\u00020\r2\u0006\u0010\u0015\u001A\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0018J\u0015\u0010\u0019\u001A\u00020\r2\u0006\u0010\u0015\u001A\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0018J\b\u0010\u001A\u001A\u00020\u001BH\u0002J\u0019\u0010\u001C\u001A\u00020\u001D2\n\u0010\u001E\u001A\u00060\u001Fj\u0002` H\u0002¢\u0006\u0002\u0010!R\u0016\u0010\u0007\u001A\b\u0012\u0004\u0012\u00028\u00000\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000BR\u0014\u0010\f\u001A\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u000E\u0010\u000F¨\u0006\""}, d2 = {"Lkotlin/enums/EnumEntriesList;", "T", "", "Lkotlin/enums/EnumEntries;", "Lkotlin/collections/AbstractList;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "entries", "", "<init>", "([Ljava/lang/Enum;)V", "[Ljava/lang/Enum;", "size", "", "getSize", "()I", "get", "index", "(I)Ljava/lang/Enum;", "contains", "", "element", "(Ljava/lang/Enum;)Z", "indexOf", "(Ljava/lang/Enum;)I", "lastIndexOf", "writeReplace", "", "readObject", "", "input", "Ljava/io/ObjectInputStream;", "Lkotlin/internal/ReadObjectParameterType;", "(Ljava/io/ObjectInputStream;)V", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
final class EnumEntriesList extends g implements Serializable, a {
    private final Enum[] entries;

    public EnumEntriesList(Enum[] arr_enum) {
        A.checkNotNullParameter(arr_enum, "entries");
        super();
        this.entries = arr_enum;
    }

    public boolean contains(Enum enum0) {
        A.checkNotNullParameter(enum0, "element");
        return ((Enum)b0.getOrNull(this.entries, enum0.ordinal())) == enum0;
    }

    @Override  // kotlin.collections.a
    public final boolean contains(Object object0) {
        return object0 instanceof Enum ? this.contains(((Enum)object0)) : false;
    }

    public Enum get(int v) {
        g.Companion.checkElementIndex$kotlin_stdlib(v, this.entries.length);
        return this.entries[v];
    }

    @Override  // kotlin.collections.g
    public Object get(int v) {
        return this.get(v);
    }

    @Override  // kotlin.collections.g
    public int getSize() {
        return this.entries.length;
    }

    public int indexOf(Enum enum0) {
        A.checkNotNullParameter(enum0, "element");
        int v = enum0.ordinal();
        return ((Enum)b0.getOrNull(this.entries, v)) == enum0 ? v : -1;
    }

    @Override  // kotlin.collections.g
    public final int indexOf(Object object0) {
        return object0 instanceof Enum ? this.indexOf(((Enum)object0)) : -1;
    }

    public int lastIndexOf(Enum enum0) {
        A.checkNotNullParameter(enum0, "element");
        return this.indexOf(enum0);
    }

    @Override  // kotlin.collections.g
    public final int lastIndexOf(Object object0) {
        return object0 instanceof Enum ? this.lastIndexOf(((Enum)object0)) : -1;
    }

    private final void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new EnumEntriesSerializationProxy(this.entries);
    }
}

