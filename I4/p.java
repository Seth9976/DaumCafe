package i4;

import androidx.compose.animation.j0;
import j4.a;
import java.io.File;
import java.util.TreeSet;

public final class p {
    public final TreeSet a;
    public w b;
    public boolean c;
    public final int id;
    public final String key;

    public p(int v, String s) {
        this(v, s, w.EMPTY);
    }

    public p(int v, String s, w w0) {
        super();
        this.id = v;
        this.key = s;
        this.b = w0;
        this.a = new TreeSet();
    }

    public void addSpan(A a0) {
        this.a.add(a0);
    }

    public boolean applyMetadataMutations(v v0) {
        w w0 = this.b;
        w w1 = w0.copyWithMutationsApplied(v0);
        this.b = w1;
        return !w1.equals(w0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return p.class == class0 && (this.id == ((p)object0).id && this.key.equals(((p)object0).key) && this.a.equals(((p)object0).a) && this.b.equals(((p)object0).b));
        }
        return false;
    }

    public long getCachedBytesLength(long v, long v1) {
        boolean z = true;
        a.checkArgument(Long.compare(v, 0L) >= 0);
        if(v1 < 0L) {
            z = false;
        }
        a.checkArgument(z);
        A a0 = this.getSpan(v);
        long v2 = 0x7FFFFFFFFFFFFFFFL;
        if(a0.isHoleSpan()) {
            if(!a0.isOpenEnded()) {
                v2 = a0.length;
            }
            return -Math.min(v2, v1);
        }
        long v3 = v + v1;
        if(v3 >= 0L) {
            v2 = v3;
        }
        long v4 = a0.position + a0.length;
        if(v4 < v2) {
            for(Object object0: this.a.tailSet(a0, false)) {
                long v5 = ((A)object0).position;
                if(v5 > v4) {
                    break;
                }
                v4 = Math.max(v4, v5 + ((A)object0).length);
                if(v4 >= v2) {
                    break;
                }
            }
        }
        return Math.min(v4 - v, v1);
    }

    public w getMetadata() {
        return this.b;
    }

    public A getSpan(long v) {
        A a0 = A.createLookup(this.key, v);
        TreeSet treeSet0 = this.a;
        A a1 = (A)treeSet0.floor(a0);
        if(a1 != null && a1.position + a1.length > v) {
            return a1;
        }
        A a2 = (A)treeSet0.ceiling(a0);
        return a2 == null ? A.createOpenHole(this.key, v) : A.createClosedHole(this.key, v, a2.position - v);
    }

    public TreeSet getSpans() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.b.hashCode() + j0.e(this.id * 0x1F, 0x1F, this.key);
    }

    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    public boolean isLocked() {
        return this.c;
    }

    public boolean removeSpan(l l0) {
        if(this.a.remove(l0)) {
            l0.file.delete();
            return true;
        }
        return false;
    }

    public A setLastTouchTimestamp(A a0, long v, boolean z) {
        TreeSet treeSet0 = this.a;
        a.checkState(treeSet0.remove(a0));
        File file0 = a0.file;
        if(z) {
            File file1 = A.getCacheFile(file0.getParentFile(), this.id, a0.position, v);
            if(file0.renameTo(file1)) {
                file0 = file1;
            }
            else {
                j4.v.w("CachedContent", "Failed to rename " + file0 + " to " + file1);
            }
        }
        A a1 = a0.copyWithFileAndLastTouchTimestamp(file0, v);
        treeSet0.add(a1);
        return a1;
    }

    public void setLocked(boolean z) {
        this.c = z;
    }
}

