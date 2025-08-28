package androidx.glance.appwidget;

import android.widget.RemoteViews;
import java.util.ArrayList;
import kotlin.collections.s0;
import kotlin.jvm.internal.s;

public final class o0 {
    public static final int $stable;
    public static final n0 Companion;
    public final long[] a;
    public final RemoteViews[] b;
    public final boolean c;
    public final int d;
    public static final o0 e;

    static {
        o0.Companion = new n0(null);
        o0.$stable = 8;
        o0.e = new o0(new long[0], new RemoteViews[0], false, 1);
    }

    public o0(long[] arr_v, RemoteViews[] arr_remoteViews, boolean z, int v) {
        super();
        this.a = arr_v;
        this.b = arr_remoteViews;
        this.c = z;
        this.d = v;
        if(arr_v.length != arr_remoteViews.length) {
            throw new IllegalArgumentException("RemoteCollectionItems has different number of ids and views");
        }
        if(v < 1) {
            throw new IllegalArgumentException("View type count must be >= 1");
        }
        ArrayList arrayList0 = new ArrayList(arr_remoteViews.length);
        for(int v1 = 0; v1 < arr_remoteViews.length; ++v1) {
            arrayList0.add(arr_remoteViews[v1].getLayoutId());
        }
        int v2 = s0.distinct(arrayList0).size();
        if(v2 > this.d) {
            throw new IllegalArgumentException(("View type count is set to " + this.d + ", but the collection contains " + v2 + " different layout ids").toString());
        }
    }

    public o0(long[] arr_v, RemoteViews[] arr_remoteViews, boolean z, int v, s s0) {
        this(arr_v, arr_remoteViews, z, v);
    }

    public static final o0 access$getEmpty$cp() {
        return o0.e;
    }

    public final int getItemCount() {
        return this.a.length;
    }

    public final long getItemId(int v) {
        return this.a[v];
    }

    public final RemoteViews getItemView(int v) {
        return this.b[v];
    }

    public final int getViewTypeCount() {
        return this.d;
    }

    public final boolean hasStableIds() {
        return this.c;
    }
}

