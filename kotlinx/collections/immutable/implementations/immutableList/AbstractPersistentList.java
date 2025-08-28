package kotlinx.collections.immutable.implementations.immutableList;

import D8.e;
import D8.h;
import D8.i;
import D8.j;
import D8.l;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.g;
import kotlin.jvm.internal.A;

public abstract class AbstractPersistentList extends g implements l {
    public AbstractPersistentList() {
        super();
    }

    @Override  // D8.l
    public abstract i add(Object arg1);

    @Override  // D8.l
    public abstract l add(int arg1, Object arg2);

    @Override  // D8.l
    public abstract l add(Object arg1);

    @Override  // D8.l
    public i addAll(Collection collection0) {
        return this.addAll(collection0);
    }

    @Override  // D8.l
    public l addAll(int v, Collection collection0) {
        A.checkNotNullParameter(collection0, "c");
        j j0 = this.builder();
        j0.addAll(v, collection0);
        return ((PersistentVectorBuilder)j0).build();
    }

    @Override  // D8.l
    public l addAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        j j0 = this.builder();
        j0.addAll(collection0);
        return ((PersistentVectorBuilder)j0).build();
    }

    @Override  // D8.l
    public abstract h builder();

    @Override  // D8.l
    public abstract j builder();

    @Override  // D8.l
    public i clear() {
        return this.clear();
    }

    @Override  // D8.l
    public l clear() {
        return k.persistentVectorOf();
    }

    @Override  // kotlin.collections.a
    public boolean contains(Object object0) {
        return this.indexOf(object0) != -1;
    }

    @Override  // kotlin.collections.a
    public boolean containsAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        if(!collection0.isEmpty()) {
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

    @Override  // D8.l
    public i remove(Object object0) {
        return this.remove(object0);
    }

    @Override  // D8.l
    public l remove(Object object0) {
        int v = this.indexOf(object0);
        return v != -1 ? this.removeAt(v) : this;
    }

    @Override  // D8.l
    public abstract i removeAll(U7.l arg1);

    @Override  // D8.l
    public i removeAll(Collection collection0) {
        return this.removeAll(collection0);
    }

    @Override  // D8.l
    public abstract l removeAll(U7.l arg1);

    @Override  // D8.l
    public l removeAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return this.removeAll(new U7.l() {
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

    @Override  // D8.l
    public abstract l removeAt(int arg1);

    @Override  // D8.l
    public i retainAll(Collection collection0) {
        return this.retainAll(collection0);
    }

    @Override  // D8.l
    public l retainAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        return this.removeAll(new U7.l() {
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

    @Override  // D8.l
    public abstract l set(int arg1, Object arg2);

    @Override  // D8.l
    public e subList(int v, int v1) {
        return D8.k.subList(this, v, v1);
    }

    @Override  // kotlin.collections.g
    public List subList(int v, int v1) {
        return this.subList(v, v1);
    }
}

