package kotlin.collections.builders;

import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.A;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010\u001E\n\u0002\b\u0004\b\u0000\u0018\u0000 (*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00060\u0004j\u0002`\u0005:\u0001(B\u001B\b\u0000\u0012\u0010\u0010\u0006\u001A\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0007¢\u0006\u0004\b\b\u0010\tB\t\b\u0016¢\u0006\u0004\b\b\u0010\nB\u0011\b\u0016\u0012\u0006\u0010\u000B\u001A\u00020\f¢\u0006\u0004\b\b\u0010\rJ\f\u0010\u000E\u001A\b\u0012\u0004\u0012\u00028\u00000\u000FJ\b\u0010\u0010\u001A\u00020\u0011H\u0002J\u0010\u0010\u0012\u001A\u00020\u00132\u0006\u0010\u0014\u001A\u00020\u0015H\u0002J\b\u0010\u0019\u001A\u00020\u001AH\u0016J\u0016\u0010\u001B\u001A\u00020\u001A2\u0006\u0010\u001C\u001A\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u001DJ\b\u0010\u001E\u001A\u00020\u0013H\u0016J\u0015\u0010\u001F\u001A\u00020\u001A2\u0006\u0010\u001C\u001A\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001DJ\u0015\u0010 \u001A\u00020\u001A2\u0006\u0010\u001C\u001A\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001DJ\u000F\u0010!\u001A\b\u0012\u0004\u0012\u00028\u00000\"H\u0096\u0002J\u0016\u0010#\u001A\u00020\u001A2\f\u0010$\u001A\b\u0012\u0004\u0012\u00028\u00000%H\u0016J\u0016\u0010&\u001A\u00020\u001A2\f\u0010$\u001A\b\u0012\u0004\u0012\u00028\u00000%H\u0016J\u0016\u0010\'\u001A\u00020\u001A2\f\u0010$\u001A\b\u0012\u0004\u0012\u00028\u00000%H\u0016R\u0018\u0010\u0006\u001A\f\u0012\u0004\u0012\u00028\u0000\u0012\u0002\b\u00030\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001A\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001A\u0004\b\u0017\u0010\u0018¨\u0006)"}, d2 = {"Lkotlin/collections/builders/SetBuilder;", "E", "", "Lkotlin/collections/AbstractMutableSet;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "backing", "Lkotlin/collections/builders/MapBuilder;", "<init>", "(Lkotlin/collections/builders/MapBuilder;)V", "()V", "initialCapacity", "", "(I)V", "build", "", "writeReplace", "", "readObject", "", "input", "Ljava/io/ObjectInputStream;", "size", "getSize", "()I", "isEmpty", "", "contains", "element", "(Ljava/lang/Object;)Z", "clear", "add", "remove", "iterator", "", "addAll", "elements", "", "removeAll", "retainAll", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SetBuilder extends q implements Serializable, Set {
    private static final kotlin.collections.builders.q Companion;
    private static final SetBuilder Empty;
    private final MapBuilder backing;

    static {
        SetBuilder.Companion = new kotlin.collections.builders.q(null);
        SetBuilder.Empty = new SetBuilder(MapBuilder.Companion.getEmpty$kotlin_stdlib());
    }

    public SetBuilder() {
        this(new MapBuilder());
    }

    public SetBuilder(int v) {
        this(new MapBuilder(v));
    }

    public SetBuilder(MapBuilder mapBuilder0) {
        A.checkNotNullParameter(mapBuilder0, "backing");
        super();
        this.backing = mapBuilder0;
    }

    @Override  // kotlin.collections.q
    public boolean add(Object object0) {
        return this.backing.addKey$kotlin_stdlib(object0) >= 0;
    }

    @Override
    public boolean addAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        this.backing.checkIsMutable$kotlin_stdlib();
        return super.addAll(collection0);
    }

    public final Set build() {
        this.backing.build();
        return this.size() <= 0 ? SetBuilder.Empty : this;
    }

    @Override
    public void clear() {
        this.backing.clear();
    }

    @Override
    public boolean contains(Object object0) {
        return this.backing.containsKey(object0);
    }

    @Override  // kotlin.collections.q
    public int getSize() {
        return this.backing.size();
    }

    @Override
    public boolean isEmpty() {
        return this.backing.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return this.backing.keysIterator$kotlin_stdlib();
    }

    private final void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    @Override
    public boolean remove(Object object0) {
        return this.backing.removeKey$kotlin_stdlib(object0);
    }

    @Override
    public boolean removeAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        this.backing.checkIsMutable$kotlin_stdlib();
        return super.removeAll(collection0);
    }

    @Override
    public boolean retainAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        this.backing.checkIsMutable$kotlin_stdlib();
        return super.retainAll(collection0);
    }

    private final Object writeReplace() {
        if(!this.backing.isReadOnly$kotlin_stdlib()) {
            throw new NotSerializableException("The set cannot be serialized while it is being built.");
        }
        return new SerializedCollection(this, 1);
    }
}

