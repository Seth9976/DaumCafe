package i4;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import j4.Y;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Set;
import u3.a;

public final class t {
    public final HashMap a;
    public final SparseArray b;
    public final SparseBooleanArray c;
    public final SparseBooleanArray d;
    public final s e;
    public s f;

    public t(a a0) {
        this(a0, null, null, false, false);
    }

    public t(a a0, File file0, byte[] arr_b, boolean z, boolean z1) {
        super();
        j4.a.checkState(a0 != null || file0 != null);
        this.a = new HashMap();
        this.b = new SparseArray();
        this.c = new SparseBooleanArray();
        this.d = new SparseBooleanArray();
        r r0 = null;
        q q0 = a0 == null ? null : new q(a0);
        if(file0 != null) {
            r0 = new r(new File(file0, "cached_content_index.exi"), arr_b, z);
        }
        if(q0 != null && (r0 == null || !z1)) {
            this.e = q0;
            this.f = r0;
            return;
        }
        this.e = r0;
        this.f = q0;
    }

    public static w a(DataInputStream dataInputStream0) {
        int v = dataInputStream0.readInt();
        HashMap hashMap0 = new HashMap();
        for(int v1 = 0; v1 < v; ++v1) {
            String s = dataInputStream0.readUTF();
            int v2 = dataInputStream0.readInt();
            if(v2 < 0) {
                throw new IOException("Invalid value size: " + v2);
            }
            int v3 = Math.min(v2, 0xA00000);
            byte[] arr_b = Y.EMPTY_BYTE_ARRAY;
            for(int v4 = 0; v4 != v2; v4 = v5) {
                int v5 = v4 + v3;
                arr_b = Arrays.copyOf(arr_b, v5);
                dataInputStream0.readFully(arr_b, v4, v3);
                v3 = Math.min(v2 - v5, 0xA00000);
            }
            hashMap0.put(s, arr_b);
        }
        return new w(hashMap0);
    }

    public void applyContentMetadataMutations(String s, v v0) {
        p p0 = this.getOrAdd(s);
        if(p0.applyMetadataMutations(v0)) {
            this.e.onUpdate(p0);
        }
    }

    public int assignIdForKey(String s) {
        return this.getOrAdd(s).id;
    }

    public static void b(w w0, DataOutputStream dataOutputStream0) {
        Set set0 = w0.entrySet();
        dataOutputStream0.writeInt(set0.size());
        for(Object object0: set0) {
            dataOutputStream0.writeUTF(((String)((Map.Entry)object0).getKey()));
            byte[] arr_b = (byte[])((Map.Entry)object0).getValue();
            dataOutputStream0.writeInt(arr_b.length);
            dataOutputStream0.write(arr_b);
        }
    }

    public static void delete(a a0, long v) {
        q.delete(a0, v);
    }

    public p get(String s) {
        return (p)this.a.get(s);
    }

    public Collection getAll() {
        return this.a.values();
    }

    public u getContentMetadata(String s) {
        p p0 = this.get(s);
        return p0 == null ? w.EMPTY : p0.getMetadata();
    }

    public String getKeyForId(int v) {
        return (String)this.b.get(v);
    }

    public Set getKeys() {
        return this.a.keySet();
    }

    public p getOrAdd(String s) {
        HashMap hashMap0 = this.a;
        p p0 = (p)hashMap0.get(s);
        if(p0 == null) {
            SparseArray sparseArray0 = this.b;
            int v = sparseArray0.size();
            int v1 = 0;
            int v2 = v == 0 ? 0 : sparseArray0.keyAt(v - 1) + 1;
            if(v2 < 0) {
                while(v1 < v && v1 == sparseArray0.keyAt(v1)) {
                    ++v1;
                }
                v2 = v1;
            }
            p p1 = new p(v2, s);
            hashMap0.put(s, p1);
            sparseArray0.put(v2, s);
            this.d.put(v2, true);
            this.e.onUpdate(p1);
            return p1;
        }
        return p0;
    }

    public void initialize(long v) {
        s s0 = this.e;
        s0.initialize(v);
        s s1 = this.f;
        if(s1 != null) {
            s1.initialize(v);
        }
        boolean z = s0.exists();
        SparseArray sparseArray0 = this.b;
        HashMap hashMap0 = this.a;
        if(z || (this.f == null || !this.f.exists())) {
            s0.load(hashMap0, sparseArray0);
        }
        else {
            this.f.load(hashMap0, sparseArray0);
            s0.storeFully(hashMap0);
        }
        s s2 = this.f;
        if(s2 != null) {
            s2.delete();
            this.f = null;
        }
    }

    public static boolean isIndexFile(String s) {
        return s.startsWith("cached_content_index.exi");
    }

    public void maybeRemove(String s) {
        HashMap hashMap0 = this.a;
        p p0 = (p)hashMap0.get(s);
        if(p0 != null && p0.isEmpty() && !p0.isLocked()) {
            hashMap0.remove(s);
            int v = p0.id;
            SparseBooleanArray sparseBooleanArray0 = this.d;
            boolean z = sparseBooleanArray0.get(v);
            this.e.onRemove(p0, z);
            SparseArray sparseArray0 = this.b;
            if(z) {
                sparseArray0.remove(v);
                sparseBooleanArray0.delete(v);
                return;
            }
            sparseArray0.put(v, null);
            this.c.put(v, true);
        }
    }

    public void removeEmpty() {
        int v = this.a.size();
        String[] arr_s = new String[v];
        this.a.keySet().toArray(arr_s);
        for(int v1 = 0; v1 < v; ++v1) {
            this.maybeRemove(arr_s[v1]);
        }
    }

    public void store() {
        this.e.storeIncremental(this.a);
        SparseBooleanArray sparseBooleanArray0 = this.c;
        int v = sparseBooleanArray0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = sparseBooleanArray0.keyAt(v1);
            this.b.remove(v2);
        }
        sparseBooleanArray0.clear();
        this.d.clear();
    }
}

