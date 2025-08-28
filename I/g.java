package I;

import H.k;
import H.l;
import M.b;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.collections.p;
import kotlin.jvm.internal.A;

public class g extends p implements k {
    public static final int $stable = 8;
    public e b;
    public M.e c;
    public w d;
    public Object e;
    public int f;
    public int g;

    public g(e e0) {
        super();
        this.b = e0;
        this.c = new M.e();
        this.d = this.b.getNode$runtime_release();
        this.g = this.b.size();
    }

    @Override  // H.k
    public l build() {
        return this.build();
    }

    public e build() {
        e e0;
        if(this.d == this.b.getNode$runtime_release()) {
            e0 = this.b;
        }
        else {
            this.c = new M.e();
            e0 = new e(this.d, this.size());
        }
        this.b = e0;
        return e0;
    }

    @Override
    public void clear() {
        w w0 = w.Companion.getEMPTY$runtime_release();
        A.checkNotNull(w0, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.d = w0;
        this.setSize(0);
    }

    @Override
    public boolean containsKey(Object object0) {
        w w0 = this.d;
        return object0 == null ? w0.containsKey(0, null, 0) : w0.containsKey(object0.hashCode(), object0, 0);
    }

    @Override
    public Object get(Object object0) {
        w w0 = this.d;
        return object0 == null ? w0.get(0, null, 0) : w0.get(object0.hashCode(), object0, 0);
    }

    @Override  // kotlin.collections.p
    public Set getEntries() {
        return new i(this);
    }

    @Override  // kotlin.collections.p
    public Set getKeys() {
        return new I.k(this);
    }

    public final int getModCount$runtime_release() {
        return this.f;
    }

    public final w getNode$runtime_release() {
        return this.d;
    }

    public final Object getOperationResult$runtime_release() {
        return this.e;
    }

    public final M.e getOwnership() {
        return this.c;
    }

    @Override  // kotlin.collections.p
    public int getSize() {
        return this.g;
    }

    @Override  // kotlin.collections.p
    public Collection getValues() {
        return new m(this);
    }

    @Override  // kotlin.collections.p
    public Object put(Object object0, Object object1) {
        this.e = null;
        this.d = this.d.mutablePut((object0 == null ? 0 : object0.hashCode()), object0, object1, 0, this);
        return this.e;
    }

    @Override
    public void putAll(Map map0) {
        e e0 = map0 instanceof e ? ((e)map0) : null;
        if(e0 == null) {
            g g0 = map0 instanceof g ? ((g)map0) : null;
            e0 = g0 == null ? null : g0.build();
        }
        if(e0 == null) {
            super.putAll(map0);
        }
        else {
            b b0 = new b(0, 1, null);
            int v = this.size();
            w w0 = this.d;
            w w1 = e0.getNode$runtime_release();
            A.checkNotNull(w1, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
            this.d = w0.mutablePutAll(w1, 0, b0, this);
            int v1 = e0.size() + v - b0.getCount();
            if(v != v1) {
                this.setSize(v1);
            }
        }
    }

    @Override
    public Object remove(Object object0) {
        this.e = null;
        w w0 = this.d.mutableRemove((object0 == null ? 0 : object0.hashCode()), object0, 0, this);
        if(w0 == null) {
            w0 = w.Companion.getEMPTY$runtime_release();
            A.checkNotNull(w0, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.d = w0;
        return this.e;
    }

    @Override
    public final boolean remove(Object object0, Object object1) {
        int v = this.size();
        w w0 = this.d.mutableRemove((object0 == null ? 0 : object0.hashCode()), object0, object1, 0, this);
        if(w0 == null) {
            w0 = w.Companion.getEMPTY$runtime_release();
            A.checkNotNull(w0, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.d = w0;
        return v != this.size();
    }

    public final void setModCount$runtime_release(int v) {
        this.f = v;
    }

    public final void setNode$runtime_release(w w0) {
        this.d = w0;
    }

    public final void setOperationResult$runtime_release(Object object0) {
        this.e = object0;
    }

    public void setSize(int v) {
        this.g = v;
        ++this.f;
    }
}

