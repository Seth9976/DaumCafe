package X5;

import V5.d;
import V5.e;
import V5.g;
import V5.h;
import android.util.Base64;
import android.util.JsonWriter;
import com.google.firebase.encoders.EncodingException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;

public final class f implements V5.f, h {
    public f a;
    public boolean b;
    public final JsonWriter c;
    public final HashMap d;
    public final HashMap e;
    public final e f;
    public final boolean g;

    public f(f f0) {
        super();
        this.a = null;
        this.b = true;
        this.c = f0.c;
        this.d = f0.d;
        this.e = f0.e;
        this.f = f0.f;
        this.g = f0.g;
    }

    public f(Writer writer0, HashMap hashMap0, HashMap hashMap1, e e0, boolean z) {
        super();
        this.a = null;
        this.b = true;
        this.c = new JsonWriter(writer0);
        this.d = hashMap0;
        this.e = hashMap1;
        this.f = e0;
        this.g = z;
    }

    public final f a(Object object0, boolean z) {
        if(z && (object0 == null || object0.getClass().isArray() || object0 instanceof Collection || object0 instanceof Date || object0 instanceof Enum || object0 instanceof Number)) {
            throw new EncodingException((object0 == null ? null : object0.getClass()) + " cannot be encoded inline");
        }
        int v = 0;
        JsonWriter jsonWriter0 = this.c;
        if(object0 == null) {
            jsonWriter0.nullValue();
            return this;
        }
        if(object0 instanceof Number) {
            jsonWriter0.value(((Number)object0));
            return this;
        }
        if(object0.getClass().isArray()) {
            if(object0 instanceof byte[]) {
                return this.add(((byte[])object0));
            }
            jsonWriter0.beginArray();
            if(object0 instanceof int[]) {
                while(v < ((int[])object0).length) {
                    jsonWriter0.value(((long)((int[])object0)[v]));
                    ++v;
                }
            }
            else if(object0 instanceof long[]) {
                while(v < ((long[])object0).length) {
                    this.add(((long[])object0)[v]);
                    ++v;
                }
            }
            else if(object0 instanceof double[]) {
                while(v < ((double[])object0).length) {
                    jsonWriter0.value(((double[])object0)[v]);
                    ++v;
                }
            }
            else if(object0 instanceof boolean[]) {
                while(v < ((boolean[])object0).length) {
                    jsonWriter0.value(((boolean[])object0)[v]);
                    ++v;
                }
            }
            else if(object0 instanceof Number[]) {
                for(int v1 = 0; v1 < ((Number[])object0).length; ++v1) {
                    this.a(((Number[])object0)[v1], false);
                }
            }
            else {
                for(int v2 = 0; v2 < ((Object[])object0).length; ++v2) {
                    this.a(((Object[])object0)[v2], false);
                }
            }
            jsonWriter0.endArray();
            return this;
        }
        if(object0 instanceof Collection) {
            jsonWriter0.beginArray();
            for(Object object1: ((Collection)object0)) {
                this.a(object1, false);
            }
            jsonWriter0.endArray();
            return this;
        }
        if(object0 instanceof Map) {
            jsonWriter0.beginObject();
            for(Object object2: ((Map)object0).entrySet()) {
                Map.Entry map$Entry0 = (Map.Entry)object2;
                Object object3 = map$Entry0.getKey();
                try {
                    this.add(((String)object3), map$Entry0.getValue());
                }
                catch(ClassCastException classCastException0) {
                    throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", object3, object3.getClass()), classCastException0);
                }
            }
            jsonWriter0.endObject();
            return this;
        }
        Class class0 = object0.getClass();
        e e0 = (e)this.d.get(class0);
        if(e0 != null) {
            if(!z) {
                jsonWriter0.beginObject();
            }
            e0.encode(object0, this);
            if(!z) {
                jsonWriter0.endObject();
            }
            return this;
        }
        Class class1 = object0.getClass();
        g g0 = (g)this.e.get(class1);
        if(g0 != null) {
            g0.encode(object0, this);
            return this;
        }
        if(object0 instanceof Enum) {
            if(object0 instanceof X5.g) {
                this.add(((X5.g)object0).getNumber());
                return this;
            }
            this.add(((Enum)object0).name());
            return this;
        }
        if(!z) {
            jsonWriter0.beginObject();
        }
        this.f.encode(object0, this);
        if(!z) {
            jsonWriter0.endObject();
        }
        return this;
    }

    @Override  // V5.f
    public V5.f add(d d0, double f) {
        return this.add(d0.getName(), f);
    }

    @Override  // V5.f
    public V5.f add(d d0, float f) {
        return this.add(d0.getName(), ((double)f));
    }

    @Override  // V5.f
    public V5.f add(d d0, int v) {
        return this.add(d0.getName(), v);
    }

    @Override  // V5.f
    public V5.f add(d d0, long v) {
        return this.add(d0.getName(), v);
    }

    @Override  // V5.f
    public V5.f add(d d0, Object object0) {
        return this.add(d0.getName(), object0);
    }

    @Override  // V5.f
    public V5.f add(d d0, boolean z) {
        return this.add(d0.getName(), z);
    }

    @Override  // V5.f
    public V5.f add(String s, double f) {
        return this.add(s, f);
    }

    @Override  // V5.f
    public V5.f add(String s, int v) {
        return this.add(s, v);
    }

    @Override  // V5.f
    public V5.f add(String s, long v) {
        return this.add(s, v);
    }

    @Override  // V5.f
    public V5.f add(String s, Object object0) {
        return this.add(s, object0);
    }

    @Override  // V5.f
    public V5.f add(String s, boolean z) {
        return this.add(s, z);
    }

    @Override  // V5.h
    public h add(double f) {
        return this.add(f);
    }

    @Override  // V5.h
    public h add(float f) {
        return this.add(f);
    }

    @Override  // V5.h
    public h add(int v) {
        return this.add(v);
    }

    @Override  // V5.h
    public h add(long v) {
        return this.add(v);
    }

    @Override  // V5.h
    public h add(String s) {
        return this.add(s);
    }

    @Override  // V5.h
    public h add(boolean z) {
        return this.add(z);
    }

    @Override  // V5.h
    public h add(byte[] arr_b) {
        return this.add(arr_b);
    }

    public f add(double f) {
        this.b();
        this.c.value(f);
        return this;
    }

    public f add(float f) {
        this.b();
        this.c.value(((double)f));
        return this;
    }

    public f add(int v) {
        this.b();
        this.c.value(((long)v));
        return this;
    }

    public f add(long v) {
        this.b();
        this.c.value(v);
        return this;
    }

    public f add(String s) {
        this.b();
        this.c.value(s);
        return this;
    }

    public f add(String s, double f) {
        this.b();
        this.c.name(s);
        return this.add(f);
    }

    public f add(String s, int v) {
        this.b();
        this.c.name(s);
        return this.add(v);
    }

    public f add(String s, long v) {
        this.b();
        this.c.name(s);
        return this.add(v);
    }

    public f add(String s, Object object0) {
        JsonWriter jsonWriter0 = this.c;
        if(this.g) {
            if(object0 == null) {
                return this;
            }
            this.b();
            jsonWriter0.name(s);
            return this.a(object0, false);
        }
        this.b();
        jsonWriter0.name(s);
        if(object0 == null) {
            jsonWriter0.nullValue();
            return this;
        }
        return this.a(object0, false);
    }

    public f add(String s, boolean z) {
        this.b();
        this.c.name(s);
        return this.add(z);
    }

    public f add(boolean z) {
        this.b();
        this.c.value(z);
        return this;
    }

    public f add(byte[] arr_b) {
        this.b();
        JsonWriter jsonWriter0 = this.c;
        if(arr_b == null) {
            jsonWriter0.nullValue();
            return this;
        }
        jsonWriter0.value(Base64.encodeToString(arr_b, 2));
        return this;
    }

    public final void b() {
        if(!this.b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        f f0 = this.a;
        if(f0 != null) {
            f0.b();
            this.a.b = false;
            this.a = null;
            this.c.endObject();
        }
    }

    @Override  // V5.f
    public V5.f inline(Object object0) {
        return this.a(object0, true);
    }

    @Override  // V5.f
    public V5.f nested(d d0) {
        return this.nested(d0.getName());
    }

    @Override  // V5.f
    public V5.f nested(String s) {
        this.b();
        this.a = new f(this);
        this.c.name(s);
        this.c.beginObject();
        return this.a;
    }
}

