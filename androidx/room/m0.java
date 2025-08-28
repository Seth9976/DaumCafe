package androidx.room;

import Ac.c;
import B1.d;
import C1.l;
import C1.m;
import java.util.TreeMap;
import kotlin.collections.G;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class m0 implements l, m {
    public static final l0 Companion = null;
    public static final int DESIRED_POOL_SIZE = 10;
    public static final int POOL_LIMIT = 15;
    public final int b;
    public final byte[][] blobBindings;
    public volatile String c;
    public final int[] d;
    public final double[] doubleBindings;
    public int e;
    public final long[] longBindings;
    public static final TreeMap queryPool;
    public final String[] stringBindings;

    static {
        m0.Companion = new l0(null);
        m0.queryPool = new TreeMap();
    }

    public m0(int v, s s0) {
        super();
        this.b = v;
        this.d = new int[v + 1];
        this.longBindings = new long[v + 1];
        this.doubleBindings = new double[v + 1];
        this.stringBindings = new String[v + 1];
        this.blobBindings = new byte[v + 1][];
    }

    public static final m0 acquire(String s, int v) {
        return m0.Companion.acquire(s, v);
    }

    @Override  // C1.l
    public void bindBlob(int v, byte[] arr_b) {
        A.checkNotNullParameter(arr_b, "value");
        this.d[v] = 5;
        this.blobBindings[v] = arr_b;
    }

    @Override  // C1.l
    public void bindDouble(int v, double f) {
        this.d[v] = 3;
        this.doubleBindings[v] = f;
    }

    @Override  // C1.l
    public void bindLong(int v, long v1) {
        this.d[v] = 2;
        this.longBindings[v] = v1;
    }

    @Override  // C1.l
    public void bindNull(int v) {
        this.d[v] = 1;
    }

    @Override  // C1.l
    public void bindString(int v, String s) {
        A.checkNotNullParameter(s, "value");
        this.d[v] = 4;
        this.stringBindings[v] = s;
    }

    public final void bindText(int v, String s) {
        A.checkNotNullParameter(s, "value");
        this.bindString(v, s);
    }

    public final void bindTo(d d0) {
        A.checkNotNullParameter(d0, "statement");
        int v = this.getArgCount();
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                switch(this.d[v1]) {
                    case 1: {
                        d0.bindNull(v1);
                        break;
                    }
                    case 2: {
                        d0.bindLong(v1, this.longBindings[v1]);
                        break;
                    }
                    case 3: {
                        d0.bindDouble(v1, this.doubleBindings[v1]);
                        break;
                    }
                    case 4: {
                        String s = this.stringBindings[v1];
                        if(s == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        d0.bindText(v1, s);
                        break;
                    }
                    case 5: {
                        byte[] arr_b = this.blobBindings[v1];
                        if(arr_b == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        d0.bindBlob(v1, arr_b);
                        break;
                    }
                }
                if(v1 == v) {
                    break;
                }
            }
        }
    }

    @Override  // C1.m
    public void bindTo(l l0) {
        A.checkNotNullParameter(l0, "statement");
        int v = this.getArgCount();
        if(1 <= v) {
            for(int v1 = 1; true; ++v1) {
                switch(this.d[v1]) {
                    case 1: {
                        l0.bindNull(v1);
                        break;
                    }
                    case 2: {
                        l0.bindLong(v1, this.longBindings[v1]);
                        break;
                    }
                    case 3: {
                        l0.bindDouble(v1, this.doubleBindings[v1]);
                        break;
                    }
                    case 4: {
                        String s = this.stringBindings[v1];
                        if(s == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        l0.bindString(v1, s);
                        break;
                    }
                    case 5: {
                        byte[] arr_b = this.blobBindings[v1];
                        if(arr_b == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        l0.bindBlob(v1, arr_b);
                        break;
                    }
                }
                if(v1 == v) {
                    break;
                }
            }
        }
    }

    @Override  // C1.l
    public void clearBindings() {
        G.fill$default(this.d, 1, 0, 0, 6, null);
        G.fill$default(this.stringBindings, null, 0, 0, 6, null);
        G.fill$default(this.blobBindings, null, 0, 0, 6, null);
        this.c = null;
    }

    @Override
    public void close() {
    }

    public final void copyArgumentsFrom(m0 m00) {
        A.checkNotNullParameter(m00, "other");
        int v = m00.getArgCount();
        System.arraycopy(m00.d, 0, this.d, 0, v + 1);
        System.arraycopy(m00.longBindings, 0, this.longBindings, 0, v + 1);
        System.arraycopy(m00.stringBindings, 0, this.stringBindings, 0, v + 1);
        System.arraycopy(m00.blobBindings, 0, this.blobBindings, 0, v + 1);
        System.arraycopy(m00.doubleBindings, 0, this.doubleBindings, 0, v + 1);
    }

    public static final m0 copyFrom(m m0) {
        return m0.Companion.copyFrom(m0);
    }

    @Override  // C1.m
    public int getArgCount() {
        return this.e;
    }

    public static void getBlobBindings$annotations() {
    }

    public final int getCapacity() {
        return this.b;
    }

    public static void getDoubleBindings$annotations() {
    }

    public static void getLongBindings$annotations() {
    }

    @Override  // C1.m
    public String getSql() {
        String s = this.c;
        if(s == null) {
            throw new IllegalStateException("Required value was null.");
        }
        return s;
    }

    public static void getStringBindings$annotations() {
    }

    public final void init(String s, int v) {
        A.checkNotNullParameter(s, "query");
        this.c = s;
        this.e = v;
    }

    public final void release() {
        TreeMap treeMap0 = m0.queryPool;
        __monitor_enter(treeMap0);
        try {
            treeMap0.put(this.b, this);
            m0.Companion.prunePoolLocked$room_runtime_release();
        }
        catch(Throwable throwable0) {
            __monitor_exit(treeMap0);
            throw throwable0;
        }
        __monitor_exit(treeMap0);
    }

    public final j0 toRoomRawQuery() {
        return new j0(this.getSql(), new c(this, 8));
    }
}

