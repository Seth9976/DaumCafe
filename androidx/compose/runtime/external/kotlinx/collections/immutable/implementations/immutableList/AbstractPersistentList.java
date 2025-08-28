package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import H.d;
import H.h;
import H.i;
import H.j;
import U7.l;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.g;

public abstract class AbstractPersistentList extends g implements j {
    public static final int $stable;

    public AbstractPersistentList() {
        super();
    }

    @Override  // H.j
    public abstract h add(Object arg1);

    @Override  // H.j
    public abstract j add(int arg1, Object arg2);

    @Override  // H.j
    public abstract j add(Object arg1);

    @Override  // H.j
    public h addAll(Collection collection0) {
        return this.addAll(collection0);
    }

    @Override  // H.j
    public j addAll(int v, Collection collection0) {
        i i0 = this.builder();
        i0.addAll(v, collection0);
        return ((PersistentVectorBuilder)i0).build();
    }

    @Override  // H.j
    public j addAll(Collection collection0) {
        i i0 = this.builder();
        i0.addAll(collection0);
        return ((PersistentVectorBuilder)i0).build();
    }

    @Override  // H.j
    public abstract H.g builder();

    @Override  // H.j
    public abstract i builder();

    @Override  // H.j
    public h clear() {
        return this.clear();
    }

    @Override  // H.j
    public j clear() {
        return k.persistentVectorOf();
    }

    @Override  // kotlin.collections.a
    public boolean contains(Object object0) {
        return this.indexOf(object0) != -1;
    }

    @Override  // kotlin.collections.a
    public boolean containsAll(Collection collection0) {
        if(!(collection0 instanceof Collection) || !collection0.isEmpty()) {
            for(Object object0: collection0) {
                if(!this.contains(object0)) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }

    @Override  // kotlin.collections.g
    public Iterator iterator() {
        return this.listIterator();
    }

    @Override  // kotlin.collections.g
    public ListIterator listIterator() {
        return this.listIterator(0);
    }

    @Override  // H.j
    public h remove(Object object0) {
        return this.remove(object0);
    }

    @Override  // H.j
    public j remove(Object object0) {
        int v = this.indexOf(object0);
        return v != -1 ? this.removeAt(v) : this;
    }

    @Override  // H.j
    public abstract h removeAll(l arg1);

    @Override  // H.j
    public h removeAll(Collection collection0) {
        return this.removeAll(collection0);
    }

    @Override  // H.j
    public abstract j removeAll(l arg1);

    @Override  // H.j
    public j removeAll(Collection collection0) {
        return this.removeAll(new l() {
            final Collection $elements;

            {
                this.$elements = collection0;
                super(1);
            }

            public final Boolean invoke(Object object0) {
                return Boolean.valueOf(this.$elements.contains(object0));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        });
    }

    @Override  // H.j
    public abstract j removeAt(int arg1);

    @Override  // H.j
    public h retainAll(Collection collection0) {
        return this.retainAll(collection0);
    }

    @Override  // H.j
    public j retainAll(Collection collection0) {
        return this.removeAll(new l() {
            final Collection $elements;

            {
                this.$elements = collection0;
                super(1);
            }

            public final Boolean invoke(Object object0) {
                return Boolean.valueOf(!this.$elements.contains(object0));
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        });
    }

    @Override  // H.j
    public abstract j set(int arg1, Object arg2);

    @Override  // H.j
    public d subList(int v, int v1) {
        return j.super.subList(v, v1);
    }

    @Override  // kotlin.collections.g, H.j
    public List subList(int v, int v1) {
        return this.subList(v, v1);
    }
}

