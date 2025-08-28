package G5;

import N4.c;
import N4.e;
import N4.j;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.collection.f;
import c6.a;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped.Reason;
import f3.E;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.ListIterator;
import java.util.Map.Entry;
import java.util.Set;
import jeb.synthetic.TWR;
import m3.n;
import n3.m;
import n3.p;
import n3.q;
import n3.r;
import net.daum.android.cafe.v5.domain.model.OtablePostCommentModel;
import net.daum.android.cafe.v5.domain.model.OtableWebViewBestCommentModel;
import net.daum.android.cafe.v5.domain.usecase.block.b;
import net.daum.android.cafe.v5.presentation.model.LatestPost.Companion;

public final class t implements c, e, a, p, net.daum.android.cafe.v5.domain.usecase.block.a, o3.a {
    public final int b;
    public final Object c;
    public final Object d;

    public t(int v, Object object0, Object object1) {
        this.b = v;
        this.c = object0;
        this.d = object1;
        super();
    }

    @Override  // n3.p
    public Object apply(Object object0) {
        r r0 = (r)this.c;
        n3.a a0 = (n3.a)r0.e;
        E e0 = (E)this.d;
        Object object1 = r0.e(((SQLiteDatabase)object0), e0, a0.c);
        Priority[] arr_priority = Priority.values();
        for(int v = 0; v < arr_priority.length; ++v) {
            Priority priority0 = arr_priority[v];
            if(priority0 != e0.getPriority()) {
                int v1 = a0.c - ((ArrayList)object1).size();
                if(v1 <= 0) {
                    break;
                }
                ((ArrayList)object1).addAll(r0.e(((SQLiteDatabase)object0), e0.withPriority(priority0), v1));
            }
        }
        HashMap hashMap0 = new HashMap();
        StringBuilder stringBuilder0 = new StringBuilder("event_id IN (");
        for(int v2 = 0; v2 < ((ArrayList)object1).size(); ++v2) {
            stringBuilder0.append(((m)((ArrayList)object1).get(v2)).getId());
            if(v2 < ((ArrayList)object1).size() - 1) {
                stringBuilder0.append(',');
            }
        }
        stringBuilder0.append(')');
        Cursor cursor0 = ((SQLiteDatabase)object0).query("event_metadata", new String[]{"event_id", "name", "value"}, stringBuilder0.toString(), null, null, null, null);
        while(true) {
            try {
                if(!cursor0.moveToNext()) {
                    break;
                }
                long v3 = cursor0.getLong(0);
                Set set0 = (Set)hashMap0.get(v3);
                if(set0 == null) {
                    set0 = new HashSet();
                    hashMap0.put(v3, set0);
                }
                set0.add(new q(cursor0.getString(1), cursor0.getString(2)));
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(cursor0, throwable0);
                throw throwable0;
            }
        }
        cursor0.close();
        ListIterator listIterator0 = ((ArrayList)object1).listIterator();
        while(listIterator0.hasNext()) {
            m m0 = (m)listIterator0.next();
            if(hashMap0.containsKey(m0.getId())) {
                f3.t t0 = m0.getEvent().toBuilder();
                for(Object object2: ((Set)hashMap0.get(m0.getId()))) {
                    t0.addMetadata(((q)object2).a, ((q)object2).b);
                }
                listIterator0.set(m.create(m0.getId(), m0.getTransportContext(), t0.build()));
            }
        }
        return object1;
    }

    @Override  // o3.a
    public Object execute() {
        if(this.b != 3) {
            n n0 = (n)this.c;
            n0.getClass();
            for(Object object0: ((HashMap)this.d).entrySet()) {
                long v = (long)(((int)(((Integer)((Map.Entry)object0).getValue()))));
                String s = (String)((Map.Entry)object0).getKey();
                ((r)n0.i).recordLogEventDropped(v, LogEventDropped.Reason.INVALID_PAYLOD, s);
            }
            return null;
        }
        ((r)((n)this.c).c).recordSuccess(((Iterable)this.d));
        return null;
    }

    @Override  // c6.a
    public void handle(c6.c c0) {
        ((a)this.c).handle(c0);
        ((a)this.d).handle(c0);
    }

    @Override  // net.daum.android.cafe.v5.domain.usecase.block.a
    public boolean isBlocked() {
        switch(this.b) {
            case 6: {
                return Companion.a(((b)this.c), ((String)this.d));
            }
            case 7: {
                return net.daum.android.cafe.v5.presentation.model.OtablePostComment.Companion.a(((b)this.c), ((OtablePostCommentModel)this.d));
            }
            default: {
                String s = ((OtableWebViewBestCommentModel)this.d).getWriter().getProfileId();
                return ((b)this.c).invoke(s);
            }
        }
    }

    @Override  // N4.e
    public void onComplete(j j0) {
        ((k6.m)this.c).a(((Intent)this.d));
    }

    @Override  // N4.c
    public Object then(j j0) {
        D0.c c0 = (D0.c)this.c;
        String s = (String)this.d;
        __monitor_enter(c0);
        try {
            ((f)c0.b).remove(s);
        }
        catch(Throwable throwable0) {
            __monitor_exit(c0);
            throw throwable0;
        }
        __monitor_exit(c0);
        return j0;
    }
}

