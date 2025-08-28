package androidx.constraintlayout.core.parser;

import java.util.Arrays;
import java.util.Objects;

public class c implements Cloneable {
    public final char[] b;
    public long c;
    public long d;
    public b e;
    public int f;

    public c(char[] arr_c) {
        super();
        this.c = -1L;
        this.d = 0x7FFFFFFFFFFFFFFFL;
        this.b = arr_c;
    }

    public static void a(int v, StringBuilder stringBuilder0) {
        for(int v1 = 0; v1 < v; ++v1) {
            stringBuilder0.append(' ');
        }
    }

    public final String b() {
        String s = this.getClass().toString();
        return s.substring(s.lastIndexOf(46) + 1);
    }

    public c clone() {
        try {
            return (c)super.clone();
        }
        catch(CloneNotSupportedException unused_ex) {
            throw new AssertionError();
        }
    }

    @Override
    public Object clone() {
        return this.clone();
    }

    public String content() {
        String s = new String(this.b);
        if(s.length() < 1) {
            return "";
        }
        long v = this.d;
        if(v != 0x7FFFFFFFFFFFFFFFL) {
            return v < this.c ? s.substring(((int)this.c), ((int)this.c) + 1) : s.substring(((int)this.c), ((int)v) + 1);
        }
        return s.substring(((int)this.c), ((int)this.c) + 1);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof c)) {
            return false;
        }
        if(this.c != ((c)object0).c) {
            return false;
        }
        if(this.d != ((c)object0).d) {
            return false;
        }
        if(this.f != ((c)object0).f) {
            return false;
        }
        return Arrays.equals(this.b, ((c)object0).b) ? Objects.equals(this.e, ((c)object0).e) : false;
    }

    public c getContainer() {
        return this.e;
    }

    public long getEnd() {
        return this.d;
    }

    // 去混淆评级： 低(20)
    public float getFloat() {
        return this instanceof e ? ((e)this).getFloat() : NaNf;
    }

    // 去混淆评级： 低(20)
    public int getInt() {
        return this instanceof e ? ((e)this).getInt() : 0;
    }

    public int getLine() {
        return this.f;
    }

    public long getStart() {
        return this.c;
    }

    public boolean hasContent() {
        return this.b != null && this.b.length >= 1;
    }

    @Override
    public int hashCode() {
        int v = ((Arrays.hashCode(this.b) * 0x1F + ((int)(this.c ^ this.c >>> 0x20))) * 0x1F + ((int)(this.d ^ this.d >>> 0x20))) * 0x1F;
        return this.e == null ? v * 0x1F + this.f : (v + this.e.hashCode()) * 0x1F + this.f;
    }

    public boolean isDone() {
        return this.d != 0x7FFFFFFFFFFFFFFFL;
    }

    public boolean isStarted() {
        return this.c > -1L;
    }

    public boolean notStarted() {
        return this.c == -1L;
    }

    public void setContainer(b b0) {
        this.e = b0;
    }

    public void setEnd(long v) {
        if(this.d != 0x7FFFFFFFFFFFFFFFL) {
            return;
        }
        this.d = v;
        b b0 = this.e;
        if(b0 != null) {
            b0.add(this);
        }
    }

    public void setLine(int v) {
        this.f = v;
    }

    public void setStart(long v) {
        this.c = v;
    }

    public String toFormattedJSON(int v, int v1) {
        return "";
    }

    public String toJSON() {
        return "";
    }

    @Override
    public String toString() {
        if(this.c <= this.d && this.d != 0x7FFFFFFFFFFFFFFFL) {
            String s = new String(this.b).substring(((int)this.c), ((int)this.d) + 1);
            return this.b() + " (" + this.c + " : " + this.d + ") <<" + s + ">>";
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.getClass());
        stringBuilder0.append(" (INVALID, ");
        stringBuilder0.append(this.c);
        stringBuilder0.append("-");
        return B.e.n(this.d, ")", stringBuilder0);
    }
}

