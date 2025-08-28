package androidx.room;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.h;

public abstract class n extends p0 {
    public n(RoomDatabase roomDatabase0) {
        A.checkNotNullParameter(roomDatabase0, "database");
        super(roomDatabase0);
    }

    public abstract void bind(C1.n arg1, Object arg2);

    public final void insert(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "entities");
        C1.n n0 = this.acquire();
        try {
            for(Object object0: iterable0) {
                this.bind(n0, object0);
                n0.executeInsert();
            }
        }
        catch(Throwable throwable0) {
            this.release(n0);
            throw throwable0;
        }
        this.release(n0);
    }

    public final void insert(Object object0) {
        C1.n n0 = this.acquire();
        try {
            this.bind(n0, object0);
            n0.executeInsert();
        }
        catch(Throwable throwable0) {
            this.release(n0);
            throw throwable0;
        }
        this.release(n0);
    }

    public final void insert(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "entities");
        C1.n n0 = this.acquire();
        try {
            for(int v = 0; v < arr_object.length; ++v) {
                this.bind(n0, arr_object[v]);
                n0.executeInsert();
            }
        }
        catch(Throwable throwable0) {
            this.release(n0);
            throw throwable0;
        }
        this.release(n0);
    }

    public final long insertAndReturnId(Object object0) {
        long v;
        C1.n n0 = this.acquire();
        try {
            this.bind(n0, object0);
            v = n0.executeInsert();
        }
        catch(Throwable throwable0) {
            this.release(n0);
            throw throwable0;
        }
        this.release(n0);
        return v;
    }

    public final long[] insertAndReturnIdsArray(Collection collection0) {
        long[] arr_v;
        A.checkNotNullParameter(collection0, "entities");
        C1.n n0 = this.acquire();
        try {
            arr_v = new long[collection0.size()];
            int v = 0;
            Iterator iterator0 = collection0.iterator();
            while(true) {
                if(!iterator0.hasNext()) {
                    goto label_16;
                }
                Object object0 = iterator0.next();
                if(v < 0) {
                    h0.throwIndexOverflow();
                }
                this.bind(n0, object0);
                arr_v[v] = n0.executeInsert();
                ++v;
            }
        }
        catch(Throwable throwable0) {
        }
        this.release(n0);
        throw throwable0;
    label_16:
        this.release(n0);
        return arr_v;
    }

    public final long[] insertAndReturnIdsArray(Object[] arr_object) {
        long[] arr_v;
        A.checkNotNullParameter(arr_object, "entities");
        C1.n n0 = this.acquire();
        try {
            arr_v = new long[arr_object.length];
            int v = 0;
            for(int v1 = 0; v < arr_object.length; ++v1) {
                this.bind(n0, arr_object[v]);
                arr_v[v1] = n0.executeInsert();
                ++v;
            }
        }
        catch(Throwable throwable0) {
            this.release(n0);
            throw throwable0;
        }
        this.release(n0);
        return arr_v;
    }

    public final Long[] insertAndReturnIdsArrayBox(Collection collection0) {
        Long[] arr_long;
        A.checkNotNullParameter(collection0, "entities");
        C1.n n0 = this.acquire();
        Iterator iterator0 = collection0.iterator();
        try {
            int v = collection0.size();
            arr_long = new Long[v];
            for(int v1 = 0; v1 < v; ++v1) {
                Object object0 = iterator0.next();
                this.bind(n0, object0);
                arr_long[v1] = n0.executeInsert();
            }
        }
        catch(Throwable throwable0) {
            this.release(n0);
            throw throwable0;
        }
        this.release(n0);
        return arr_long;
    }

    public final Long[] insertAndReturnIdsArrayBox(Object[] arr_object) {
        Long[] arr_long;
        A.checkNotNullParameter(arr_object, "entities");
        C1.n n0 = this.acquire();
        Iterator iterator0 = h.iterator(arr_object);
        try {
            arr_long = new Long[arr_object.length];
            for(int v = 0; v < arr_object.length; ++v) {
                Object object0 = iterator0.next();
                this.bind(n0, object0);
                arr_long[v] = n0.executeInsert();
            }
        }
        catch(Throwable throwable0) {
            this.release(n0);
            throw throwable0;
        }
        this.release(n0);
        return arr_long;
    }

    public final List insertAndReturnIdsList(Collection collection0) {
        List list1;
        A.checkNotNullParameter(collection0, "entities");
        C1.n n0 = this.acquire();
        try {
            List list0 = f0.createListBuilder();
            for(Object object0: collection0) {
                this.bind(n0, object0);
                list0.add(n0.executeInsert());
            }
            list1 = f0.build(list0);
        }
        catch(Throwable throwable0) {
            this.release(n0);
            throw throwable0;
        }
        this.release(n0);
        return list1;
    }

    public final List insertAndReturnIdsList(Object[] arr_object) {
        List list1;
        A.checkNotNullParameter(arr_object, "entities");
        C1.n n0 = this.acquire();
        try {
            List list0 = f0.createListBuilder();
            for(int v = 0; v < arr_object.length; ++v) {
                this.bind(n0, arr_object[v]);
                list0.add(n0.executeInsert());
            }
            list1 = f0.build(list0);
        }
        catch(Throwable throwable0) {
            this.release(n0);
            throw throwable0;
        }
        this.release(n0);
        return list1;
    }
}

