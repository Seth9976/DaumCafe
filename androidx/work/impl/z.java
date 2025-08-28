package androidx.work.impl;

import W1.g;
import W1.o;
import X1.d;
import android.text.TextUtils;
import androidx.lifecycle.S;
import androidx.work.ArrayCreatingInputMerger;
import androidx.work.B;
import androidx.work.D;
import androidx.work.ExistingWorkPolicy;
import androidx.work.I;
import androidx.work.Q;
import androidx.work.a0;
import androidx.work.impl.model.K;
import androidx.work.impl.model.p0;
import androidx.work.impl.workers.CombineContinuationsWorker;
import com.google.common.util.concurrent.l1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class z extends Q {
    public final androidx.work.impl.Q a;
    public final String b;
    public final ExistingWorkPolicy c;
    public final List d;
    public final ArrayList e;
    public final ArrayList f;
    public final List g;
    public boolean h;
    public I i;
    public static final String j;

    static {
        z.j = androidx.work.z.tagWithPrefix("WorkContinuationImpl");
    }

    public z(androidx.work.impl.Q q0, String s, ExistingWorkPolicy existingWorkPolicy0, List list0) {
        this(q0, s, existingWorkPolicy0, list0, null);
    }

    public z(androidx.work.impl.Q q0, String s, ExistingWorkPolicy existingWorkPolicy0, List list0, List list1) {
        super();
        this.a = q0;
        this.b = s;
        this.c = existingWorkPolicy0;
        this.d = list0;
        this.g = list1;
        this.e = new ArrayList(list0.size());
        this.f = new ArrayList();
        if(list1 != null) {
            for(Object object0: list1) {
                this.f.addAll(((z)object0).f);
            }
        }
        for(int v = 0; v < list0.size(); ++v) {
            if(existingWorkPolicy0 == ExistingWorkPolicy.REPLACE && ((a0)list0.get(v)).getWorkSpec().getNextScheduleTimeOverride() != 0x7FFFFFFFFFFFFFFFL) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String s1 = ((a0)list0.get(v)).getStringId();
            this.e.add(s1);
            this.f.add(s1);
        }
    }

    public z(androidx.work.impl.Q q0, List list0) {
        this(q0, null, ExistingWorkPolicy.KEEP, list0, null);
    }

    @Override  // androidx.work.Q
    public final z a(List list0) {
        D d0 = (D)new B(CombineContinuationsWorker.class).setInputMerger(ArrayCreatingInputMerger.class).build();
        ArrayList arrayList0 = new ArrayList(list0.size());
        for(Object object0: list0) {
            arrayList0.add(((z)(((Q)object0))));
        }
        List list1 = Collections.singletonList(d0);
        return new z(this.a, null, ExistingWorkPolicy.KEEP, list1, arrayList0);
    }

    public static boolean b(z z0, HashSet hashSet0) {
        hashSet0.addAll(z0.getIds());
        Set set0 = z.prerequisitesFor(z0);
        for(Object object0: hashSet0) {
            if(set0.contains(((String)object0))) {
                return true;
            }
            if(false) {
                break;
            }
        }
        List list0 = z0.getParents();
        if(list0 != null && !list0.isEmpty()) {
            for(Object object1: list0) {
                if(z.b(((z)object1), hashSet0)) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        hashSet0.removeAll(z0.getIds());
        return false;
    }

    @Override  // androidx.work.Q
    public I enqueue() {
        if(!this.h) {
            g g0 = new g(this);
            ((d)this.a.getWorkTaskExecutor()).executeOnTaskThread(g0);
            this.i = g0.getOperation();
            return this.i;
        }
        androidx.work.z.get().warning(z.j, "Already enqueued work ids (" + TextUtils.join(", ", this.e) + ")");
        return this.i;
    }

    public List getAllIds() {
        return this.f;
    }

    public ExistingWorkPolicy getExistingWorkPolicy() {
        return this.c;
    }

    public List getIds() {
        return this.e;
    }

    public String getName() {
        return this.b;
    }

    public List getParents() {
        return this.g;
    }

    public List getWork() {
        return this.d;
    }

    @Override  // androidx.work.Q
    public l1 getWorkInfos() {
        W1.D d0 = W1.D.forStringIds(this.a, this.f);
        ((d)this.a.getWorkTaskExecutor()).executeOnTaskThread(d0);
        return d0.getFuture();
    }

    @Override  // androidx.work.Q
    public S getWorkInfosLiveData() {
        return o.dedupedMappedLiveDataFor(((p0)this.a.c.workSpecDao()).getWorkStatusPojoLiveDataForIds(this.f), K.WORK_INFO_MAPPER, this.a.d);
    }

    public androidx.work.impl.Q getWorkManagerImpl() {
        return this.a;
    }

    public boolean hasCycles() {
        return z.b(this, new HashSet());
    }

    public boolean isEnqueued() {
        return this.h;
    }

    public void markEnqueued() {
        this.h = true;
    }

    public static Set prerequisitesFor(z z0) {
        Set set0 = new HashSet();
        List list0 = z0.getParents();
        if(list0 != null && !list0.isEmpty()) {
            for(Object object0: list0) {
                set0.addAll(((z)object0).getIds());
            }
        }
        return set0;
    }

    @Override  // androidx.work.Q
    public Q then(List list0) {
        if(list0.isEmpty()) {
            return this;
        }
        List list1 = Collections.singletonList(this);
        return new z(this.a, this.b, ExistingWorkPolicy.KEEP, list0, list1);
    }
}

