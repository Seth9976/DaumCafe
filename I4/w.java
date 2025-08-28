package i4;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

public final class w implements u {
    public static final w EMPTY;
    public int a;
    public final Map b;

    static {
        w.EMPTY = new w(Collections.emptyMap());
    }

    public w() {
        this(Collections.emptyMap());
    }

    public w(Map map0) {
        super();
        this.b = Collections.unmodifiableMap(map0);
    }

    public static boolean a(Map map0, Map map1) {
        if(map0.size() != map1.size()) {
            return false;
        }
        for(Object object0: map0.entrySet()) {
            if(!Arrays.equals(((byte[])((Map.Entry)object0).getValue()), ((byte[])map1.get(((Map.Entry)object0).getKey())))) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    @Override  // i4.u
    public final boolean contains(String s) {
        return this.b.containsKey(s);
    }

    public w copyWithMutationsApplied(v v0) {
        byte[] arr_b;
        Map map0 = this.b;
        HashMap hashMap0 = new HashMap(map0);
        List list0 = v0.getRemovedValues();
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            hashMap0.remove(list0.get(v1));
        }
        Map map1 = v0.getEditedValues();
        for(Object object0: map1.keySet()) {
            Object object1 = map1.get(((String)object0));
            if(object1 instanceof Long) {
                arr_b = ByteBuffer.allocate(8).putLong(((long)(((Long)object1)))).array();
            }
            else if(object1 instanceof String) {
                arr_b = ((String)object1).getBytes(Charset.forName("UTF-8"));
            }
            else {
                if(!(object1 instanceof byte[])) {
                    throw new IllegalArgumentException();
                }
                arr_b = (byte[])object1;
            }
            hashMap0.put(((String)object0), arr_b);
        }
        return w.a(map0, hashMap0) ? this : new w(hashMap0);
    }

    public Set entrySet() {
        return this.b.entrySet();
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return w.class == class0 ? w.a(this.b, ((w)object0).b) : false;
        }
        return false;
    }

    // 去混淆评级： 低(20)
    @Override  // i4.u
    public final long get(String s, long v) {
        return this.b.containsKey(s) ? ByteBuffer.wrap(((byte[])this.b.get(s))).getLong() : v;
    }

    // 去混淆评级： 低(20)
    @Override  // i4.u
    public final String get(String s, String s1) {
        return this.b.containsKey(s) ? new String(((byte[])this.b.get(s)), Charset.forName("UTF-8")) : s1;
    }

    @Override  // i4.u
    public final byte[] get(String s, byte[] arr_b) {
        Map map0 = this.b;
        if(map0.containsKey(s)) {
            byte[] arr_b1 = (byte[])map0.get(s);
            return Arrays.copyOf(arr_b1, arr_b1.length);
        }
        return arr_b;
    }

    @Override
    public int hashCode() {
        if(this.a == 0) {
            int v = 0;
            for(Object object0: this.b.entrySet()) {
                int v1 = ((String)((Map.Entry)object0).getKey()).hashCode();
                v += Arrays.hashCode(((byte[])((Map.Entry)object0).getValue())) ^ v1;
            }
            this.a = v;
        }
        return this.a;
    }
}

