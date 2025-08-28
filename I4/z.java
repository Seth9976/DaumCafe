package i4;

import B.e;
import android.os.ConditionVariable;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.upstream.cache.Cache.CacheException;
import j4.Y;
import j4.v;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;
import u3.a;

public final class z implements b {
    public final File a;
    public final h b;
    public final t c;
    public final j d;
    public final HashMap e;
    public final Random f;
    public final boolean g;
    public long h;
    public long i;
    public boolean j;
    public Cache.CacheException k;
    public static final HashSet l;

    static {
        z.l = new HashSet();
    }

    @Deprecated
    public z(File file0, h h0) {
        this(file0, h0, null, false);
    }

    public z(File file0, h h0, a a0) {
        this(file0, h0, a0, null, false, false);
    }

    public z(File file0, h h0, a a0, byte[] arr_b, boolean z, boolean z1) {
        t t0 = new t(a0, file0, arr_b, z, z1);
        j j0 = a0 == null || z1 ? null : new j(a0);
        super();
        Class class0 = z.class;
        __monitor_enter(class0);
        try {
            File file1 = file0.getAbsoluteFile();
            boolean z2 = z.l.add(file1);
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        if(!z2) {
            throw new IllegalStateException("Another SimpleCache instance uses the folder: " + file0);
        }
        this.a = file0;
        this.b = h0;
        this.c = t0;
        this.d = j0;
        this.e = new HashMap();
        this.f = new Random();
        this.g = ((x)h0).requiresCacheSpanTouches();
        this.h = -1L;
        ConditionVariable conditionVariable0 = new ConditionVariable();
        new y(this, conditionVariable0).start();
        conditionVariable0.block();
    }

    @Deprecated
    public z(File file0, h h0, byte[] arr_b) {
        this(file0, h0, arr_b, arr_b != null);
    }

    @Deprecated
    public z(File file0, h h0, byte[] arr_b, boolean z) {
        this(file0, h0, null, arr_b, z, true);
    }

    public static void a(z z0) {
        t t0 = z0.c;
        File file0 = z0.a;
        if(!file0.exists() && !file0.mkdirs()) {
            v.e("SimpleCache", "Failed to create cache directory: " + file0);
            z0.k = new Cache.CacheException("Failed to create cache directory: " + file0);
            return;
        }
        File[] arr_file = file0.listFiles();
        if(arr_file == null) {
            v.e("SimpleCache", "Failed to list cache directory files: " + file0);
            z0.k = new Cache.CacheException("Failed to list cache directory files: " + file0);
            return;
        }
        long v = z.e(arr_file);
        z0.h = v;
        if(v == -1L) {
            try {
                z0.h = z.c(file0);
            }
            catch(IOException iOException0) {
                v.e("SimpleCache", "Failed to create cache UID: " + file0, iOException0);
                z0.k = new Cache.CacheException("Failed to create cache UID: " + file0, iOException0);
                return;
            }
        }
        try {
            t0.initialize(z0.h);
            j j0 = z0.d;
            if(j0 == null) {
                z0.d(file0, true, arr_file, null);
            }
            else {
                j0.initialize(z0.h);
                Map map0 = j0.getAll();
                z0.d(file0, true, arr_file, map0);
                j0.removeAll(map0.keySet());
            }
        }
        catch(IOException iOException1) {
            v.e("SimpleCache", "Failed to initialize cache indices: " + file0, iOException1);
            z0.k = new Cache.CacheException("Failed to initialize cache indices: " + file0, iOException1);
            return;
        }
        t0.removeEmpty();
        try {
            t0.store();
        }
        catch(IOException iOException2) {
            v.e("SimpleCache", "Storing index file failed", iOException2);
        }
    }

    @Override  // i4.b
    public NavigableSet addListener(String s, i4.a a0) {
        NavigableSet navigableSet0;
        __monitor_enter(this);
        try {
            j4.a.checkState(!this.j);
            ArrayList arrayList0 = (ArrayList)this.e.get(s);
            if(arrayList0 == null) {
                arrayList0 = new ArrayList();
                this.e.put(s, arrayList0);
            }
            arrayList0.add(a0);
            navigableSet0 = this.getCachedSpans(s);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return navigableSet0;
    }

    @Override  // i4.b
    public void applyContentMetadataMutations(String s, i4.v v0) {
        __monitor_enter(this);
        try {
            j4.a.checkState(!this.j);
            this.checkInitialization();
            this.c.applyContentMetadataMutations(s, v0);
            try {
                this.c.store();
            }
            catch(IOException iOException0) {
                throw new Cache.CacheException(iOException0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    public final void b(A a0) {
        this.c.getOrAdd(a0.key).addSpan(a0);
        this.i += a0.length;
        ArrayList arrayList0 = (ArrayList)this.e.get(a0.key);
        if(arrayList0 != null) {
            for(int v = arrayList0.size() - 1; v >= 0; --v) {
                ((x)(((i4.a)arrayList0.get(v)))).onSpanAdded(this, a0);
            }
        }
        ((x)this.b).onSpanAdded(this, a0);
    }

    public static long c(File file0) {
        long v = new SecureRandom().nextLong();
        long v1 = v == 0x8000000000000000L ? 0L : Math.abs(v);
        File file1 = new File(file0, Long.toString(v1, 16) + ".uid");
        if(!file1.createNewFile()) {
            throw new IOException("Failed to create UID file: " + file1);
        }
        return v1;
    }

    public void checkInitialization() {
        __monitor_enter(this);
        try {
            Cache.CacheException cache$CacheException0 = this.k;
            if(cache$CacheException0 != null) {
                throw cache$CacheException0;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // i4.b
    public void commitFile(File file0, long v) {
        __monitor_enter(this);
        try {
            boolean z = true;
            j4.a.checkState(!this.j);
            if(file0.exists()) {
                if(v != 0L) {
                    A a0 = (A)j4.a.checkNotNull(A.createCacheEntry(file0, v, this.c));
                    p p0 = (p)j4.a.checkNotNull(this.c.get(a0.key));
                    j4.a.checkState(p0.isLocked());
                    long v1 = u.getContentLength(p0.getMetadata());
                    if(v1 != -1L) {
                        if(a0.position + a0.length > v1) {
                            z = false;
                        }
                        j4.a.checkState(z);
                    }
                    if(this.d != null) {
                        String s = file0.getName();
                        try {
                            this.d.set(s, a0.length, a0.lastTouchTimestamp);
                        }
                        catch(IOException iOException0) {
                            throw new Cache.CacheException(iOException0);
                        }
                    }
                    this.b(a0);
                    try {
                        this.c.store();
                    }
                    catch(IOException iOException1) {
                        throw new Cache.CacheException(iOException1);
                    }
                    this.notifyAll();
                    goto label_25;
                }
                goto label_27;
            }
            goto label_34;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_25:
        __monitor_exit(this);
        return;
        try {
        label_27:
            file0.delete();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return;
    label_34:
        __monitor_exit(this);
    }

    public final void d(File file0, boolean z, File[] arr_file, Map map0) {
        long v2;
        long v1;
        if(arr_file != null && arr_file.length != 0) {
            for(int v = 0; v < arr_file.length; ++v) {
                File file1 = arr_file[v];
                String s = file1.getName();
                if(z && s.indexOf(46) == -1) {
                    this.d(file1, false, file1.listFiles(), map0);
                }
                else if(!z || !t.isIndexFile(s) && !s.endsWith(".uid")) {
                    i i0 = map0 == null ? null : ((i)map0.remove(s));
                    if(i0 == null) {
                        v2 = 0x8000000000000001L;
                        v1 = -1L;
                    }
                    else {
                        v1 = i0.length;
                        v2 = i0.lastTouchTimestamp;
                    }
                    A a0 = A.createCacheEntry(file1, v1, v2, this.c);
                    if(a0 == null) {
                        file1.delete();
                    }
                    else {
                        this.b(a0);
                    }
                }
            }
            return;
        }
        if(!z) {
            file0.delete();
        }
    }

    public static void delete(File file0, a a0) {
        if(!file0.exists()) {
            return;
        }
        File[] arr_file = file0.listFiles();
        if(arr_file == null) {
            file0.delete();
            return;
        }
        if(a0 != null) {
            long v = z.e(arr_file);
            if(v != -1L) {
                try {
                    j.delete(a0, v);
                }
                catch(DatabaseIOException unused_ex) {
                    v.w("SimpleCache", "Failed to delete file metadata: " + v);
                }
                try {
                    t.delete(a0, v);
                }
                catch(DatabaseIOException unused_ex) {
                    v.w("SimpleCache", "Failed to delete file metadata: " + v);
                }
            }
        }
        Y.recursiveDelete(file0);
    }

    public static long e(File[] arr_file) {
        for(int v = 0; v < arr_file.length; ++v) {
            File file0 = arr_file[v];
            String s = file0.getName();
            if(s.endsWith(".uid")) {
                try {
                    return Long.parseLong(s.substring(0, s.indexOf(46)), 16);
                }
                catch(NumberFormatException unused_ex) {
                    v.e("SimpleCache", "Malformed UID file: " + file0);
                    file0.delete();
                }
            }
        }
        return -1L;
    }

    public final void f(l l0) {
        t t0 = this.c;
        p p0 = t0.get(l0.key);
        if(p0 != null && p0.removeSpan(l0)) {
            this.i -= l0.length;
            j j0 = this.d;
            if(j0 != null) {
                String s = l0.file.getName();
                try {
                    j0.remove(s);
                }
                catch(IOException unused_ex) {
                    e.C("Failed to remove file index entry for: ", s, "SimpleCache");
                }
            }
            t0.maybeRemove(p0.key);
            ArrayList arrayList0 = (ArrayList)this.e.get(l0.key);
            if(arrayList0 != null) {
                for(int v = arrayList0.size() - 1; v >= 0; --v) {
                    ((x)(((i4.a)arrayList0.get(v)))).onSpanRemoved(this, l0);
                }
            }
            ((x)this.b).onSpanRemoved(this, l0);
        }
    }

    public final void g() {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.c.getAll()) {
            for(Object object1: ((p)object0).getSpans()) {
                l l0 = (l)object1;
                if(l0.file.length() != l0.length) {
                    arrayList0.add(l0);
                }
            }
        }
        for(int v = 0; v < arrayList0.size(); ++v) {
            this.f(((l)arrayList0.get(v)));
        }
    }

    @Override  // i4.b
    public long getCacheSpace() {
        __monitor_enter(this);
        try {
            j4.a.checkState(!this.j);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return this.i;
    }

    @Override  // i4.b
    public long getCachedLength(String s, long v, long v1) {
        long v2;
        __monitor_enter(this);
        try {
            j4.a.checkState(!this.j);
            p p0 = this.c.get(s);
            v2 = p0 == null ? -v1 : p0.getCachedBytesLength(v, v1);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return v2;
    }

    @Override  // i4.b
    public NavigableSet getCachedSpans(String s) {
        NavigableSet navigableSet0;
        __monitor_enter(this);
        try {
            j4.a.checkState(!this.j);
            p p0 = this.c.get(s);
            navigableSet0 = p0 == null || p0.isEmpty() ? new TreeSet() : new TreeSet(p0.getSpans());
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return navigableSet0;
    }

    @Override  // i4.b
    public u getContentMetadata(String s) {
        u u0;
        __monitor_enter(this);
        try {
            j4.a.checkState(!this.j);
            u0 = this.c.getContentMetadata(s);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return u0;
    }

    @Override  // i4.b
    public Set getKeys() {
        Set set0;
        __monitor_enter(this);
        try {
            j4.a.checkState(!this.j);
            set0 = new HashSet(this.c.getKeys());
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return set0;
    }

    @Override  // i4.b
    public long getUid() {
        __monitor_enter(this);
        __monitor_exit(this);
        return this.h;
    }

    public final A h(String s, A a0) {
        boolean z;
        if(!this.g) {
            return a0;
        }
        String s1 = ((File)j4.a.checkNotNull(a0.file)).getName();
        long v = a0.length;
        long v1 = System.currentTimeMillis();
        j j0 = this.d;
        if(j0 == null) {
            z = true;
        }
        else {
            try {
                j0.set(s1, v, v1);
            }
            catch(IOException unused_ex) {
                v.w("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z = false;
        }
        A a1 = this.c.get(s).setLastTouchTimestamp(a0, v1, z);
        ArrayList arrayList0 = (ArrayList)this.e.get(a0.key);
        if(arrayList0 != null) {
            for(int v2 = arrayList0.size() - 1; v2 >= 0; --v2) {
                ((x)(((i4.a)arrayList0.get(v2)))).onSpanTouched(this, a0, a1);
            }
        }
        ((x)this.b).onSpanTouched(this, a0, a1);
        return a1;
    }

    public static void i(File file0) {
        Class class0 = z.class;
        __monitor_enter(class0);
        try {
            File file1 = file0.getAbsoluteFile();
            z.l.remove(file1);
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
    }

    public static boolean isCacheFolderLocked(File file0) {
        boolean z;
        Class class0 = z.class;
        __monitor_enter(class0);
        try {
            File file1 = file0.getAbsoluteFile();
            z = z.l.contains(file1);
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return z;
    }

    @Override  // i4.b
    public boolean isCached(String s, long v, long v1) {
        boolean z;
        __monitor_enter(this);
        try {
            z = true;
            j4.a.checkState(!this.j);
            p p0 = this.c.get(s);
            if(p0 == null || p0.getCachedBytesLength(v, v1) < v1) {
                goto label_9;
            }
            goto label_10;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_9:
        z = false;
    label_10:
        __monitor_exit(this);
        return z;
    }

    @Override  // i4.b
    public void release() {
        __monitor_enter(this);
        try {
            if(!this.j) {
                this.e.clear();
                this.g();
                try {
                    try {
                        this.c.store();
                    }
                    catch(IOException iOException0) {
                        v.e("SimpleCache", "Storing index file failed", iOException0);
                    }
                }
                catch(Throwable throwable1) {
                    z.i(this.a);
                    this.j = true;
                    throw throwable1;
                }
                z.i(this.a);
                this.j = true;
                goto label_19;
            }
            goto label_21;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_19:
        __monitor_exit(this);
        return;
    label_21:
        __monitor_exit(this);
    }

    @Override  // i4.b
    public void releaseHoleSpan(l l0) {
        __monitor_enter(this);
        try {
            j4.a.checkState(!this.j);
            p p0 = this.c.get(l0.key);
            j4.a.checkNotNull(p0);
            j4.a.checkState(p0.isLocked());
            p0.setLocked(false);
            this.c.maybeRemove(p0.key);
            this.notifyAll();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // i4.b
    public void removeListener(String s, i4.a a0) {
        __monitor_enter(this);
        try {
            if(!this.j) {
                ArrayList arrayList0 = (ArrayList)this.e.get(s);
                if(arrayList0 != null) {
                    arrayList0.remove(a0);
                    if(arrayList0.isEmpty()) {
                        this.e.remove(s);
                    }
                }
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

    @Override  // i4.b
    public void removeSpan(l l0) {
        __monitor_enter(this);
        try {
            j4.a.checkState(!this.j);
            this.f(l0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
    }

    @Override  // i4.b
    public File startFile(String s, long v, long v1) {
        File file1;
        __monitor_enter(this);
        try {
            j4.a.checkState(!this.j);
            this.checkInitialization();
            p p0 = this.c.get(s);
            j4.a.checkNotNull(p0);
            j4.a.checkState(p0.isLocked());
            if(!this.a.exists()) {
                this.a.mkdirs();
                this.g();
            }
            ((x)this.b).onStartFile(this, s, v, v1);
            String s1 = Integer.toString(this.f.nextInt(10));
            File file0 = new File(this.a, s1);
            if(!file0.exists()) {
                file0.mkdir();
            }
            file1 = A.getCacheFile(file0, p0.id, v, System.currentTimeMillis());
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return file1;
    }

    @Override  // i4.b
    public l startReadWrite(String s, long v) {
        __monitor_enter(this);
        try {
            j4.a.checkState(!this.j);
            this.checkInitialization();
            l l0;
            while((l0 = this.startReadWriteNonBlocking(s, v)) == null) {
                this.wait();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return l0;
    }

    @Override  // i4.b
    public l startReadWriteNonBlocking(String s, long v) {
        l l1;
        l l0;
        A a0;
        __monitor_enter(this);
        try {
            j4.a.checkState(!this.j);
            this.checkInitialization();
            p p0 = this.c.get(s);
            if(p0 == null) {
                l0 = A.createOpenHole(s, v);
            }
            else {
                while(true) {
                    a0 = p0.getSpan(v);
                    if(!a0.isCached || a0.file.length() == a0.length) {
                        break;
                    }
                    this.g();
                }
                l0 = a0;
            }
            if(l0.isCached) {
                l1 = this.h(s, ((A)l0));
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
        return l1;
        try {
        label_16:
            p p1 = this.c.getOrAdd(s);
            if(!p1.isLocked()) {
                p1.setLocked(true);
                goto label_23;
            }
            goto label_25;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_23:
        __monitor_exit(this);
        return l0;
    label_25:
        __monitor_exit(this);
        return null;
    }
}

