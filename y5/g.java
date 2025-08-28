package Y5;

import V5.d;
import V5.e;
import V5.f;
import X5.a;
import com.google.common.base.z;
import com.google.firebase.encoders.EncodingException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;
import jeb.synthetic.TWR;

public final class g implements f {
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final e d;
    public final j e;
    public static final Charset f;
    public static final d g;
    public static final d h;
    public static final a i;

    static {
        g.f = Charset.forName("UTF-8");
        g.g = z.f(1, d.builder("key"));
        g.h = z.f(2, d.builder("value"));
        g.i = new a(1);
    }

    public g(OutputStream outputStream0, HashMap hashMap0, HashMap hashMap1, e e0) {
        super();
        this.e = new j(this);
        this.a = outputStream0;
        this.b = hashMap0;
        this.c = hashMap1;
        this.d = e0;
    }

    public final g a(d d0, Object object0, boolean z) {
        if(object0 == null) {
            return this;
        }
        if(object0 instanceof CharSequence) {
            if(z && ((CharSequence)object0).length() == 0) {
                return this;
            }
            this.i(g.h(d0) << 3 | 2);
            byte[] arr_b = ((CharSequence)object0).toString().getBytes(g.f);
            this.i(arr_b.length);
            this.a.write(arr_b);
            return this;
        }
        if(object0 instanceof Collection) {
            for(Object object1: ((Collection)object0)) {
                this.a(d0, object1, false);
            }
            return this;
        }
        if(object0 instanceof Map) {
            for(Object object2: ((Map)object0).entrySet()) {
                this.f(g.i, d0, ((Map.Entry)object2), false);
            }
            return this;
        }
        if(object0 instanceof Double) {
            this.b(d0, ((double)(((Double)object0))), z);
            return this;
        }
        if(object0 instanceof Float) {
            this.c(d0, ((float)(((Float)object0))), z);
            return this;
        }
        if(object0 instanceof Number) {
            this.e(d0, ((Number)object0).longValue(), z);
            return this;
        }
        if(object0 instanceof Boolean) {
            this.d(d0, ((int)((Boolean)object0).booleanValue()), z);
            return this;
        }
        if(object0 instanceof byte[]) {
            if(z && ((byte[])object0).length == 0) {
                return this;
            }
            this.i(g.h(d0) << 3 | 2);
            this.i(((byte[])object0).length);
            this.a.write(((byte[])object0));
            return this;
        }
        Class class0 = object0.getClass();
        e e0 = (e)this.b.get(class0);
        if(e0 != null) {
            this.f(e0, d0, object0, z);
            return this;
        }
        Class class1 = object0.getClass();
        V5.g g0 = (V5.g)this.c.get(class1);
        if(g0 != null) {
            this.e.a = false;
            this.e.c = d0;
            this.e.b = z;
            g0.encode(object0, this.e);
            return this;
        }
        if(object0 instanceof Y5.d) {
            return this.add(d0, ((Y5.d)object0).getNumber());
        }
        if(object0 instanceof Enum) {
            return this.add(d0, ((Enum)object0).ordinal());
        }
        this.f(this.d, d0, object0, z);
        return this;
    }

    @Override  // V5.f
    public f add(d d0, double f) {
        this.b(d0, f, true);
        return this;
    }

    @Override  // V5.f
    public f add(d d0, float f) {
        this.c(d0, f, true);
        return this;
    }

    @Override  // V5.f
    public f add(d d0, int v) {
        return this.add(d0, v);
    }

    @Override  // V5.f
    public f add(d d0, long v) {
        return this.add(d0, v);
    }

    @Override  // V5.f
    public f add(d d0, Object object0) {
        return this.a(d0, object0, true);
    }

    @Override  // V5.f
    public f add(d d0, boolean z) {
        return this.add(d0, z);
    }

    @Override  // V5.f
    public f add(String s, double f) {
        return this.add(d.of(s), f);
    }

    @Override  // V5.f
    public f add(String s, int v) {
        return this.add(d.of(s), v);
    }

    @Override  // V5.f
    public f add(String s, long v) {
        return this.add(d.of(s), v);
    }

    @Override  // V5.f
    public f add(String s, Object object0) {
        return this.add(d.of(s), object0);
    }

    @Override  // V5.f
    public f add(String s, boolean z) {
        return this.add(d.of(s), z);
    }

    public g add(d d0, int v) {
        this.d(d0, v, true);
        return this;
    }

    public g add(d d0, long v) {
        this.e(d0, v, true);
        return this;
    }

    public g add(d d0, boolean z) {
        this.d(d0, ((int)z), true);
        return this;
    }

    public final void b(d d0, double f, boolean z) {
        if(z && f == 0.0) {
            return;
        }
        this.i(g.h(d0) << 3 | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(f).array());
    }

    public final void c(d d0, float f, boolean z) {
        if(z && f == 0.0f) {
            return;
        }
        this.i(g.h(d0) << 3 | 5);
        this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(f).array());
    }

    public final void d(d d0, int v, boolean z) {
        if(z && v == 0) {
            return;
        }
        Y5.e e0 = (Y5.e)d0.getProperty(Y5.e.class);
        if(e0 == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        int v1 = Y5.f.a[((Y5.a)e0).intEncoding().ordinal()];
        if(v1 != 1) {
            switch(v1) {
                case 2: {
                    this.i(((Y5.a)e0).tag() << 3);
                    this.i(v << 1 ^ v >> 0x1F);
                    return;
                }
                case 3: {
                    this.i(((Y5.a)e0).tag() << 3 | 5);
                    this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(v).array());
                    return;
                }
                default: {
                    return;
                }
            }
        }
        this.i(((Y5.a)e0).tag() << 3);
        this.i(v);
    }

    public final void e(d d0, long v, boolean z) {
        if(z && v == 0L) {
            return;
        }
        Y5.e e0 = (Y5.e)d0.getProperty(Y5.e.class);
        if(e0 == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        int v1 = Y5.f.a[((Y5.a)e0).intEncoding().ordinal()];
        if(v1 != 1) {
            switch(v1) {
                case 2: {
                    this.i(((Y5.a)e0).tag() << 3);
                    this.j(v >> 0x3F ^ v << 1);
                    return;
                }
                case 3: {
                    this.i(((Y5.a)e0).tag() << 3 | 1);
                    this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(v).array());
                    return;
                }
                default: {
                    return;
                }
            }
        }
        this.i(((Y5.a)e0).tag() << 3);
        this.j(v);
    }

    public final void f(e e0, d d0, Object object0, boolean z) {
        long v;
        c c0 = new c();  // 初始化器: Ljava/io/OutputStream;-><init>()V
        c0.b = 0L;
        try {
            OutputStream outputStream0 = this.a;
            this.a = c0;
            try {
                e0.encode(object0, this);
            }
            catch(Throwable throwable1) {
                this.a = outputStream0;
                throw throwable1;
            }
            this.a = outputStream0;
            v = c0.b;
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(c0, throwable0);
            throw throwable0;
        }
        c0.close();
        if(z && v == 0L) {
            return;
        }
        this.i(g.h(d0) << 3 | 2);
        this.j(v);
        e0.encode(object0, this);
    }

    public final void g(Object object0) {
        if(object0 == null) {
            return;
        }
        Class class0 = object0.getClass();
        e e0 = (e)this.b.get(class0);
        if(e0 == null) {
            throw new EncodingException("No encoder for " + object0.getClass());
        }
        e0.encode(object0, this);
    }

    public static int h(d d0) {
        Y5.e e0 = (Y5.e)d0.getProperty(Y5.e.class);
        if(e0 == null) {
            throw new EncodingException("Field has no @Protobuf config");
        }
        return ((Y5.a)e0).tag();
    }

    public final void i(int v) {
        while(((long)(v & 0xFFFFFF80)) != 0L) {
            this.a.write(v & 0x7F | 0x80);
            v >>>= 7;
        }
        this.a.write(v & 0x7F);
    }

    @Override  // V5.f
    public f inline(Object object0) {
        this.g(object0);
        return this;
    }

    public final void j(long v) {
        while((0xFFFFFFFFFFFFFF80L & v) != 0L) {
            this.a.write(((int)v) & 0x7F | 0x80);
            v >>>= 7;
        }
        this.a.write(((int)v) & 0x7F);
    }

    @Override  // V5.f
    public f nested(d d0) {
        throw new EncodingException("nested() is not implemented for protobuf encoding.");
    }

    @Override  // V5.f
    public f nested(String s) {
        return this.nested(d.of(s));
    }
}

