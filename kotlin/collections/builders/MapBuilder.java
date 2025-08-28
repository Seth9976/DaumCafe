package kotlin.collections.builders;

import V7.g;
import Z7.B;
import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000\u00A8\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010\u001F\n\u0002\b\u0003\n\u0002\u0010\'\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b#\n\u0002\u0010&\n\u0002\b\u0004\n\u0002\u0010\u001E\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u0084\u0001*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000E\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00020\u00032\u00060\u0004j\u0002`\u0005:\f\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001\u0088\u0001\u0089\u0001BG\b\u0002\u0012\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u000E\u0010\b\u001A\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0007\u0012\u0006\u0010\t\u001A\u00020\n\u0012\u0006\u0010\u000B\u001A\u00020\n\u0012\u0006\u0010\f\u001A\u00020\r\u0012\u0006\u0010\u000E\u001A\u00020\r\u00A2\u0006\u0004\b\u000F\u0010\u0010B\t\b\u0016\u00A2\u0006\u0004\b\u000F\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001A\u00020\r\u00A2\u0006\u0004\b\u000F\u0010\u0013J\u0012\u0010%\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010&J\b\u0010\'\u001A\u00020(H\u0002J\u0010\u0010)\u001A\u00020*2\u0006\u0010+\u001A\u00020,H\u0002J\b\u0010-\u001A\u00020!H\u0016J\u0015\u0010.\u001A\u00020!2\u0006\u0010/\u001A\u00028\u0000H\u0016\u00A2\u0006\u0002\u00100J\u0015\u00101\u001A\u00020!2\u0006\u0010\u0017\u001A\u00028\u0001H\u0016\u00A2\u0006\u0002\u00100J\u0018\u00102\u001A\u0004\u0018\u00018\u00012\u0006\u0010/\u001A\u00028\u0000H\u0096\u0002\u00A2\u0006\u0002\u00103J\u001F\u00104\u001A\u0004\u0018\u00018\u00012\u0006\u0010/\u001A\u00028\u00002\u0006\u0010\u0017\u001A\u00028\u0001H\u0016\u00A2\u0006\u0002\u00105J\u001E\u00106\u001A\u00020*2\u0014\u00107\u001A\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010&H\u0016J\u0017\u00108\u001A\u0004\u0018\u00018\u00012\u0006\u0010/\u001A\u00028\u0000H\u0016\u00A2\u0006\u0002\u00103J\b\u00109\u001A\u00020*H\u0016J\u0013\u0010E\u001A\u00020!2\b\u0010F\u001A\u0004\u0018\u00010(H\u0096\u0002J\b\u0010G\u001A\u00020\rH\u0016J\b\u0010H\u001A\u00020IH\u0016J\b\u0010N\u001A\u00020*H\u0002J\r\u0010O\u001A\u00020*H\u0000\u00A2\u0006\u0002\bPJ\u0010\u0010Q\u001A\u00020*2\u0006\u0010R\u001A\u00020\rH\u0002J\u0010\u0010S\u001A\u00020!2\u0006\u0010T\u001A\u00020\rH\u0002J\u0010\u0010U\u001A\u00020*2\u0006\u0010V\u001A\u00020\rH\u0002J\u0013\u0010W\u001A\b\u0012\u0004\u0012\u00028\u00010\u0007H\u0002\u00A2\u0006\u0002\u0010XJ\u0015\u0010Y\u001A\u00020\r2\u0006\u0010/\u001A\u00028\u0000H\u0002\u00A2\u0006\u0002\u0010ZJ\u0010\u0010[\u001A\u00020*2\u0006\u0010\\\u001A\u00020!H\u0002J\u0010\u0010]\u001A\u00020*2\u0006\u0010^\u001A\u00020\rH\u0002J\u0010\u0010_\u001A\u00020!2\u0006\u0010`\u001A\u00020\rH\u0002J\u0015\u0010a\u001A\u00020\r2\u0006\u0010/\u001A\u00028\u0000H\u0002\u00A2\u0006\u0002\u0010ZJ\u0015\u0010b\u001A\u00020\r2\u0006\u0010\u0017\u001A\u00028\u0001H\u0002\u00A2\u0006\u0002\u0010ZJ\u0017\u0010c\u001A\u00020\r2\u0006\u0010/\u001A\u00028\u0000H\u0000\u00A2\u0006\u0004\bd\u0010ZJ\u0017\u0010e\u001A\u00020!2\u0006\u0010/\u001A\u00028\u0000H\u0000\u00A2\u0006\u0004\bf\u00100J\u0010\u0010g\u001A\u00020*2\u0006\u0010h\u001A\u00020\rH\u0002J\u0010\u0010i\u001A\u00020*2\u0006\u0010j\u001A\u00020\rH\u0002J!\u0010k\u001A\u00020!2\u0012\u0010l\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010mH\u0000\u00A2\u0006\u0002\bnJ\u0018\u0010o\u001A\u00020!2\u000E\u0010F\u001A\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030&H\u0002J\u0019\u0010p\u001A\u00020!2\n\u0010q\u001A\u0006\u0012\u0002\b\u00030rH\u0000\u00A2\u0006\u0002\bsJ\u001C\u0010t\u001A\u00020!2\u0012\u0010l\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010mH\u0002J\"\u0010u\u001A\u00020!2\u0018\u00107\u001A\u0014\u0012\u0010\u0012\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010m0rH\u0002J!\u0010v\u001A\u00020!2\u0012\u0010l\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010mH\u0000\u00A2\u0006\u0002\bwJ\u0017\u0010x\u001A\u00020!2\u0006\u0010y\u001A\u00028\u0001H\u0000\u00A2\u0006\u0004\bz\u00100J\u0019\u0010{\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010|H\u0000\u00A2\u0006\u0002\b}J\u001A\u0010~\u001A\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u007FH\u0000\u00A2\u0006\u0003\b\u0080\u0001J\u001C\u0010\u0081\u0001\u001A\u000F\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0082\u0001H\u0000\u00A2\u0006\u0003\b\u0083\u0001R\u0016\u0010\u0006\u001A\b\u0012\u0004\u0012\u00028\u00000\u0007X\u0082\u000E\u00A2\u0006\u0004\n\u0002\u0010\u0014R\u0018\u0010\b\u001A\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0007X\u0082\u000E\u00A2\u0006\u0004\n\u0002\u0010\u0014R\u000E\u0010\t\u001A\u00020\nX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000B\u001A\u00020\nX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\f\u001A\u00020\rX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\rX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0015\u001A\u00020\rX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0016\u001A\u00020\rX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001E\u0010\u0018\u001A\u00020\r2\u0006\u0010\u0017\u001A\u00020\r@RX\u0096\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0019\u0010\u001AR\u0016\u0010\u001B\u001A\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001CX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0016\u0010\u001D\u001A\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u001EX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001C\u0010\u001F\u001A\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010 X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001E\u0010\"\u001A\u00020!2\u0006\u0010\u0017\u001A\u00020!@BX\u0080\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b#\u0010$R\u001A\u0010:\u001A\b\u0012\u0004\u0012\u00028\u00000;8VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b<\u0010=R\u001A\u0010>\u001A\b\u0012\u0004\u0012\u00028\u00010?8VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b@\u0010AR&\u0010B\u001A\u0014\u0012\u0010\u0012\u000E\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010C0;8VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\bD\u0010=R\u0014\u0010J\u001A\u00020\r8@X\u0080\u0004\u00A2\u0006\u0006\u001A\u0004\bK\u0010\u001AR\u0014\u0010L\u001A\u00020\r8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bM\u0010\u001A\u00A8\u0006\u008A\u0001"}, d2 = {"Lkotlin/collections/builders/MapBuilder;", "K", "V", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "keysArray", "", "valuesArray", "presenceArray", "", "hashArray", "maxProbeDistance", "", "length", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;[I[III)V", "()V", "initialCapacity", "(I)V", "[Ljava/lang/Object;", "hashShift", "modCount", "value", "size", "getSize", "()I", "keysView", "Lkotlin/collections/builders/MapBuilderKeys;", "valuesView", "Lkotlin/collections/builders/MapBuilderValues;", "entriesView", "Lkotlin/collections/builders/MapBuilderEntries;", "", "isReadOnly", "isReadOnly$kotlin_stdlib", "()Z", "build", "", "writeReplace", "", "readObject", "", "input", "Ljava/io/ObjectInputStream;", "isEmpty", "containsKey", "key", "(Ljava/lang/Object;)Z", "containsValue", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "putAll", "from", "remove", "clear", "keys", "", "getKeys", "()Ljava/util/Set;", "values", "", "getValues", "()Ljava/util/Collection;", "entries", "", "getEntries", "equals", "other", "hashCode", "toString", "", "capacity", "getCapacity$kotlin_stdlib", "hashSize", "getHashSize", "registerModification", "checkIsMutable", "checkIsMutable$kotlin_stdlib", "ensureExtraCapacity", "n", "shouldCompact", "extraCapacity", "ensureCapacity", "minCapacity", "allocateValuesArray", "()[Ljava/lang/Object;", "hash", "(Ljava/lang/Object;)I", "compact", "updateHashArray", "rehash", "newHashSize", "putRehash", "i", "findKey", "findValue", "addKey", "addKey$kotlin_stdlib", "removeKey", "removeKey$kotlin_stdlib", "removeEntryAt", "index", "removeHashAt", "removedHash", "containsEntry", "entry", "", "containsEntry$kotlin_stdlib", "contentEquals", "containsAllEntries", "m", "", "containsAllEntries$kotlin_stdlib", "putEntry", "putAllEntries", "removeEntry", "removeEntry$kotlin_stdlib", "removeValue", "element", "removeValue$kotlin_stdlib", "keysIterator", "Lkotlin/collections/builders/MapBuilder$KeysItr;", "keysIterator$kotlin_stdlib", "valuesIterator", "Lkotlin/collections/builders/MapBuilder$ValuesItr;", "valuesIterator$kotlin_stdlib", "entriesIterator", "Lkotlin/collections/builders/MapBuilder$EntriesItr;", "entriesIterator$kotlin_stdlib", "Companion", "Itr", "KeysItr", "ValuesItr", "EntriesItr", "EntryRef", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MapBuilder implements g, Serializable, Map {
    public static final f Companion = null;
    private static final MapBuilder Empty = null;
    private static final int INITIAL_CAPACITY = 8;
    private static final int INITIAL_MAX_PROBE_DISTANCE = 2;
    private static final int MAGIC = -1640531527;
    private static final int TOMBSTONE = -1;
    private l entriesView;
    private int[] hashArray;
    private int hashShift;
    private boolean isReadOnly;
    private Object[] keysArray;
    private m keysView;
    private int length;
    private int maxProbeDistance;
    private int modCount;
    private int[] presenceArray;
    private int size;
    private Object[] valuesArray;
    private n valuesView;

    static {
        MapBuilder.Companion = new f(null);
        MapBuilder mapBuilder0 = new MapBuilder(0);
        mapBuilder0.isReadOnly = true;
        MapBuilder.Empty = mapBuilder0;
    }

    public MapBuilder() {
        this(8);
    }

    public MapBuilder(int v) {
        Object[] arr_object = e.arrayOfUninitializedElements(v);
        int[] arr_v = new int[f.access$computeHashSize(MapBuilder.Companion, v)];
        this(arr_object, null, new int[v], arr_v, 2, 0);
    }

    private MapBuilder(Object[] arr_object, Object[] arr_object1, int[] arr_v, int[] arr_v1, int v, int v1) {
        super();
        this.keysArray = arr_object;
        this.valuesArray = arr_object1;
        this.presenceArray = arr_v;
        this.hashArray = arr_v1;
        this.maxProbeDistance = v;
        this.length = v1;
        this.hashShift = f.access$computeShift(MapBuilder.Companion, this.getHashSize());
    }

    public final int addKey$kotlin_stdlib(Object object0) {
        int v;
        this.checkIsMutable$kotlin_stdlib();
        while(true) {
            v = this.hash(object0);
            int v1 = B.coerceAtMost(this.maxProbeDistance * 2, this.getHashSize() / 2);
            int v2 = 0;
        label_4:
            int v3 = this.hashArray[v];
            if(v3 <= 0) {
                if(this.length >= this.getCapacity$kotlin_stdlib()) {
                    this.ensureExtraCapacity(1);
                    continue;
                }
                int v4 = this.length;
                this.length = v4 + 1;
                this.keysArray[v4] = object0;
                this.presenceArray[v4] = v;
                this.hashArray[v] = v4 + 1;
                this.size = this.size() + 1;
                this.registerModification();
                if(v2 > this.maxProbeDistance) {
                    this.maxProbeDistance = v2;
                }
                return v4;
            }
            if(A.areEqual(this.keysArray[v3 - 1], object0)) {
                return -v3;
            }
            ++v2;
            if(v2 <= v1) {
                break;
            }
            this.rehash(this.getHashSize() * 2);
        }
        if(v != 0) {
            --v;
            goto label_4;
        }
        v = this.getHashSize() - 1;
        goto label_4;
    }

    private final Object[] allocateValuesArray() {
        Object[] arr_object = this.valuesArray;
        if(arr_object != null) {
            return arr_object;
        }
        Object[] arr_object1 = e.arrayOfUninitializedElements(this.getCapacity$kotlin_stdlib());
        this.valuesArray = arr_object1;
        return arr_object1;
    }

    public final Map build() {
        this.checkIsMutable$kotlin_stdlib();
        this.isReadOnly = true;
        if(this.size() > 0) {
            return this;
        }
        A.checkNotNull(MapBuilder.Empty, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return MapBuilder.Empty;
    }

    public final void checkIsMutable$kotlin_stdlib() {
        if(this.isReadOnly) {
            throw new UnsupportedOperationException();
        }
    }

    @Override
    public void clear() {
        this.checkIsMutable$kotlin_stdlib();
        int v = this.length - 1;
        if(v >= 0) {
            for(int v1 = 0; true; ++v1) {
                int[] arr_v = this.presenceArray;
                int v2 = arr_v[v1];
                if(v2 >= 0) {
                    this.hashArray[v2] = 0;
                    arr_v[v1] = -1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        e.resetRange(this.keysArray, 0, this.length);
        Object[] arr_object = this.valuesArray;
        if(arr_object != null) {
            e.resetRange(arr_object, 0, this.length);
        }
        this.size = 0;
        this.length = 0;
        this.registerModification();
    }

    private final void compact(boolean z) {
        int v2;
        Object[] arr_object = this.valuesArray;
        int v1 = 0;
        for(int v = 0; true; ++v) {
            v2 = this.length;
            if(v >= v2) {
                break;
            }
            int[] arr_v = this.presenceArray;
            int v3 = arr_v[v];
            if(v3 >= 0) {
                this.keysArray[v1] = this.keysArray[v];
                if(arr_object != null) {
                    arr_object[v1] = arr_object[v];
                }
                if(z) {
                    arr_v[v1] = v3;
                    this.hashArray[v3] = v1 + 1;
                }
                ++v1;
            }
        }
        e.resetRange(this.keysArray, v1, v2);
        if(arr_object != null) {
            e.resetRange(arr_object, v1, this.length);
        }
        this.length = v1;
    }

    public final boolean containsAllEntries$kotlin_stdlib(Collection collection0) {
        A.checkNotNullParameter(collection0, "m");
        for(Object object0: collection0) {
            if(object0 != null) {
                try {
                    if(!this.containsEntry$kotlin_stdlib(((Map.Entry)object0))) {
                        return false;
                    }
                    continue;
                }
                catch(ClassCastException unused_ex) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean containsEntry$kotlin_stdlib(Map.Entry map$Entry0) {
        A.checkNotNullParameter(map$Entry0, "entry");
        int v = this.findKey(map$Entry0.getKey());
        if(v < 0) {
            return false;
        }
        Object[] arr_object = this.valuesArray;
        A.checkNotNull(arr_object);
        return A.areEqual(arr_object[v], map$Entry0.getValue());
    }

    @Override
    public boolean containsKey(Object object0) {
        return this.findKey(object0) >= 0;
    }

    @Override
    public boolean containsValue(Object object0) {
        return this.findValue(object0) >= 0;
    }

    private final boolean contentEquals(Map map0) {
        return this.size() == map0.size() && this.containsAllEntries$kotlin_stdlib(map0.entrySet());
    }

    private final void ensureCapacity(int v) {
        if(v < 0) {
            throw new OutOfMemoryError();
        }
        if(v > this.getCapacity$kotlin_stdlib()) {
            int v1 = kotlin.collections.g.Companion.newCapacity$kotlin_stdlib(this.getCapacity$kotlin_stdlib(), v);
            this.keysArray = e.copyOfUninitializedElements(this.keysArray, v1);
            this.valuesArray = this.valuesArray == null ? null : e.copyOfUninitializedElements(this.valuesArray, v1);
            int[] arr_v = Arrays.copyOf(this.presenceArray, v1);
            A.checkNotNullExpressionValue(arr_v, "copyOf(...)");
            this.presenceArray = arr_v;
            int v2 = f.access$computeHashSize(MapBuilder.Companion, v1);
            if(v2 > this.getHashSize()) {
                this.rehash(v2);
            }
        }
    }

    private final void ensureExtraCapacity(int v) {
        if(this.shouldCompact(v)) {
            this.compact(true);
            return;
        }
        this.ensureCapacity(this.length + v);
    }

    public final kotlin.collections.builders.g entriesIterator$kotlin_stdlib() {
        return new kotlin.collections.builders.g(this);
    }

    @Override
    public final Set entrySet() {
        return this.getEntries();
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 == this || object0 instanceof Map && this.contentEquals(((Map)object0));
    }

    private final int findKey(Object object0) {
        int v = this.hash(object0);
        int v1 = this.maxProbeDistance;
        while(true) {
            int v2 = this.hashArray[v];
            if(v2 == 0) {
                return -1;
            }
            if(v2 > 0 && A.areEqual(this.keysArray[v2 - 1], object0)) {
                return v2 - 1;
            }
            --v1;
            if(v1 < 0) {
                return -1;
            }
            if(v == 0) {
                v = this.getHashSize() - 1;
            }
            else {
                --v;
            }
        }
    }

    private final int findValue(Object object0) {
        int v = this.length;
    alab1:
        while(true) {
            do {
                --v;
                if(v < 0) {
                    break alab1;
                }
                if(this.presenceArray[v] < 0) {
                    continue alab1;
                }
                Object[] arr_object = this.valuesArray;
                A.checkNotNull(arr_object);
            }
            while(!A.areEqual(arr_object[v], object0));
            return v;
        }
        return -1;
    }

    @Override
    public Object get(Object object0) {
        int v = this.findKey(object0);
        if(v < 0) {
            return null;
        }
        Object[] arr_object = this.valuesArray;
        A.checkNotNull(arr_object);
        return arr_object[v];
    }

    public final int getCapacity$kotlin_stdlib() {
        return this.keysArray.length;
    }

    public Set getEntries() {
        l l0 = this.entriesView;
        if(l0 == null) {
            l0 = new l(this);
            this.entriesView = l0;
        }
        return l0;
    }

    private final int getHashSize() {
        return this.hashArray.length;
    }

    public Set getKeys() {
        m m0 = this.keysView;
        if(m0 == null) {
            m0 = new m(this);
            this.keysView = m0;
        }
        return m0;
    }

    public int getSize() {
        return this.size;
    }

    public Collection getValues() {
        n n0 = this.valuesView;
        if(n0 == null) {
            n0 = new n(this);
            this.valuesView = n0;
        }
        return n0;
    }

    private final int hash(Object object0) {
        return object0 == null ? 0 >>> this.hashShift : object0.hashCode() * -1640531527 >>> this.hashShift;
    }

    @Override
    public int hashCode() {
        int v = 0;
        kotlin.collections.builders.g g0 = this.entriesIterator$kotlin_stdlib();
        while(g0.hasNext()) {
            v += g0.nextHashCode$kotlin_stdlib();
        }
        return v;
    }

    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }

    public final boolean isReadOnly$kotlin_stdlib() {
        return this.isReadOnly;
    }

    @Override
    public final Set keySet() {
        return this.getKeys();
    }

    public final j keysIterator$kotlin_stdlib() {
        return new j(this);
    }

    @Override
    public Object put(Object object0, Object object1) {
        this.checkIsMutable$kotlin_stdlib();
        int v = this.addKey$kotlin_stdlib(object0);
        Object[] arr_object = this.allocateValuesArray();
        if(v < 0) {
            Object object2 = arr_object[-v - 1];
            arr_object[-v - 1] = object1;
            return object2;
        }
        arr_object[v] = object1;
        return null;
    }

    @Override
    public void putAll(Map map0) {
        A.checkNotNullParameter(map0, "from");
        this.checkIsMutable$kotlin_stdlib();
        this.putAllEntries(map0.entrySet());
    }

    private final boolean putAllEntries(Collection collection0) {
        boolean z = false;
        if(collection0.isEmpty()) {
            return false;
        }
        this.ensureExtraCapacity(collection0.size());
        for(Object object0: collection0) {
            if(this.putEntry(((Map.Entry)object0))) {
                z = true;
            }
        }
        return z;
    }

    private final boolean putEntry(Map.Entry map$Entry0) {
        int v = this.addKey$kotlin_stdlib(map$Entry0.getKey());
        Object[] arr_object = this.allocateValuesArray();
        if(v >= 0) {
            arr_object[v] = map$Entry0.getValue();
            return true;
        }
        Object object0 = arr_object[-v - 1];
        if(!A.areEqual(map$Entry0.getValue(), object0)) {
            arr_object[-v - 1] = map$Entry0.getValue();
            return true;
        }
        return false;
    }

    private final boolean putRehash(int v) {
        int v1 = this.hash(this.keysArray[v]);
        int v2 = this.maxProbeDistance;
        while(true) {
            int[] arr_v = this.hashArray;
            if(arr_v[v1] == 0) {
                arr_v[v1] = v + 1;
                this.presenceArray[v] = v1;
                return true;
            }
            --v2;
            if(v2 < 0) {
                return false;
            }
            if(v1 == 0) {
                v1 = this.getHashSize() - 1;
            }
            else {
                --v1;
            }
        }
    }

    private final void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final void registerModification() {
        ++this.modCount;
    }

    private final void rehash(int v) {
        this.registerModification();
        if(this.length > this.size()) {
            this.compact(false);
        }
        this.hashArray = new int[v];
        this.hashShift = f.access$computeShift(MapBuilder.Companion, v);
        for(int v1 = 0; v1 < this.length; ++v1) {
            if(!this.putRehash(v1)) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
        }
    }

    @Override
    public Object remove(Object object0) {
        this.checkIsMutable$kotlin_stdlib();
        int v = this.findKey(object0);
        if(v < 0) {
            return null;
        }
        Object[] arr_object = this.valuesArray;
        A.checkNotNull(arr_object);
        Object object1 = arr_object[v];
        this.removeEntryAt(v);
        return object1;
    }

    public final boolean removeEntry$kotlin_stdlib(Map.Entry map$Entry0) {
        A.checkNotNullParameter(map$Entry0, "entry");
        this.checkIsMutable$kotlin_stdlib();
        int v = this.findKey(map$Entry0.getKey());
        if(v < 0) {
            return false;
        }
        Object[] arr_object = this.valuesArray;
        A.checkNotNull(arr_object);
        if(!A.areEqual(arr_object[v], map$Entry0.getValue())) {
            return false;
        }
        this.removeEntryAt(v);
        return true;
    }

    private final void removeEntryAt(int v) {
        e.resetAt(this.keysArray, v);
        Object[] arr_object = this.valuesArray;
        if(arr_object != null) {
            e.resetAt(arr_object, v);
        }
        this.removeHashAt(this.presenceArray[v]);
        this.presenceArray[v] = -1;
        this.size = this.size() - 1;
        this.registerModification();
    }

    private final void removeHashAt(int v) {
        int v1 = B.coerceAtMost(this.maxProbeDistance * 2, this.getHashSize() / 2);
        int v2 = 0;
        int v3 = v;
        do {
            v = v == 0 ? this.getHashSize() - 1 : v - 1;
            ++v2;
            if(v2 > this.maxProbeDistance) {
                this.hashArray[v3] = 0;
                return;
            }
            int[] arr_v = this.hashArray;
            int v4 = arr_v[v];
            if(v4 == 0) {
                arr_v[v3] = 0;
                return;
            }
            if(v4 < 0) {
                arr_v[v3] = -1;
                v3 = v;
                v2 = 0;
            }
            else if((this.hash(this.keysArray[v4 - 1]) - v & this.getHashSize() - 1) >= v2) {
                this.hashArray[v3] = v4;
                this.presenceArray[v4 - 1] = v3;
                v3 = v;
                v2 = 0;
            }
            --v1;
        }
        while(v1 >= 0);
        this.hashArray[v3] = -1;
    }

    public final boolean removeKey$kotlin_stdlib(Object object0) {
        this.checkIsMutable$kotlin_stdlib();
        int v = this.findKey(object0);
        if(v < 0) {
            return false;
        }
        this.removeEntryAt(v);
        return true;
    }

    public final boolean removeValue$kotlin_stdlib(Object object0) {
        this.checkIsMutable$kotlin_stdlib();
        int v = this.findValue(object0);
        if(v < 0) {
            return false;
        }
        this.removeEntryAt(v);
        return true;
    }

    private final boolean shouldCompact(int v) {
        int v1 = this.getCapacity$kotlin_stdlib() - this.length;
        int v2 = this.length - this.size();
        return v1 < v && v1 + v2 >= v && v2 >= this.getCapacity$kotlin_stdlib() / 4;
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder(this.size() * 3 + 2);
        stringBuilder0.append("{");
        kotlin.collections.builders.g g0 = this.entriesIterator$kotlin_stdlib();
        for(int v = 0; g0.hasNext(); ++v) {
            if(v > 0) {
                stringBuilder0.append(", ");
            }
            g0.nextAppendString(stringBuilder0);
        }
        stringBuilder0.append("}");
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        return s;
    }

    @Override
    public final Collection values() {
        return this.getValues();
    }

    public final k valuesIterator$kotlin_stdlib() {
        return new k(this);
    }

    private final Object writeReplace() {
        if(!this.isReadOnly) {
            throw new NotSerializableException("The map cannot be serialized while it is being built.");
        }
        return new SerializedMap(this);
    }
}

