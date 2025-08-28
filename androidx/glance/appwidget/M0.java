package androidx.glance.appwidget;

import android.annotation.SuppressLint;
import android.widget.RemoteViews;
import java.util.ArrayList;
import kotlin.collections.i0;
import kotlin.collections.s0;

public final class m0 {
    public static final int $stable = 8;
    public final ArrayList a;
    public final ArrayList b;
    public boolean c;
    public int d;

    public m0() {
        super();
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    @SuppressLint({"MissingGetterMatchingBuilder"})
    public final m0 addItem(long v, RemoteViews remoteViews0) {
        this.a.add(v);
        this.b.add(remoteViews0);
        return this;
    }

    public final o0 build() {
        ArrayList arrayList0 = this.b;
        if(this.d < 1) {
            ArrayList arrayList1 = new ArrayList(i0.collectionSizeOrDefault(arrayList0, 10));
            for(Object object0: arrayList0) {
                arrayList1.add(((RemoteViews)object0).getLayoutId());
            }
            this.d = s0.distinct(arrayList1).size();
        }
        return new o0(s0.toLongArray(this.a), ((RemoteViews[])arrayList0.toArray(new RemoteViews[0])), this.c, Math.max(this.d, 1), null);
    }

    public final m0 setHasStableIds(boolean z) {
        this.c = z;
        return this;
    }

    public final m0 setViewTypeCount(int v) {
        this.d = v;
        return this;
    }
}

