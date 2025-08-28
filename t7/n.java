package t7;

import android.os.CancellationSignal;
import androidx.room.m0;
import androidx.room.util.c;
import com.kakao.kandinsky.core.kdphoto.KDPhoto;
import com.kakao.kandinsky.history.KPhotoKey;
import d.q;
import e.s;
import e.t;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;

public final class n {
    public final b a;
    public long b;

    public n(b b0) {
        A.checkNotNullParameter(b0, "historyDao");
        super();
        this.a = b0;
        this.b = System.currentTimeMillis();
    }

    public final Object a(KPhotoKey kPhotoKey0, d d0) {
        n n0;
        s s0;
        if(d0 instanceof s) {
            s0 = (s)d0;
            int v = s0.d;
            if((v & 0x80000000) == 0) {
                s0 = new s(this, d0);
            }
            else {
                s0.d = v ^ 0x80000000;
            }
        }
        else {
            s0 = new s(this, d0);
        }
        Object object0 = s0.b;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(s0.d) {
            case 0: {
                r.throwOnFailure(object0);
                if(kPhotoKey0.getId() == null) {
                    return null;
                }
                s0.a = this;
                s0.d = 1;
                ((l)this.a).getClass();
                m0 m00 = m0.acquire("SELECT * FROM history WHERE uri = ? AND id = ? ORDER BY step DESC LIMIT 1", 2);
                m00.bindString(1, kPhotoKey0.getUri());
                m00.bindLong(2, ((long)kPhotoKey0.getId()));
                CancellationSignal cancellationSignal0 = c.createCancellationSignal();
                i i0 = new i(((l)this.a), m00);
                object0 = androidx.room.i.execute(((l)this.a).a, false, cancellationSignal0, i0, s0);
                if(object0 == object1) {
                    return object1;
                }
                n0 = this;
                break;
            }
            case 1: {
                n0 = s0.a;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((m)object0) != null) {
            n0.getClass();
            q.b.getSerializersModule();
            return (KDPhoto)q.b.decodeFromString(KDPhoto.Companion.serializer(), ((m)object0).e);
        }
        return null;
    }

    public final Object a(List list0, d d0) {
        n n0;
        e.r r0;
        if(d0 instanceof e.r) {
            r0 = (e.r)d0;
            int v = r0.d;
            if((v & 0x80000000) == 0) {
                r0 = new e.r(this, d0);
            }
            else {
                r0.d = v ^ 0x80000000;
            }
        }
        else {
            r0 = new e.r(this, d0);
        }
        Object object0 = r0.b;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(r0.d) {
            case 0: {
                r.throwOnFailure(object0);
                b b0 = this.a;
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object2: list0) {
                    arrayList0.add(this.a(((KDPhoto)object2)));
                }
                r0.a = this;
                r0.d = 1;
                object0 = ((l)b0).a(arrayList0, r0);
                if(object0 == object1) {
                    return object1;
                }
                n0 = this;
                break;
            }
            case 1: {
                n0 = r0.a;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Object object3 = new ArrayList(i0.collectionSizeOrDefault(((Iterable)object0), 10));
        for(Object object4: ((Iterable)object0)) {
            n0.getClass();
            q.b.getSerializersModule();
            ((ArrayList)object3).add(((KDPhoto)q.b.decodeFromString(KDPhoto.Companion.serializer(), ((m)object4).e)));
        }
        return object3;
    }

    public final m a(KDPhoto kDPhoto0) {
        long v;
        Long long0 = kDPhoto0.getId();
        if(long0 == null) {
            v = this.b;
            this.b = v + 1L;
        }
        else {
            v = (long)long0;
        }
        q.b.getSerializersModule();
        return new m(v, kDPhoto0.getOriginalUri(), kDPhoto0.getStep(), System.currentTimeMillis(), q.b.encodeToString(KDPhoto.Companion.serializer(), kDPhoto0));
    }

    public final Object b(List list0, d d0) {
        n n0;
        t t0;
        if(d0 instanceof t) {
            t0 = (t)d0;
            int v = t0.d;
            if((v & 0x80000000) == 0) {
                t0 = new t(this, d0);
            }
            else {
                t0.d = v ^ 0x80000000;
            }
        }
        else {
            t0 = new t(this, d0);
        }
        Object object0 = t0.b;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(t0.d) {
            case 0: {
                r.throwOnFailure(object0);
                t0.a = this;
                t0.d = 1;
                object0 = ((l)this.a).a(list0, t0);
                if(object0 == object1) {
                    return object1;
                }
                n0 = this;
                break;
            }
            case 1: {
                n0 = t0.a;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        List list1 = s0.filterNotNull(((Iterable)object0));
        Object object2 = new ArrayList(i0.collectionSizeOrDefault(list1, 10));
        for(Object object3: list1) {
            n0.getClass();
            q.b.getSerializersModule();
            ((ArrayList)object2).add(((KDPhoto)q.b.decodeFromString(KDPhoto.Companion.serializer(), ((m)object3).e)));
        }
        return object2;
    }
}

