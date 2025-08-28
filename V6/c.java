package v6;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

public class c implements Closeable, Flushable {
    public final Writer b;
    public int[] c;
    public int d;
    public String e;
    public String f;
    public boolean g;
    public boolean h;
    public String i;
    public boolean j;
    public static final Pattern k;
    public static final String[] l;
    public static final String[] m;

    static {
        c.k = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");
        c.l = new String[0x80];
        for(int v = 0; v <= 0x1F; ++v) {
            c.l[v] = String.format("\\u%04x", v);
        }
        c.l[34] = "\\\"";
        c.l[92] = "\\\\";
        c.l[9] = "\\t";
        c.l[8] = "\\b";
        c.l[10] = "\\n";
        c.l[13] = "\\r";
        c.l[12] = "\\f";
        String[] arr_s = (String[])c.l.clone();
        c.m = arr_s;
        arr_s[60] = "\\u003c";
        arr_s[62] = "\\u003e";
        arr_s[38] = "\\u0026";
        arr_s[61] = "\\u003d";
        arr_s[39] = "\\u0027";
    }

    public c(Writer writer0) {
        super();
        this.c = new int[0x20];
        this.d = 0;
        int v = this.d;
        this.d = v + 1;
        this.c[v] = 6;
        this.f = ":";
        this.j = true;
        Objects.requireNonNull(writer0, "out == null");
        this.b = writer0;
    }

    public final void a() {
        int v = this.d();
        if(v != 1) {
            Writer writer0 = this.b;
            switch(v) {
                case 2: {
                    writer0.append(',');
                    this.c();
                    return;
                }
                case 4: {
                    writer0.append(this.f);
                    this.c[this.d - 1] = 5;
                    return;
                }
                case 6: {
                    break;
                }
                case 7: {
                    if(!this.g) {
                        throw new IllegalStateException("JSON must have only one top-level value.");
                    }
                    break;
                }
                default: {
                    throw new IllegalStateException("Nesting problem.");
                }
            }
            this.c[this.d - 1] = 7;
            return;
        }
        this.c[this.d - 1] = 2;
        this.c();
    }

    public final void b(int v, int v1, char c) {
        int v2 = this.d();
        if(v2 != v1 && v2 != v) {
            throw new IllegalStateException("Nesting problem.");
        }
        if(this.i != null) {
            throw new IllegalStateException("Dangling name: " + this.i);
        }
        --this.d;
        if(v2 == v1) {
            this.c();
        }
        this.b.write(((int)c));
    }

    public c beginArray() {
        this.f();
        this.a();
        int v = this.d;
        int[] arr_v = this.c;
        if(v == arr_v.length) {
            this.c = Arrays.copyOf(arr_v, v * 2);
        }
        int v1 = this.d;
        this.d = v1 + 1;
        this.c[v1] = 1;
        this.b.write(91);
        return this;
    }

    public c beginObject() {
        this.f();
        this.a();
        int v = this.d;
        int[] arr_v = this.c;
        if(v == arr_v.length) {
            this.c = Arrays.copyOf(arr_v, v * 2);
        }
        int v1 = this.d;
        this.d = v1 + 1;
        this.c[v1] = 3;
        this.b.write(0x7B);
        return this;
    }

    public final void c() {
        if(this.e == null) {
            return;
        }
        Writer writer0 = this.b;
        writer0.write(10);
        int v = this.d;
        for(int v1 = 1; v1 < v; ++v1) {
            writer0.write(this.e);
        }
    }

    @Override
    public void close() {
        this.b.close();
        if(this.d > 1 || this.d == 1 && this.c[0] != 7) {
            throw new IOException("Incomplete document");
        }
        this.d = 0;
    }

    public final int d() {
        int v = this.d;
        if(v == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        return this.c[v - 1];
    }

    public final void e(String s) {
        String s2;
        String[] arr_s = this.h ? c.m : c.l;
        Writer writer0 = this.b;
        writer0.write(34);
        int v = s.length();
        int v1 = 0;
        int v2 = 0;
        while(v1 < v) {
            int v3 = s.charAt(v1);
            if(v3 < 0x80) {
                String s1 = arr_s[v3];
                if(s1 != null) {
                    s2 = s1;
                    goto label_18;
                }
            }
            else {
                switch(v3) {
                    case 0x2028: {
                        s2 = "\\u2028";
                        break;
                    }
                    case 0x2029: {
                        s2 = "\\u2029";
                        break;
                    }
                    default: {
                        goto label_22;
                    }
                }
            label_18:
                if(v2 < v1) {
                    writer0.write(s, v2, v1 - v2);
                }
                writer0.write(s2);
                v2 = v1 + 1;
            }
        label_22:
            ++v1;
        }
        if(v2 < v) {
            writer0.write(s, v2, v - v2);
        }
        writer0.write(34);
    }

    public c endArray() {
        this.b(1, 2, ']');
        return this;
    }

    public c endObject() {
        this.b(3, 5, '}');
        return this;
    }

    public final void f() {
        if(this.i != null) {
            int v = this.d();
            if(v == 5) {
                this.b.write(44);
            }
            else if(v == 3) {
            }
            else {
                throw new IllegalStateException("Nesting problem.");
            }
            this.c();
            this.c[this.d - 1] = 4;
            this.e(this.i);
            this.i = null;
        }
    }

    @Override
    public void flush() {
        if(this.d == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.b.flush();
    }

    public final boolean getSerializeNulls() {
        return this.j;
    }

    public final boolean isHtmlSafe() {
        return this.h;
    }

    public boolean isLenient() {
        return this.g;
    }

    public c jsonValue(String s) {
        if(s == null) {
            return this.nullValue();
        }
        this.f();
        this.a();
        this.b.append(s);
        return this;
    }

    public c name(String s) {
        Objects.requireNonNull(s, "name == null");
        if(this.i != null) {
            throw new IllegalStateException();
        }
        if(this.d == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.i = s;
        return this;
    }

    public c nullValue() {
        if(this.i != null) {
            if(this.j) {
                this.f();
                this.a();
                this.b.write("null");
                return this;
            }
            this.i = null;
            return this;
        }
        this.a();
        this.b.write("null");
        return this;
    }

    public final void setHtmlSafe(boolean z) {
        this.h = z;
    }

    public final void setIndent(String s) {
        if(s.length() == 0) {
            this.e = null;
            this.f = ":";
            return;
        }
        this.e = s;
        this.f = ": ";
    }

    public final void setLenient(boolean z) {
        this.g = z;
    }

    public final void setSerializeNulls(boolean z) {
        this.j = z;
    }

    public c value(double f) {
        this.f();
        if(!this.g && (Double.isNaN(f) || Double.isInfinite(f))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + f);
        }
        this.a();
        this.b.append(Double.toString(f));
        return this;
    }

    public c value(float f) {
        this.f();
        if(!this.g && (Float.isNaN(f) || Float.isInfinite(f))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + f);
        }
        this.a();
        this.b.append(Float.toString(f));
        return this;
    }

    public c value(long v) {
        this.f();
        this.a();
        this.b.write(Long.toString(v));
        return this;
    }

    public c value(Boolean boolean0) {
        if(boolean0 == null) {
            return this.nullValue();
        }
        this.f();
        this.a();
        this.b.write((boolean0.booleanValue() ? "true" : "false"));
        return this;
    }

    public c value(Number number0) {
        if(number0 == null) {
            return this.nullValue();
        }
        this.f();
        String s = number0.toString();
        if(!s.equals("-Infinity") && !s.equals("Infinity") && !s.equals("NaN")) {
            Class class0 = number0.getClass();
            if(class0 != Integer.class && class0 != Long.class && class0 != Double.class && class0 != Float.class && class0 != Byte.class && class0 != Short.class && class0 != BigDecimal.class && class0 != BigInteger.class && class0 != AtomicInteger.class && class0 != AtomicLong.class && !c.k.matcher(s).matches()) {
                throw new IllegalArgumentException("String created by " + class0 + " is not a valid JSON number: " + s);
            }
        }
        else if(!this.g) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + s);
        }
        this.a();
        this.b.append(s);
        return this;
    }

    public c value(String s) {
        if(s == null) {
            return this.nullValue();
        }
        this.f();
        this.a();
        this.e(s);
        return this;
    }

    public c value(boolean z) {
        this.f();
        this.a();
        this.b.write((z ? "true" : "false"));
        return this;
    }
}

