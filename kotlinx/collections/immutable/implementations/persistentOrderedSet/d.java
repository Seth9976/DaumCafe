package kotlinx.collections.immutable.implementations.persistentOrderedSet;

import java.util.ConcurrentModificationException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;

public final class d extends c implements V7.c {
    public final PersistentOrderedSetBuilder e;
    public Object f;
    public boolean g;
    public int h;

    public d(PersistentOrderedSetBuilder persistentOrderedSetBuilder0) {
        A.checkNotNullParameter(persistentOrderedSetBuilder0, "builder");
        super(persistentOrderedSetBuilder0.getFirstElement$kotlinx_collections_immutable(), persistentOrderedSetBuilder0.getHashMapBuilder$kotlinx_collections_immutable());
        this.e = persistentOrderedSetBuilder0;
        this.h = persistentOrderedSetBuilder0.getHashMapBuilder$kotlinx_collections_immutable().getModCount$kotlinx_collections_immutable();
    }

    @Override  // kotlinx.collections.immutable.implementations.persistentOrderedSet.c
    public Object next() {
        if(this.e.getHashMapBuilder$kotlinx_collections_immutable().getModCount$kotlinx_collections_immutable() != this.h) {
            throw new ConcurrentModificationException();
        }
        Object object0 = super.next();
        this.f = object0;
        this.g = true;
        return object0;
    }

    @Override  // kotlinx.collections.immutable.implementations.persistentOrderedSet.c
    public void remove() {
        if(!this.g) {
            throw new IllegalStateException();
        }
        Object object0 = this.f;
        M.asMutableCollection(this.e).remove(object0);
        this.f = null;
        this.g = false;
        this.h = this.e.getHashMapBuilder$kotlinx_collections_immutable().getModCount$kotlinx_collections_immutable();
        this.setIndex$kotlinx_collections_immutable(this.getIndex$kotlinx_collections_immutable() - 1);
    }
}

