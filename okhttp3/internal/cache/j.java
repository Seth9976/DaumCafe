package okhttp3.internal.cache;

import Zd.c;
import fe.a;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import okio.g0;
import okio.m;

public final class j {
    public final String a;
    public final long[] b;
    public final ArrayList c;
    public final ArrayList d;
    public boolean e;
    public boolean f;
    public DiskLruCache.Editor g;
    public int h;
    public long i;
    public final n j;

    public j(n n0, String s) {
        A.checkNotNullParameter(s, "key");
        this.j = n0;
        super();
        this.a = s;
        this.b = new long[n0.getValueCount$okhttp()];
        this.c = new ArrayList();
        this.d = new ArrayList();
        StringBuilder stringBuilder0 = new StringBuilder(s);
        stringBuilder0.append('.');
        int v = stringBuilder0.length();
        int v1 = n0.getValueCount$okhttp();
        for(int v2 = 0; v2 < v1; ++v2) {
            stringBuilder0.append(v2);
            File file0 = new File(this.j.getDirectory(), stringBuilder0.toString());
            this.c.add(file0);
            stringBuilder0.append(".tmp");
            File file1 = new File(this.j.getDirectory(), stringBuilder0.toString());
            this.d.add(file1);
            stringBuilder0.setLength(v);
        }
    }

    public final List getCleanFiles$okhttp() {
        return this.c;
    }

    public final DiskLruCache.Editor getCurrentEditor$okhttp() {
        return this.g;
    }

    public final List getDirtyFiles$okhttp() {
        return this.d;
    }

    public final String getKey$okhttp() {
        return this.a;
    }

    public final long[] getLengths$okhttp() {
        return this.b;
    }

    public final int getLockingSourceCount$okhttp() {
        return this.h;
    }

    public final boolean getReadable$okhttp() {
        return this.e;
    }

    public final long getSequenceNumber$okhttp() {
        return this.i;
    }

    public final boolean getZombie$okhttp() {
        return this.f;
    }

    public final void setCurrentEditor$okhttp(DiskLruCache.Editor diskLruCache$Editor0) {
        this.g = diskLruCache$Editor0;
    }

    public final void setLengths$okhttp(List list0) {
        A.checkNotNullParameter(list0, "strings");
        if(list0.size() == this.j.getValueCount$okhttp()) {
            try {
                int v = list0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    this.b[v1] = Long.parseLong(((String)list0.get(v1)));
                }
                return;
            }
            catch(NumberFormatException unused_ex) {
                throw new IOException("unexpected journal line: " + list0);
            }
        }
        throw new IOException("unexpected journal line: " + list0);
    }

    public final void setLockingSourceCount$okhttp(int v) {
        this.h = v;
    }

    public final void setReadable$okhttp(boolean z) {
        this.e = z;
    }

    public final void setSequenceNumber$okhttp(long v) {
        this.i = v;
    }

    public final void setZombie$okhttp(boolean z) {
        this.f = z;
    }

    public final k snapshot$okhttp() {
        n n0 = this.j;
        if(c.assertionsEnabled && !Thread.holdsLock(n0)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + n0);
        }
        if(!this.e) {
            return null;
        }
        if(!n.access$getCivilizedFileSystem$p(n0) && (this.g != null || this.f)) {
            return null;
        }
        ArrayList arrayList0 = new ArrayList();
        long[] arr_v = (long[])this.b.clone();
        try {
            int v = n0.getValueCount$okhttp();
            for(int v1 = 0; v1 < v; ++v1) {
                g0 g00 = ((a)n0.getFileSystem$okhttp()).source(((File)this.c.get(v1)));
                if(!n.access$getCivilizedFileSystem$p(n0)) {
                    ++this.h;
                    g00 = new i(g00, n0, this);
                }
                arrayList0.add(g00);
            }
            return new k(this.j, this.a, this.i, arrayList0, arr_v);
        }
        catch(FileNotFoundException unused_ex) {
            for(Object object0: arrayList0) {
                c.closeQuietly(((g0)object0));
            }
            try {
                n0.removeEntry$okhttp(this);
            }
            catch(IOException unused_ex) {
            }
            return null;
        }
    }

    public final void writeLengths$okhttp(m m0) {
        A.checkNotNullParameter(m0, "writer");
        long[] arr_v = this.b;
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            m0.writeByte(0x20).writeDecimalLong(v1);
        }
    }
}

