package coil.disk;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.V;
import okio.m;

public final class g {
    public final String a;
    public final long[] b;
    public final ArrayList c;
    public final ArrayList d;
    public boolean e;
    public boolean f;
    public f g;
    public int h;
    public final j i;

    public g(j j0, String s) {
        this.i = j0;
        super();
        this.a = s;
        this.b = new long[j.access$getValueCount$p(j0)];
        this.c = new ArrayList(j.access$getValueCount$p(j0));
        this.d = new ArrayList(j.access$getValueCount$p(j0));
        StringBuilder stringBuilder0 = new StringBuilder(s);
        stringBuilder0.append('.');
        int v = stringBuilder0.length();
        int v1 = j.access$getValueCount$p(j0);
        for(int v2 = 0; v2 < v1; ++v2) {
            stringBuilder0.append(v2);
            V v3 = j.access$getDirectory$p(this.i).resolve(stringBuilder0.toString());
            this.c.add(v3);
            stringBuilder0.append(".tmp");
            V v4 = j.access$getDirectory$p(this.i).resolve(stringBuilder0.toString());
            this.d.add(v4);
            stringBuilder0.setLength(v);
        }
    }

    public final ArrayList getCleanFiles() {
        return this.c;
    }

    public final f getCurrentEditor() {
        return this.g;
    }

    public final ArrayList getDirtyFiles() {
        return this.d;
    }

    public final String getKey() {
        return this.a;
    }

    public final long[] getLengths() {
        return this.b;
    }

    public final int getLockingSnapshotCount() {
        return this.h;
    }

    public final boolean getReadable() {
        return this.e;
    }

    public final boolean getZombie() {
        return this.f;
    }

    public final void setCurrentEditor(f f0) {
        this.g = f0;
    }

    public final void setLengths(List list0) {
        if(list0.size() == j.access$getValueCount$p(this.i)) {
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

    public final void setLockingSnapshotCount(int v) {
        this.h = v;
    }

    public final void setReadable(boolean z) {
        this.e = z;
    }

    public final void setZombie(boolean z) {
        this.f = z;
    }

    public final h snapshot() {
        j j0;
        if(!this.e) {
            return null;
        }
        if(this.g == null && !this.f) {
            ArrayList arrayList0 = this.c;
            int v = arrayList0.size();
            for(int v1 = 0; true; ++v1) {
                j0 = this.i;
                if(v1 >= v) {
                    break;
                }
                if(!j.access$getFileSystem$p(j0).exists(((V)arrayList0.get(v1)))) {
                    try {
                        j.access$removeEntry(j0, this);
                    }
                    catch(IOException unused_ex) {
                    }
                    return null;
                }
            }
            ++this.h;
            return new h(j0, this);
        }
        return null;
    }

    public final void writeLengths(m m0) {
        long[] arr_v = this.b;
        for(int v = 0; v < arr_v.length; ++v) {
            long v1 = arr_v[v];
            m0.writeByte(0x20).writeDecimalLong(v1);
        }
    }
}

