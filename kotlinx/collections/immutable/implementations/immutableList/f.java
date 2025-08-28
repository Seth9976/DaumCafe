package kotlinx.collections.immutable.implementations.immutableList;

import V7.e;
import Z7.B;
import java.util.ConcurrentModificationException;
import kotlin.jvm.internal.A;

public final class f extends a implements e {
    public final PersistentVectorBuilder d;
    public int e;
    public j f;
    public int g;

    public f(PersistentVectorBuilder persistentVectorBuilder0, int v) {
        A.checkNotNullParameter(persistentVectorBuilder0, "builder");
        super(v, persistentVectorBuilder0.size());
        this.d = persistentVectorBuilder0;
        this.e = persistentVectorBuilder0.getModCount$kotlinx_collections_immutable();
        this.g = -1;
        this.b();
    }

    public final void a() {
        if(this.e != this.d.getModCount$kotlinx_collections_immutable()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableList.a
    public void add(Object object0) {
        this.a();
        this.d.add(this.getIndex(), object0);
        this.setIndex(this.getIndex() + 1);
        this.setSize(this.d.size());
        this.e = this.d.getModCount$kotlinx_collections_immutable();
        this.g = -1;
        this.b();
    }

    public final void b() {
        PersistentVectorBuilder persistentVectorBuilder0 = this.d;
        Object[] arr_object = persistentVectorBuilder0.getRoot$kotlinx_collections_immutable();
        if(arr_object == null) {
            this.f = null;
            return;
        }
        int v = persistentVectorBuilder0.size() - 1 & 0xFFFFFFE0;
        int v1 = B.coerceAtMost(this.getIndex(), v);
        int v2 = persistentVectorBuilder0.getRootShift$kotlinx_collections_immutable() / 5 + 1;
        j j0 = this.f;
        if(j0 == null) {
            this.f = new j(arr_object, v1, v, v2);
            return;
        }
        A.checkNotNull(j0);
        j0.reset$kotlinx_collections_immutable(arr_object, v1, v, v2);
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableList.a
    public Object next() {
        this.a();
        this.checkHasNext$kotlinx_collections_immutable();
        this.g = this.getIndex();
        j j0 = this.f;
        PersistentVectorBuilder persistentVectorBuilder0 = this.d;
        if(j0 == null) {
            int v = this.getIndex();
            this.setIndex(v + 1);
            return persistentVectorBuilder0.getTail$kotlinx_collections_immutable()[v];
        }
        if(j0.hasNext()) {
            this.setIndex(this.getIndex() + 1);
            return j0.next();
        }
        int v1 = this.getIndex();
        this.setIndex(v1 + 1);
        return persistentVectorBuilder0.getTail$kotlinx_collections_immutable()[v1 - j0.getSize()];
    }

    @Override
    public Object previous() {
        this.a();
        this.checkHasPrevious$kotlinx_collections_immutable();
        this.g = this.getIndex() - 1;
        j j0 = this.f;
        PersistentVectorBuilder persistentVectorBuilder0 = this.d;
        if(j0 == null) {
            this.setIndex(this.getIndex() - 1);
            return persistentVectorBuilder0.getTail$kotlinx_collections_immutable()[this.getIndex()];
        }
        if(this.getIndex() > j0.getSize()) {
            this.setIndex(this.getIndex() - 1);
            return persistentVectorBuilder0.getTail$kotlinx_collections_immutable()[this.getIndex() - j0.getSize()];
        }
        this.setIndex(this.getIndex() - 1);
        return j0.previous();
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableList.a
    public void remove() {
        this.a();
        int v = this.g;
        if(v == -1) {
            throw new IllegalStateException();
        }
        PersistentVectorBuilder persistentVectorBuilder0 = this.d;
        persistentVectorBuilder0.remove(v);
        if(this.g < this.getIndex()) {
            this.setIndex(this.g);
        }
        this.setSize(persistentVectorBuilder0.size());
        this.e = persistentVectorBuilder0.getModCount$kotlinx_collections_immutable();
        this.g = -1;
        this.b();
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableList.a
    public void set(Object object0) {
        this.a();
        int v = this.g;
        if(v == -1) {
            throw new IllegalStateException();
        }
        this.d.set(v, object0);
        this.e = this.d.getModCount$kotlinx_collections_immutable();
        this.b();
    }
}

