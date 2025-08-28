package okhttp3.internal.cache;

import androidx.compose.animation.j0;
import be.f;
import be.k;
import fe.a;
import fe.c;
import ge.s;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.text.Regex;
import kotlin.text.T;
import okio.N;
import okio.m;

public final class n implements Closeable, Flushable {
    public static final long ANY_SEQUENCE_NUMBER;
    public static final String CLEAN;
    public static final h Companion;
    public static final String DIRTY;
    public static final String JOURNAL_FILE;
    public static final String JOURNAL_FILE_BACKUP;
    public static final String JOURNAL_FILE_TEMP;
    public static final Regex LEGAL_KEY_PATTERN;
    public static final String MAGIC;
    public static final String READ;
    public static final String REMOVE;
    public static final String VERSION_1;
    public final c b;
    public final File c;
    public final int d;
    public final int e;
    public long f;
    public final File g;
    public final File h;
    public final File i;
    public long j;
    public m k;
    public final LinkedHashMap l;
    public int m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public long t;
    public final f u;
    public final l v;

    static {
        n.Companion = new h(null);
        n.JOURNAL_FILE = "journal";
        n.JOURNAL_FILE_TEMP = "journal.tmp";
        n.JOURNAL_FILE_BACKUP = "journal.bkp";
        n.MAGIC = "libcore.io.DiskLruCache";
        n.VERSION_1 = "1";
        n.ANY_SEQUENCE_NUMBER = -1L;
        n.LEGAL_KEY_PATTERN = new Regex("[a-z0-9_-]{1,120}");
        n.CLEAN = "CLEAN";
        n.DIRTY = "DIRTY";
        n.REMOVE = "REMOVE";
        n.READ = "READ";
    }

    public n(c c0, File file0, int v, int v1, long v2, k k0) {
        A.checkNotNullParameter(c0, "fileSystem");
        A.checkNotNullParameter(file0, "directory");
        A.checkNotNullParameter(k0, "taskRunner");
        super();
        this.b = c0;
        this.c = file0;
        this.d = v;
        this.e = v1;
        this.f = v2;
        this.l = new LinkedHashMap(0, 0.75f, true);
        this.u = k0.newQueue();
        this.v = new l(this, j0.r(new StringBuilder(), Zd.c.okHttpName, " Cache"));
        if(v2 <= 0L) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if(v1 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.g = new File(file0, n.JOURNAL_FILE);
        this.h = new File(file0, n.JOURNAL_FILE_TEMP);
        this.i = new File(file0, n.JOURNAL_FILE_BACKUP);
    }

    public final void a() {
        __monitor_enter(this);
        try {
            if(this.q) {
                throw new IllegalStateException("cache is closed");
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public static final boolean access$getCivilizedFileSystem$p(n n0) {
        return n0.o;
    }

    public static final boolean access$getInitialized$p(n n0) {
        return n0.p;
    }

    public static final boolean access$journalRebuildRequired(n n0) {
        return n0.b();
    }

    public static final void access$setHasJournalErrors$p(n n0, boolean z) {
        n0.n = z;
    }

    public static final void access$setJournalWriter$p(n n0, m m0) {
        n0.k = m0;
    }

    public static final void access$setMostRecentRebuildFailed$p(n n0, boolean z) {
        n0.s = z;
    }

    public static final void access$setMostRecentTrimFailed$p(n n0, boolean z) {
        n0.r = z;
    }

    public static final void access$setRedundantOpCount$p(n n0, int v) {
        n0.m = v;
    }

    public final boolean b() {
        return this.m >= 2000 && this.m >= this.l.size();
    }

    public final void c() {
        c c0 = this.b;
        ((a)c0).delete(this.h);
        Iterator iterator0 = this.l.values().iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            A.checkNotNullExpressionValue(object0, "i.next()");
            j j0 = (j)object0;
            int v = this.e;
            int v1 = 0;
            if(j0.getCurrentEditor$okhttp() == null) {
                while(v1 < v) {
                    this.j += j0.getLengths$okhttp()[v1];
                    ++v1;
                }
            }
            else {
                j0.setCurrentEditor$okhttp(null);
                while(v1 < v) {
                    ((a)c0).delete(((File)j0.getCleanFiles$okhttp().get(v1)));
                    ((a)c0).delete(((File)j0.getDirtyFiles$okhttp().get(v1)));
                    ++v1;
                }
                iterator0.remove();
            }
        }
    }

    @Override
    public void close() {
        __monitor_enter(this);
        try {
            if(this.p && !this.q) {
                Collection collection0 = this.l.values();
                A.checkNotNullExpressionValue(collection0, "lruEntries.values");
                j[] arr_j = (j[])collection0.toArray(new j[0]);
                for(int v = 0; v < arr_j.length; ++v) {
                    j j0 = arr_j[v];
                    if(j0.getCurrentEditor$okhttp() != null) {
                        DiskLruCache.Editor diskLruCache$Editor0 = j0.getCurrentEditor$okhttp();
                        if(diskLruCache$Editor0 != null) {
                            diskLruCache$Editor0.detach$okhttp();
                        }
                    }
                }
                this.trimToSize();
                m m0 = this.k;
                A.checkNotNull(m0);
                m0.close();
                this.k = null;
                this.q = true;
                goto label_20;
            }
            goto label_22;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_20:
        __monitor_exit(this);
        return;
        try {
        label_22:
            this.q = true;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void completeEdit$okhttp(DiskLruCache.Editor diskLruCache$Editor0, boolean z) {
        j j0;
        __monitor_enter(this);
        try {
            A.checkNotNullParameter(diskLruCache$Editor0, "editor");
            j0 = diskLruCache$Editor0.getEntry$okhttp();
            if(!A.areEqual(j0.getCurrentEditor$okhttp(), diskLruCache$Editor0)) {
                throw new IllegalStateException("Check failed.");
            }
            if(z && !j0.getReadable$okhttp()) {
                int v1 = this.e;
                int v2 = 0;
                while(true) {
                    if(v2 >= v1) {
                        break;
                    }
                    boolean[] arr_z = diskLruCache$Editor0.getWritten$okhttp();
                    A.checkNotNull(arr_z);
                    if(!arr_z[v2]) {
                        diskLruCache$Editor0.abort();
                        throw new IllegalStateException("Newly created entry didn\'t create value for index " + v2);
                    }
                    File file0 = (File)j0.getDirtyFiles$okhttp().get(v2);
                    if(((a)this.b).exists(file0)) {
                        ++v2;
                        continue;
                    }
                    diskLruCache$Editor0.abort();
                    goto label_20;
                }
            }
            goto label_22;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_20:
        __monitor_exit(this);
        return;
        try {
        label_22:
            int v3 = this.e;
            for(int v = 0; v < v3; ++v) {
                File file1 = (File)j0.getDirtyFiles$okhttp().get(v);
                if(!z || j0.getZombie$okhttp()) {
                    ((a)this.b).delete(file1);
                }
                else if(((a)this.b).exists(file1)) {
                    File file2 = (File)j0.getCleanFiles$okhttp().get(v);
                    ((a)this.b).rename(file1, file2);
                    long v4 = j0.getLengths$okhttp()[v];
                    long v5 = ((a)this.b).size(file2);
                    j0.getLengths$okhttp()[v] = v5;
                    this.j = this.j - v4 + v5;
                }
            }
            j0.setCurrentEditor$okhttp(null);
            if(!j0.getZombie$okhttp()) {
                ++this.m;
                m m0 = this.k;
                A.checkNotNull(m0);
                if(j0.getReadable$okhttp() || z) {
                    j0.setReadable$okhttp(true);
                    m0.writeUtf8(n.CLEAN).writeByte(0x20);
                    m0.writeUtf8(j0.getKey$okhttp());
                    j0.writeLengths$okhttp(m0);
                    m0.writeByte(10);
                    if(z) {
                        long v6 = this.t;
                        this.t = v6 + 1L;
                        j0.setSequenceNumber$okhttp(v6);
                    }
                }
                else {
                    this.l.remove(j0.getKey$okhttp());
                    m0.writeUtf8(n.REMOVE).writeByte(0x20);
                    m0.writeUtf8(j0.getKey$okhttp());
                    m0.writeByte(10);
                }
                m0.flush();
                if(this.j > this.f || this.b()) {
                    f.schedule$default(this.u, this.v, 0L, 2, null);
                }
                goto label_60;
            }
            goto label_62;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_60:
        __monitor_exit(this);
        return;
        try {
        label_62:
            this.removeEntry$okhttp(j0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void d() {
        File file0 = this.g;
        c c0 = this.b;
        okio.n n0 = N.buffer(((a)c0).source(file0));
        try {
            String s = n0.readUtf8LineStrict();
            String s1 = n0.readUtf8LineStrict();
            String s2 = n0.readUtf8LineStrict();
            String s3 = n0.readUtf8LineStrict();
            String s4 = n0.readUtf8LineStrict();
            if(!A.areEqual(n.MAGIC, s) || !A.areEqual(n.VERSION_1, s1) || !A.areEqual(String.valueOf(this.d), s2) || !A.areEqual(String.valueOf(this.e), s3) || s4.length() > 0) {
                throw new IOException("unexpected journal header: [" + s + ", " + s1 + ", " + s3 + ", " + s4 + ']');
            }
            int v = 0;
            try {
                while(true) {
                    this.e(n0.readUtf8LineStrict());
                    ++v;
                }
            }
            catch(EOFException unused_ex) {
            }
            this.m = v - this.l.size();
            if(n0.exhausted()) {
                this.k = N.buffer(new o(((a)c0).appendingSink(file0), new DiskLruCache.newJournalWriter.faultHidingSink.1(this)));
            }
            else {
                this.rebuildJournal$okhttp();
            }
        }
        catch(Throwable throwable0) {
            kotlin.io.c.closeFinally(n0, throwable0);
            throw throwable0;
        }
        kotlin.io.c.closeFinally(n0, null);
    }

    public final void delete() {
        this.close();
        ((a)this.b).deleteContents(this.c);
    }

    public final void e(String s) {
        String s1;
        int v = T.indexOf$default(s, ' ', 0, false, 6, null);
        if(v == -1) {
            throw new IOException("unexpected journal line: " + s);
        }
        int v1 = T.indexOf$default(s, ' ', v + 1, false, 4, null);
        LinkedHashMap linkedHashMap0 = this.l;
        if(v1 == -1) {
            s1 = s.substring(v + 1);
            A.checkNotNullExpressionValue(s1, "this as java.lang.String).substring(startIndex)");
            if(v == n.REMOVE.length() && kotlin.text.N.startsWith$default(s, n.REMOVE, false, 2, null)) {
                linkedHashMap0.remove(s1);
                return;
            }
        }
        else {
            s1 = s.substring(v + 1, v1);
            A.checkNotNullExpressionValue(s1, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        j j0 = (j)linkedHashMap0.get(s1);
        if(j0 == null) {
            j0 = new j(this, s1);
            linkedHashMap0.put(s1, j0);
        }
        if(v1 != -1 && (v == n.CLEAN.length() && kotlin.text.N.startsWith$default(s, n.CLEAN, false, 2, null))) {
            String s2 = s.substring(v1 + 1);
            A.checkNotNullExpressionValue(s2, "this as java.lang.String).substring(startIndex)");
            List list0 = T.split$default(s2, new char[]{' '}, false, 0, 6, null);
            j0.setReadable$okhttp(true);
            j0.setCurrentEditor$okhttp(null);
            j0.setLengths$okhttp(list0);
            return;
        }
        if(v1 == -1 && (v == n.DIRTY.length() && kotlin.text.N.startsWith$default(s, n.DIRTY, false, 2, null))) {
            j0.setCurrentEditor$okhttp(new DiskLruCache.Editor(this, j0));
            return;
        }
        if(v1 != -1 || (v != n.READ.length() || !kotlin.text.N.startsWith$default(s, n.READ, false, 2, null))) {
            throw new IOException("unexpected journal line: " + s);
        }
    }

    public final DiskLruCache.Editor edit(String s) {
        A.checkNotNullParameter(s, "key");
        return n.edit$default(this, s, 0L, 2, null);
    }

    public final DiskLruCache.Editor edit(String s, long v) {
        DiskLruCache.Editor diskLruCache$Editor1;
        DiskLruCache.Editor diskLruCache$Editor0;
        j j0;
        __monitor_enter(this);
        try {
            A.checkNotNullParameter(s, "key");
            this.initialize();
            this.a();
            n.f(s);
            j0 = (j)this.l.get(s);
            if(Long.compare(v, n.ANY_SEQUENCE_NUMBER) != 0 && (j0 == null || j0.getSequenceNumber$okhttp() != v)) {
                goto label_7;
            }
            goto label_9;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_7:
        __monitor_exit(this);
        return null;
    label_9:
        if(j0 == null) {
            diskLruCache$Editor0 = null;
        }
        else {
            try {
                diskLruCache$Editor0 = j0.getCurrentEditor$okhttp();
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        }
        if(diskLruCache$Editor0 != null) {
            __monitor_exit(this);
            return null;
        }
        try {
            if(j0 == null || j0.getLockingSourceCount$okhttp() == 0) {
                if(!this.r && !this.s) {
                    m m0 = this.k;
                    A.checkNotNull(m0);
                    m0.writeUtf8(n.DIRTY).writeByte(0x20).writeUtf8(s).writeByte(10);
                    m0.flush();
                    if(!this.n) {
                        if(j0 == null) {
                            j0 = new j(this, s);
                            this.l.put(s, j0);
                        }
                        diskLruCache$Editor1 = new DiskLruCache.Editor(this, j0);
                        j0.setCurrentEditor$okhttp(diskLruCache$Editor1);
                        goto label_28;
                    }
                    goto label_30;
                }
                goto label_32;
            }
            goto label_39;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_28:
        __monitor_exit(this);
        return diskLruCache$Editor1;
    label_30:
        __monitor_exit(this);
        return null;
        try {
        label_32:
            f.schedule$default(this.u, this.v, 0L, 2, null);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return null;
    label_39:
        __monitor_exit(this);
        return null;
    }

    public static DiskLruCache.Editor edit$default(n n0, String s, long v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = n.ANY_SEQUENCE_NUMBER;
        }
        return n0.edit(s, v);
    }

    public final void evictAll() {
        __monitor_enter(this);
        try {
            this.initialize();
            Collection collection0 = this.l.values();
            A.checkNotNullExpressionValue(collection0, "lruEntries.values");
            j[] arr_j = (j[])collection0.toArray(new j[0]);
            for(int v = 0; v < arr_j.length; ++v) {
                j j0 = arr_j[v];
                A.checkNotNullExpressionValue(j0, "entry");
                this.removeEntry$okhttp(j0);
            }
            this.r = false;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public static void f(String s) {
        if(!n.LEGAL_KEY_PATTERN.matches(s)) {
            throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + s + '\"').toString());
        }
    }

    @Override
    public void flush() {
        __monitor_enter(this);
        try {
            if(this.p) {
                this.a();
                this.trimToSize();
                m m0 = this.k;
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

    public final okhttp3.internal.cache.k get(String s) {
        okhttp3.internal.cache.k k0;
        __monitor_enter(this);
        try {
            A.checkNotNullParameter(s, "key");
            this.initialize();
            this.a();
            n.f(s);
            j j0 = (j)this.l.get(s);
            if(j0 != null) {
                k0 = j0.snapshot$okhttp();
                if(k0 != null) {
                    ++this.m;
                    m m0 = this.k;
                    A.checkNotNull(m0);
                    m0.writeUtf8(n.READ).writeByte(0x20).writeUtf8(s).writeByte(10);
                    if(this.b()) {
                        f.schedule$default(this.u, this.v, 0L, 2, null);
                    }
                    goto label_19;
                }
                goto label_21;
            }
            goto label_23;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_19:
        __monitor_exit(this);
        return k0;
    label_21:
        __monitor_exit(this);
        return null;
    label_23:
        __monitor_exit(this);
        return null;
    }

    public final boolean getClosed$okhttp() {
        return this.q;
    }

    public final File getDirectory() {
        return this.c;
    }

    public final c getFileSystem$okhttp() {
        return this.b;
    }

    public final LinkedHashMap getLruEntries$okhttp() {
        return this.l;
    }

    public final long getMaxSize() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.f;
    }

    public final int getValueCount$okhttp() {
        return this.e;
    }

    public final void initialize() {
        __monitor_enter(this);
        try {
            if(Zd.c.assertionsEnabled && !Thread.holdsLock(this)) {
                throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        if(this.p) {
            __monitor_exit(this);
            return;
        }
        try {
            if(((a)this.b).exists(this.i)) {
                if(((a)this.b).exists(this.g)) {
                    ((a)this.b).delete(this.i);
                }
                else {
                    ((a)this.b).rename(this.i, this.g);
                }
            }
            this.o = Zd.c.isCivilized(this.b, this.i);
            if(((a)this.b).exists(this.g)) {
                try {
                    this.d();
                    this.c();
                    this.p = true;
                    goto label_32;
                }
                catch(IOException iOException0) {
                }
                s.Companion.get().log("DiskLruCache " + this.c + " is corrupt: " + iOException0.getMessage() + ", removing", 5, iOException0);
                goto label_19;
            }
            goto label_25;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        try {
        label_19:
            this.delete();
            goto label_24;
        }
        catch(Throwable throwable1) {
            try {
                this.q = false;
                throw throwable1;
            label_24:
                this.q = false;
            label_25:
                this.rebuildJournal$okhttp();
                this.p = true;
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        }
        __monitor_exit(this);
        return;
    label_32:
        __monitor_exit(this);
    }

    public final boolean isClosed() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.q;
    }

    public final void rebuildJournal$okhttp() {
        m m1;
        __monitor_enter(this);
        try {
            m m0 = this.k;
            if(m0 != null) {
                m0.close();
            }
            m1 = N.buffer(((a)this.b).sink(this.h));
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        try {
            m1.writeUtf8(n.MAGIC).writeByte(10);
            m1.writeUtf8(n.VERSION_1).writeByte(10);
            m1.writeDecimalLong(((long)this.d)).writeByte(10);
            m1.writeDecimalLong(((long)this.e)).writeByte(10);
            m1.writeByte(10);
            Iterator iterator0 = this.l.values().iterator();
            while(true) {
                if(!iterator0.hasNext()) {
                    goto label_29;
                }
                Object object0 = iterator0.next();
                j j0 = (j)object0;
                if(j0.getCurrentEditor$okhttp() == null) {
                    m1.writeUtf8(n.CLEAN).writeByte(0x20);
                    m1.writeUtf8(j0.getKey$okhttp());
                    j0.writeLengths$okhttp(m1);
                }
                else {
                    m1.writeUtf8(n.DIRTY).writeByte(0x20);
                    m1.writeUtf8(j0.getKey$okhttp());
                }
                m1.writeByte(10);
            }
        }
        catch(Throwable throwable1) {
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable2) {
            try {
                kotlin.io.c.closeFinally(m1, throwable1);
                throw throwable2;
            label_29:
                kotlin.io.c.closeFinally(m1, null);
                if(((a)this.b).exists(this.g)) {
                    ((a)this.b).rename(this.g, this.i);
                }
                ((a)this.b).rename(this.h, this.g);
                ((a)this.b).delete(this.i);
                this.k = N.buffer(new o(((a)this.b).appendingSink(this.g), new DiskLruCache.newJournalWriter.faultHidingSink.1(this)));
                this.n = false;
                this.s = false;
                goto label_41;
            }
            catch(Throwable throwable0) {
            }
        }
        __monitor_exit(this);
        throw throwable0;
    label_41:
        __monitor_exit(this);
    }

    public final boolean remove(String s) {
        boolean z;
        __monitor_enter(this);
        try {
            A.checkNotNullParameter(s, "key");
            this.initialize();
            this.a();
            n.f(s);
            j j0 = (j)this.l.get(s);
            if(j0 != null) {
                z = this.removeEntry$okhttp(j0);
                if(z && this.j <= this.f) {
                    this.r = false;
                }
                goto label_14;
            }
            goto label_16;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_14:
        __monitor_exit(this);
        return z;
    label_16:
        __monitor_exit(this);
        return false;
    }

    public final boolean removeEntry$okhttp(j j0) {
        A.checkNotNullParameter(j0, "entry");
        if(!this.o) {
            if(j0.getLockingSourceCount$okhttp() > 0) {
                m m0 = this.k;
                if(m0 != null) {
                    m0.writeUtf8(n.DIRTY);
                    m0.writeByte(0x20);
                    m0.writeUtf8(j0.getKey$okhttp());
                    m0.writeByte(10);
                    m0.flush();
                }
            }
            if(j0.getLockingSourceCount$okhttp() > 0 || j0.getCurrentEditor$okhttp() != null) {
                j0.setZombie$okhttp(true);
                return true;
            }
        }
        DiskLruCache.Editor diskLruCache$Editor0 = j0.getCurrentEditor$okhttp();
        if(diskLruCache$Editor0 != null) {
            diskLruCache$Editor0.detach$okhttp();
        }
        for(int v = 0; v < this.e; ++v) {
            File file0 = (File)j0.getCleanFiles$okhttp().get(v);
            ((a)this.b).delete(file0);
            this.j -= j0.getLengths$okhttp()[v];
            j0.getLengths$okhttp()[v] = 0L;
        }
        ++this.m;
        m m1 = this.k;
        if(m1 != null) {
            m1.writeUtf8(n.REMOVE);
            m1.writeByte(0x20);
            m1.writeUtf8(j0.getKey$okhttp());
            m1.writeByte(10);
        }
        this.l.remove(j0.getKey$okhttp());
        if(this.b()) {
            f.schedule$default(this.u, this.v, 0L, 2, null);
        }
        return true;
    }

    public final void setClosed$okhttp(boolean z) {
        this.q = z;
    }

    public final void setMaxSize(long v) {
        __monitor_enter(this);
        try {
            this.f = v;
            if(this.p) {
                f.schedule$default(this.u, this.v, 0L, 2, null);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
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
        return this.j;
    }

    public final Iterator snapshots() {
        Iterator iterator0;
        __monitor_enter(this);
        try {
            this.initialize();
            iterator0 = new okhttp3.internal.cache.m(this);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return iterator0;
    }

    public final void trimToSize() {
        while(this.j > this.f) {
            Iterator iterator0 = this.l.values().iterator();
        label_2:
            if(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                j j0 = (j)object0;
                if(!j0.getZombie$okhttp()) {
                    A.checkNotNullExpressionValue(j0, "toEvict");
                    this.removeEntry$okhttp(j0);
                    continue;
                }
                goto label_2;
            }
            return;
        }
        this.r = false;
    }
}

