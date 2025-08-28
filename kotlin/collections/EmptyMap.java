package kotlin.collections;

import V7.a;
import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\n\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\b\u0005\n\u0002\u0010\u001E\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00060\u0004j\u0002`\u0005B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001A\u00020\u000B2\b\u0010\f\u001A\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010\r\u001A\u00020\u000EH\u0016J\b\u0010\u000F\u001A\u00020\u0010H\u0016J\b\u0010\u0014\u001A\u00020\u000BH\u0016J\u0012\u0010\u0015\u001A\u00020\u000B2\b\u0010\u0016\u001A\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010\u0017\u001A\u00020\u000B2\u0006\u0010\u0018\u001A\u00020\u0003H\u0016J\u0015\u0010\u0019\u001A\u0004\u0018\u00010\u00032\b\u0010\u0016\u001A\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010%\u001A\u00020\u0002H\u0002R\u000E\u0010\b\u001A\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001A\u00020\u000E8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0012\u0010\u0013R(\u0010\u001A\u001A\u0016\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u001C0\u001B8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u001D\u0010\u001ER\u001C\u0010\u001F\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u001B8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b \u0010\u001ER\u001A\u0010!\u001A\b\u0012\u0004\u0012\u00020\u00030\"8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lkotlin/collections/EmptyMap;", "", "", "", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "<init>", "()V", "serialVersionUID", "", "equals", "", "other", "hashCode", "", "toString", "", "size", "getSize", "()I", "isEmpty", "containsKey", "key", "containsValue", "value", "get", "entries", "", "", "getEntries", "()Ljava/util/Set;", "keys", "getKeys", "values", "", "getValues", "()Ljava/util/Collection;", "readResolve", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
final class EmptyMap implements a, Serializable, Map {
    public static final EmptyMap INSTANCE = null;
    private static final long serialVersionUID = 0x72723771CB044CD2L;

    static {
        EmptyMap.INSTANCE = new EmptyMap();
    }

    private EmptyMap() {
        super();
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean containsKey(Object object0) {
        return false;
    }

    @Override
    public final boolean containsValue(Object object0) {
        return object0 instanceof Void ? this.containsValue(((Void)object0)) : false;
    }

    public boolean containsValue(Void void0) {
        A.checkNotNullParameter(void0, "value");
        return false;
    }

    @Override
    public final Set entrySet() {
        return this.getEntries();
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof Map && ((Map)object0).isEmpty();
    }

    @Override
    public Object get(Object object0) {
        return null;
    }

    public Void get(Object object0) [...] // Inlined contents

    public Set getEntries() {
        return EmptySet.INSTANCE;
    }

    public Set getKeys() {
        return EmptySet.INSTANCE;
    }

    public int getSize() [...] // Inlined contents

    public Collection getValues() {
        return EmptyList.INSTANCE;
    }

    @Override
    public int hashCode() {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return true;
    }

    @Override
    public final Set keySet() {
        return this.getKeys();
    }

    @Override
    public Object put(Object object0, Object object1) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public Void put(Object object0, Void void0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void putAll(Map map0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    private final Object readResolve() {
        return EmptyMap.INSTANCE;
    }

    @Override
    public Object remove(Object object0) {
        return this.remove(object0);
    }

    public Void remove(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean remove(Object object0, Object object1) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final int size() {
        return 0;
    }

    @Override
    public String toString() {
        return "{}";
    }

    @Override
    public final Collection values() {
        return this.getValues();
    }
}

