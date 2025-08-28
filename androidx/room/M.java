package androidx.room;

import B1.b;
import B1.d;
import S7.a;
import androidx.room.util.i;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;

public abstract class m {
    public m() {
        super();
    }

    public abstract String a();

    public abstract void bind(d arg1, Object arg2);

    public final void insert(b b0, Iterable iterable0) {
        A.checkNotNullParameter(b0, "connection");
        if(iterable0 == null) {
            return;
        }
        d d0 = b0.prepare(this.a());
        try {
            for(Object object0: iterable0) {
                if(object0 != null) {
                    this.bind(d0, object0);
                    d0.step();
                    d0.reset();
                }
            }
        }
        catch(Throwable throwable0) {
            a.closeFinally(d0, throwable0);
            throw throwable0;
        }
        a.closeFinally(d0, null);
    }

    public final void insert(b b0, Object object0) {
        A.checkNotNullParameter(b0, "connection");
        if(object0 == null) {
            return;
        }
        d d0 = b0.prepare(this.a());
        try {
            this.bind(d0, object0);
            d0.step();
        }
        catch(Throwable throwable0) {
            a.closeFinally(d0, throwable0);
            throw throwable0;
        }
        a.closeFinally(d0, null);
    }

    public final void insert(b b0, Object[] arr_object) {
        A.checkNotNullParameter(b0, "connection");
        if(arr_object == null) {
            return;
        }
        d d0 = b0.prepare(this.a());
        try {
            for(Object object0: arr_object) {
                if(object0 != null) {
                    this.bind(d0, object0);
                    d0.step();
                    d0.reset();
                }
            }
        }
        catch(Throwable throwable0) {
            a.closeFinally(d0, throwable0);
            throw throwable0;
        }
        a.closeFinally(d0, null);
    }

    public final long insertAndReturnId(b b0, Object object0) {
        A.checkNotNullParameter(b0, "connection");
        if(object0 == null) {
            return -1L;
        }
        d d0 = b0.prepare(this.a());
        try {
            this.bind(d0, object0);
            d0.step();
        }
        catch(Throwable throwable0) {
            a.closeFinally(d0, throwable0);
            throw throwable0;
        }
        a.closeFinally(d0, null);
        return i.getLastInsertedRowId(b0);
    }

    public final long[] insertAndReturnIdsArray(b b0, Collection collection0) {
        long v2;
        long[] arr_v;
        A.checkNotNullParameter(b0, "connection");
        int v = 0;
        if(collection0 == null) {
            return new long[0];
        }
        d d0 = b0.prepare(this.a());
        try {
            int v1 = collection0.size();
            arr_v = new long[v1];
            while(true) {
                if(v >= v1) {
                    goto label_24;
                }
                Object object0 = s0.elementAt(collection0, v);
                if(object0 == null) {
                    v2 = -1L;
                }
                else {
                    this.bind(d0, object0);
                    d0.step();
                    d0.reset();
                    v2 = i.getLastInsertedRowId(b0);
                }
                arr_v[v] = v2;
                ++v;
            }
        }
        catch(Throwable throwable0) {
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable1) {
            a.closeFinally(d0, throwable0);
            throw throwable1;
        }
    label_24:
        a.closeFinally(d0, null);
        return arr_v;
    }

    public final long[] insertAndReturnIdsArray(b b0, Object[] arr_object) {
        long v1;
        long[] arr_v;
        A.checkNotNullParameter(b0, "connection");
        int v = 0;
        if(arr_object == null) {
            return new long[0];
        }
        d d0 = b0.prepare(this.a());
        try {
            arr_v = new long[arr_object.length];
            while(true) {
                if(v >= arr_object.length) {
                    goto label_23;
                }
                Object object0 = arr_object[v];
                if(object0 == null) {
                    v1 = -1L;
                }
                else {
                    this.bind(d0, object0);
                    d0.step();
                    d0.reset();
                    v1 = i.getLastInsertedRowId(b0);
                }
                arr_v[v] = v1;
                ++v;
            }
        }
        catch(Throwable throwable0) {
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable1) {
            a.closeFinally(d0, throwable0);
            throw throwable1;
        }
    label_23:
        a.closeFinally(d0, null);
        return arr_v;
    }

    public final Long[] insertAndReturnIdsArrayBox(b b0, Collection collection0) {
        long v2;
        Long[] arr_long;
        A.checkNotNullParameter(b0, "connection");
        int v = 0;
        if(collection0 == null) {
            return new Long[0];
        }
        d d0 = b0.prepare(this.a());
        try {
            int v1 = collection0.size();
            arr_long = new Long[v1];
            while(true) {
                if(v >= v1) {
                    goto label_24;
                }
                Object object0 = s0.elementAt(collection0, v);
                if(object0 == null) {
                    v2 = -1L;
                }
                else {
                    this.bind(d0, object0);
                    d0.step();
                    d0.reset();
                    v2 = i.getLastInsertedRowId(b0);
                }
                arr_long[v] = v2;
                ++v;
            }
        }
        catch(Throwable throwable0) {
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable1) {
            a.closeFinally(d0, throwable0);
            throw throwable1;
        }
    label_24:
        a.closeFinally(d0, null);
        return arr_long;
    }

    public final Long[] insertAndReturnIdsArrayBox(b b0, Object[] arr_object) {
        long v1;
        Long[] arr_long;
        A.checkNotNullParameter(b0, "connection");
        int v = 0;
        if(arr_object == null) {
            return new Long[0];
        }
        d d0 = b0.prepare(this.a());
        try {
            arr_long = new Long[arr_object.length];
            while(true) {
                if(v >= arr_object.length) {
                    goto label_23;
                }
                Object object0 = arr_object[v];
                if(object0 == null) {
                    v1 = -1L;
                }
                else {
                    this.bind(d0, object0);
                    d0.step();
                    d0.reset();
                    v1 = i.getLastInsertedRowId(b0);
                }
                arr_long[v] = v1;
                ++v;
            }
        }
        catch(Throwable throwable0) {
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable1) {
            a.closeFinally(d0, throwable0);
            throw throwable1;
        }
    label_23:
        a.closeFinally(d0, null);
        return arr_long;
    }

    public final List insertAndReturnIdsList(b b0, Collection collection0) {
        A.checkNotNullParameter(b0, "connection");
        if(collection0 == null) {
            return h0.emptyList();
        }
        List list0 = f0.createListBuilder();
        d d0 = b0.prepare(this.a());
        try {
            Iterator iterator0 = collection0.iterator();
            while(true) {
                if(!iterator0.hasNext()) {
                    goto label_21;
                }
                Object object0 = iterator0.next();
                if(object0 == null) {
                    list0.add(-1L);
                }
                else {
                    this.bind(d0, object0);
                    d0.step();
                    d0.reset();
                    list0.add(i.getLastInsertedRowId(b0));
                }
            }
        }
        catch(Throwable throwable0) {
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable1) {
            a.closeFinally(d0, throwable0);
            throw throwable1;
        }
    label_21:
        a.closeFinally(d0, null);
        return f0.build(list0);
    }

    public final List insertAndReturnIdsList(b b0, Object[] arr_object) {
        int v;
        A.checkNotNullParameter(b0, "connection");
        if(arr_object == null) {
            return h0.emptyList();
        }
        List list0 = f0.createListBuilder();
        d d0 = b0.prepare(this.a());
        try {
            v = 0;
            while(true) {
            label_6:
                if(v >= arr_object.length) {
                    goto label_23;
                }
                Object object0 = arr_object[v];
                if(object0 == null) {
                    list0.add(-1L);
                }
                else {
                    this.bind(d0, object0);
                    d0.step();
                    d0.reset();
                    list0.add(i.getLastInsertedRowId(b0));
                }
                ++v;
            }
        }
        catch(Throwable throwable0) {
        }
        try {
            throw throwable0;
        }
        catch(Throwable throwable1) {
            a.closeFinally(d0, throwable0);
            throw throwable1;
        }
        ++v;
        goto label_6;
    label_23:
        a.closeFinally(d0, null);
        return f0.build(list0);
    }
}

