package i4;

import android.net.Uri;
import j4.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

public final class v {
    public final HashMap a;
    public final ArrayList b;

    public v() {
        super();
        this.a = new HashMap();
        this.b = new ArrayList();
    }

    public final void a(String s, Serializable serializable0) {
        Object object0 = a.checkNotNull(s);
        Object object1 = a.checkNotNull(serializable0);
        this.a.put(object0, object1);
        this.b.remove(s);
    }

    public Map getEditedValues() {
        HashMap hashMap0 = new HashMap(this.a);
        for(Object object0: hashMap0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            Object object1 = map$Entry0.getValue();
            if(object1 instanceof byte[]) {
                map$Entry0.setValue(Arrays.copyOf(((byte[])object1), ((byte[])object1).length));
            }
        }
        return Collections.unmodifiableMap(hashMap0);
    }

    public List getRemovedValues() {
        return Collections.unmodifiableList(new ArrayList(this.b));
    }

    public v remove(String s) {
        this.b.add(s);
        this.a.remove(s);
        return this;
    }

    public v set(String s, long v) {
        this.a(s, v);
        return this;
    }

    public v set(String s, String s1) {
        this.a(s, s1);
        return this;
    }

    public v set(String s, byte[] arr_b) {
        this.a(s, ((Serializable)Arrays.copyOf(arr_b, arr_b.length)));
        return this;
    }

    public static v setContentLength(v v0, long v1) {
        return v0.set("exo_len", v1);
    }

    public static v setRedirectedUri(v v0, Uri uri0) {
        return uri0 == null ? v0.remove("exo_redir") : v0.set("exo_redir", uri0.toString());
    }
}

