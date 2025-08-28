package coil.disk;

import java.io.Closeable;
import java.io.EOFException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.text.Regex;
import kotlin.text.T;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.L;
import kotlinx.coroutines.W;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o1;
import okio.N;
import okio.V;
import okio.m;
import okio.n;
import okio.x;

public final class j implements Closeable, Flushable {
    public static final e Companion = null;
    public static final String JOURNAL_FILE = "journal";
    public static final String JOURNAL_FILE_BACKUP = "journal.bkp";
    public static final String JOURNAL_FILE_TMP = "journal.tmp";
    public static final String MAGIC = "libcore.io.DiskLruCache";
    public static final String VERSION = "1";
    public final V b;
    public final long c;
    public final int d;
    public final int e;
    public final V f;
    public final V g;
    public final V h;
    public final LinkedHashMap i;
    public final kotlinx.coroutines.V j;
    public long k;
    public int l;
    public m m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final i s;
    public static final Regex t;

    static {
        j.Companion = new e(null);
        j.t = new Regex("[a-z0-9_-]{1,120}");
    }

    public j(x x0, V v0, L l0, long v1, int v2, int v3) {
        super();
        this.b = v0;
        this.c = v1;
        this.d = v2;
        this.e = v3;
        if(v1 <= 0L) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if(v3 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.f = v0.resolve("journal");
        this.g = v0.resolve("journal.tmp");
        this.h = v0.resolve("journal.bkp");
        this.i = new LinkedHashMap(0, 0.75f, true);
        this.j = W.CoroutineScope(((JobSupport)o1.SupervisorJob$default(null, 1, null)).plus(l0.limitedParallelism(1)));
        this.s = new i(x0);  // 初始化器: Lokio/ForwardingFileSystem;-><init>(Lokio/x;)V
    }

    public final void a() {
        if(this.p) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public static final void access$completeEdit(j j0, f f0, boolean z) {
        g g0;
        __monitor_enter(j0);
        try {
            g0 = f0.getEntry();
            if(!A.areEqual(g0.getCurrentEditor(), f0)) {
                throw new IllegalStateException("Check failed.");
            }
            if(!z || g0.getZombie()) {
                goto label_34;
            }
            else {
                int v = j0.e;
                int v1 = 0;
                while(true) {
                    if(v1 >= v) {
                        goto label_16;
                    }
                    if(f0.getWritten()[v1]) {
                        V v2 = (V)g0.getDirtyFiles().get(v1);
                        if(j0.s.exists(v2)) {
                            ++v1;
                            continue;
                        }
                    }
                    else {
                        ++v1;
                        continue;
                    }
                    f0.abort();
                    goto label_14;
                }
            }
            goto label_41;
        }
        catch(Throwable throwable0) {
            __monitor_exit(j0);
            throw throwable0;
        }
    label_14:
        __monitor_exit(j0);
        return;
        try {
        label_16:
            int v3 = j0.e;
            for(int v4 = 0; v4 < v3; ++v4) {
                V v5 = (V)g0.getDirtyFiles().get(v4);
                V v6 = (V)g0.getCleanFiles().get(v4);
                if(j0.s.exists(v5)) {
                    j0.s.atomicMove(v5, v6);
                }
                else {
                    V v7 = (V)g0.getCleanFiles().get(v4);
                    coil.util.e.createFile(j0.s, v7);
                }
                long v8 = g0.getLengths()[v4];
                Long long0 = j0.s.metadata(v6).getSize();
                long v9 = long0 == null ? 0L : ((long)long0);
                g0.getLengths()[v4] = v9;
                j0.k = j0.k - v8 + v9;
            }
            goto label_41;
        label_34:
            int v10 = j0.e;
            for(int v11 = 0; v11 < v10; ++v11) {
                V v12 = (V)g0.getDirtyFiles().get(v11);
                j0.s.delete(v12);
            }
        label_41:
            g0.setCurrentEditor(null);
            if(!g0.getZombie()) {
                ++j0.l;
                m m0 = j0.m;
                A.checkNotNull(m0);
                if(z || g0.getReadable()) {
                    g0.setReadable(true);
                    m0.writeUtf8("CLEAN");
                    m0.writeByte(0x20);
                    m0.writeUtf8(g0.getKey());
                    g0.writeLengths(m0);
                }
                else {
                    j0.i.remove(g0.getKey());
                    m0.writeUtf8("REMOVE");
                    m0.writeByte(0x20);
                    m0.writeUtf8(g0.getKey());
                }
                m0.writeByte(10);
                m0.flush();
                if(j0.k > j0.c || j0.l >= 2000) {
                    j0.b();
                }
                goto label_62;
            }
            goto label_64;
        }
        catch(Throwable throwable0) {
            __monitor_exit(j0);
            throw throwable0;
        }
    label_62:
        __monitor_exit(j0);
        return;
        try {
        label_64:
            j0.f(g0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(j0);
            throw throwable0;
        }
        __monitor_exit(j0);
    }

    public static final boolean access$getClosed$p(j j0) {
        return j0.p;
    }

    public static final V access$getDirectory$p(j j0) {
        return j0.b;
    }

    public static final i access$getFileSystem$p(j j0) {
        return j0.s;
    }

    public static final boolean access$getInitialized$p(j j0) {
        return j0.o;
    }

    public static final int access$getValueCount$p(j j0) {
        return j0.e;
    }

    public static final boolean access$journalRewriteRequired(j j0) {
        return j0.l >= 2000;
    }

    public static final boolean access$removeEntry(j j0, g g0) {
        j0.f(g0);
        return true;
    }

    public static final void access$setHasJournalErrors$p(j j0, boolean z) {
        j0.n = z;
    }

    public static final void access$setJournalWriter$p(j j0, m m0) {
        j0.m = m0;
    }

    public static final void access$setMostRecentRebuildFailed$p(j j0, boolean z) {
        j0.r = z;
    }

    public static final void access$setMostRecentTrimFailed$p(j j0, boolean z) {
        j0.q = z;
    }

    public static final void access$trimToSize(j j0) {
        j0.g();
    }

    public static final void access$writeJournal(j j0) {
        j0.i();
    }

    public final void b() {
        DiskLruCache.launchCleanup.1 diskLruCache$launchCleanup$10 = new DiskLruCache.launchCleanup.1(this, null);
        l.launch$default(this.j, null, null, diskLruCache$launchCleanup$10, 3, null);
    }

    public final void c() {
        long v = 0L;
        Iterator iterator0 = this.i.values().iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            g g0 = (g)object0;
            int v1 = this.e;
            int v2 = 0;
            if(g0.getCurrentEditor() == null) {
                while(v2 < v1) {
                    v += g0.getLengths()[v2];
                    ++v2;
                }
            }
            else {
                g0.setCurrentEditor(null);
                while(v2 < v1) {
                    V v3 = (V)g0.getCleanFiles().get(v2);
                    this.s.delete(v3);
                    V v4 = (V)g0.getDirtyFiles().get(v2);
                    this.s.delete(v4);
                    ++v2;
                }
                iterator0.remove();
            }
        }
        this.k = v;
    }

    @Override
    public void close() {
        __monitor_enter(this);
        try {
            if(this.o && !this.p) {
                g[] arr_g = (g[])this.i.values().toArray(new g[0]);
                for(int v = 0; v < arr_g.length; ++v) {
                    f f0 = arr_g[v].getCurrentEditor();
                    if(f0 != null) {
                        f0.detach();
                    }
                }
                this.g();
                W.cancel$default(this.j, null, 1, null);
                m m0 = this.m;
                A.checkNotNull(m0);
                m0.close();
                this.m = null;
                this.p = true;
                goto label_17;
            }
            goto label_19;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_17:
        __monitor_exit(this);
        return;
        try {
        label_19:
            this.p = true;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void d() {
        Object object0;
        i i0 = this.s;
        V v0 = this.f;
        n n0 = N.buffer(i0.source(v0));
        Throwable throwable0 = null;
        try {
            String s = n0.readUtf8LineStrict();
            String s1 = n0.readUtf8LineStrict();
            String s2 = n0.readUtf8LineStrict();
            String s3 = n0.readUtf8LineStrict();
            String s4 = n0.readUtf8LineStrict();
            if(!A.areEqual("libcore.io.DiskLruCache", s) || !A.areEqual("1", s1) || !A.areEqual(String.valueOf(this.d), s2) || !A.areEqual(String.valueOf(this.e), s3) || s4.length() > 0) {
                throw new IOException("unexpected journal header: [" + s + ", " + s1 + ", " + s2 + ", " + s3 + ", " + s4 + ']');
            }
            int v1 = 0;
            try {
                while(true) {
                    this.e(n0.readUtf8LineStrict());
                    ++v1;
                }
            }
            catch(EOFException unused_ex) {
                this.l = v1 - this.i.size();
                if(n0.exhausted()) {
                    this.m = N.buffer(new k(i0.appendingSink(v0), new DiskLruCache.newJournalWriter.faultHidingSink.1(this)));
                }
                else {
                    this.i();
                }
                object0 = kotlin.L.INSTANCE;
                try {
                    n0.close();
                }
                catch(Throwable throwable0) {
                }
            }
        }
        catch(Throwable throwable1) {
            if(n0 != null) {
                try {
                    n0.close();
                }
                catch(Throwable throwable2) {
                    kotlin.g.addSuppressed(throwable1, throwable2);
                }
            }
            throwable0 = throwable1;
            object0 = null;
        }
        if(throwable0 != null) {
            throw throwable0;
        }
        A.checkNotNull(object0);
    }

    public final void e(String s) {
        String s1;
        int v = T.indexOf$default(s, ' ', 0, false, 6, null);
        if(v == -1) {
            throw new IOException("unexpected journal line: " + s);
        }
        int v1 = T.indexOf$default(s, ' ', v + 1, false, 4, null);
        LinkedHashMap linkedHashMap0 = this.i;
        if(v1 == -1) {
            s1 = s.substring(v + 1);
            A.checkNotNullExpressionValue(s1, "this as java.lang.String).substring(startIndex)");
            if(v == 6 && kotlin.text.N.startsWith$default(s, "REMOVE", false, 2, null)) {
                linkedHashMap0.remove(s1);
                return;
            }
        }
        else {
            s1 = s.substring(v + 1, v1);
            A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        Object object0 = linkedHashMap0.get(s1);
        if(object0 == null) {
            object0 = new g(this, s1);
            linkedHashMap0.put(s1, object0);
        }
        if(v1 != -1 && v == 5 && kotlin.text.N.startsWith$default(s, "CLEAN", false, 2, null)) {
            String s2 = s.substring(v1 + 1);
            A.checkNotNullExpressionValue(s2, "this as java.lang.String).substring(startIndex)");
            List list0 = T.split$default(s2, new char[]{' '}, false, 0, 6, null);
            ((g)object0).setReadable(true);
            ((g)object0).setCurrentEditor(null);
            ((g)object0).setLengths(list0);
            return;
        }
        if(v1 == -1 && v == 5 && kotlin.text.N.startsWith$default(s, "DIRTY", false, 2, null)) {
            ((g)object0).setCurrentEditor(new f(this, ((g)object0)));
            return;
        }
        if(v1 != -1 || v != 4 || !kotlin.text.N.startsWith$default(s, "READ", false, 2, null)) {
            throw new IOException("unexpected journal line: " + s);
        }
    }

    public final f edit(String s) {
        f f0;
        __monitor_enter(this);
        try {
            this.a();
            j.h(s);
            this.initialize();
            g g0 = (g)this.i.get(s);
            if((g0 == null ? null : g0.getCurrentEditor()) == null) {
                if(g0 == null || g0.getLockingSnapshotCount() == 0) {
                    if(!this.q && !this.r) {
                        m m0 = this.m;
                        A.checkNotNull(m0);
                        m0.writeUtf8("DIRTY");
                        m0.writeByte(0x20);
                        m0.writeUtf8(s);
                        m0.writeByte(10);
                        m0.flush();
                        if(!this.n) {
                            if(g0 == null) {
                                g0 = new g(this, s);
                                this.i.put(s, g0);
                            }
                            f0 = new f(this, g0);
                            g0.setCurrentEditor(f0);
                            goto label_21;
                        }
                        goto label_23;
                    }
                    goto label_25;
                }
                goto label_32;
            }
            goto label_34;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_21:
        __monitor_exit(this);
        return f0;
    label_23:
        __monitor_exit(this);
        return null;
        try {
        label_25:
            this.b();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return null;
    label_32:
        __monitor_exit(this);
        return null;
    label_34:
        __monitor_exit(this);
        return null;
    }

    public final void evictAll() {
        __monitor_enter(this);
        try {
            this.initialize();
            g[] arr_g = (g[])this.i.values().toArray(new g[0]);
            for(int v = 0; v < arr_g.length; ++v) {
                this.f(arr_g[v]);
            }
            this.q = false;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void f(g g0) {
        if(g0.getLockingSnapshotCount() > 0) {
            m m0 = this.m;
            if(m0 != null) {
                m0.writeUtf8("DIRTY");
                m0.writeByte(0x20);
                m0.writeUtf8(g0.getKey());
                m0.writeByte(10);
                m0.flush();
            }
        }
        if(g0.getLockingSnapshotCount() <= 0 && g0.getCurrentEditor() == null) {
            for(int v = 0; v < this.e; ++v) {
                V v1 = (V)g0.getCleanFiles().get(v);
                this.s.delete(v1);
                this.k -= g0.getLengths()[v];
                g0.getLengths()[v] = 0L;
            }
            ++this.l;
            m m1 = this.m;
            if(m1 != null) {
                m1.writeUtf8("REMOVE");
                m1.writeByte(0x20);
                m1.writeUtf8(g0.getKey());
                m1.writeByte(10);
            }
            this.i.remove(g0.getKey());
            if(this.l >= 2000) {
                this.b();
            }
            return;
        }
        g0.setZombie(true);
    }

    @Override
    public void flush() {
        __monitor_enter(this);
        try {
            if(this.o) {
                this.a();
                this.g();
                m m0 = this.m;
                A.checkNotNull(m0);
                m0.flush();
                goto label_11;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_11:
        __monitor_exit(this);
        return;
    label_13:
        __monitor_exit(this);
    }

    public final void g() {
        while(this.k > this.c) {
            Iterator iterator0 = this.i.values().iterator();
        label_2:
            if(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                g g0 = (g)object0;
                if(!g0.getZombie()) {
                    this.f(g0);
                    continue;
                }
                goto label_2;
            }
            return;
        }
        this.q = false;
    }

    public final h get(String s) {
        h h0;
        __monitor_enter(this);
        try {
            this.a();
            j.h(s);
            this.initialize();
            g g0 = (g)this.i.get(s);
            if(g0 != null) {
                h0 = g0.snapshot();
                if(h0 != null) {
                    ++this.l;
                    m m0 = this.m;
                    A.checkNotNull(m0);
                    m0.writeUtf8("READ");
                    m0.writeByte(0x20);
                    m0.writeUtf8(s);
                    m0.writeByte(10);
                    if(this.l >= 2000) {
                        this.b();
                    }
                    goto label_21;
                }
            }
            goto label_23;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_21:
        __monitor_exit(this);
        return h0;
    label_23:
        __monitor_exit(this);
        return null;
    }

    public static void h(String s) {
        if(!j.t.matches(s)) {
            throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + s + '\"').toString());
        }
    }

    public final void i() {
        kotlin.L l0;
        Throwable throwable1;
        m m1;
        __monitor_enter(this);
        try {
            m m0 = this.m;
            if(m0 != null) {
                m0.close();
            }
            m1 = N.buffer(this.s.sink(this.g, false));
            throwable1 = null;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        try {
            m1.writeUtf8("libcore.io.DiskLruCache").writeByte(10);
            m1.writeUtf8("1").writeByte(10);
            m1.writeDecimalLong(((long)this.d)).writeByte(10);
            m1.writeDecimalLong(((long)this.e)).writeByte(10);
            m1.writeByte(10);
            for(Object object0: this.i.values()) {
                g g0 = (g)object0;
                if(g0.getCurrentEditor() == null) {
                    m1.writeUtf8("CLEAN");
                    m1.writeByte(0x20);
                    m1.writeUtf8(g0.getKey());
                    g0.writeLengths(m1);
                }
                else {
                    m1.writeUtf8("DIRTY");
                    m1.writeByte(0x20);
                    m1.writeUtf8(g0.getKey());
                }
                m1.writeByte(10);
            }
            l0 = kotlin.L.INSTANCE;
            goto label_38;
        label_30:
            if(m1 != null) {
                goto label_31;
            }
            l0 = null;
            throwable1 = throwable2;
            goto label_41;
        }
        catch(Throwable throwable2) {
            goto label_30;
        }
        try {
        label_31:
            m1.close();
            l0 = null;
            throwable1 = throwable2;
            goto label_41;
        }
        catch(Throwable throwable3) {
            try {
                kotlin.g.addSuppressed(throwable2, throwable3);
                l0 = null;
                throwable1 = throwable2;
                goto label_41;
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        }
        try {
        label_38:
            m1.close();
        }
        catch(Throwable throwable1) {
        }
        try {
        label_41:
            if(throwable1 != null) {
                throw throwable1;
            }
            A.checkNotNull(l0);
            if(this.s.exists(this.f)) {
                this.s.atomicMove(this.f, this.h);
                this.s.atomicMove(this.g, this.f);
                this.s.delete(this.h);
            }
            else {
                this.s.atomicMove(this.g, this.f);
            }
            this.m = N.buffer(new k(this.s.appendingSink(this.f), new DiskLruCache.newJournalWriter.faultHidingSink.1(this)));
            this.l = 0;
            this.n = false;
            this.r = false;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void initialize() {
        __monitor_enter(this);
        try {
            if(!this.o) {
                this.s.delete(this.g);
                if(this.s.exists(this.h)) {
                    if(this.s.exists(this.f)) {
                        this.s.delete(this.h);
                    }
                    else {
                        this.s.atomicMove(this.h, this.f);
                    }
                }
                if(this.s.exists(this.f)) {
                    try {
                        this.d();
                        this.c();
                        this.o = true;
                        goto label_27;
                    }
                    catch(IOException unused_ex) {
                    }
                    goto label_13;
                }
                goto label_20;
            }
            goto label_29;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        try {
        label_13:
            this.close();
            coil.util.e.deleteContents(this.s, this.b);
            goto label_19;
        }
        catch(Throwable throwable1) {
            try {
                this.p = false;
                throw throwable1;
            label_19:
                this.p = false;
            label_20:
                this.i();
                this.o = true;
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        }
        __monitor_exit(this);
        return;
    label_27:
        __monitor_exit(this);
        return;
    label_29:
        __monitor_exit(this);
    }

    public final boolean remove(String s) {
        __monitor_enter(this);
        try {
            this.a();
            j.h(s);
            this.initialize();
            g g0 = (g)this.i.get(s);
            if(g0 != null) {
                this.f(g0);
                if(this.k <= this.c) {
                    this.q = false;
                }
                goto label_13;
            }
            goto label_15;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_13:
        __monitor_exit(this);
        return true;
    label_15:
        __monitor_exit(this);
        return false;
    }

    public final long size() {
        __monitor_enter(this);
        try {
            this.initialize();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.k;
    }
}

