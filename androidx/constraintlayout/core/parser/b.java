package androidx.constraintlayout.core.parser;

import B.e;
import java.util.ArrayList;
import java.util.Objects;

public class b extends c {
    public ArrayList g;

    public b(char[] arr_c) {
        super(arr_c);
        this.g = new ArrayList();
    }

    public void add(c c0) {
        this.g.add(c0);
    }

    public static c allocate(char[] arr_c) {
        return new b(arr_c);
    }

    public void clear() {
        this.g.clear();
    }

    public b clone() {
        b b0 = (b)super.clone();
        ArrayList arrayList0 = new ArrayList(this.g.size());
        for(Object object0: this.g) {
            c c0 = ((c)object0).clone();
            c0.setContainer(b0);
            arrayList0.add(c0);
        }
        b0.g = arrayList0;
        return b0;
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public c clone() {
        return this.clone();
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public Object clone() {
        return this.clone();
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof b ? this.g.equals(((b)object0).g) : false;
    }

    public c get(int v) {
        if(v < 0 || v >= this.g.size()) {
            throw new CLParsingException("no element at index " + v, this);
        }
        return (c)this.g.get(v);
    }

    public c get(String s) {
        for(Object object0: this.g) {
            d d0 = (d)(((c)object0));
            if(d0.content().equals(s)) {
                return d0.getValue();
            }
            if(false) {
                break;
            }
        }
        throw new CLParsingException("no element for key <" + s + ">", this);
    }

    public a getArray(int v) {
        c c0 = this.get(v);
        if(!(c0 instanceof a)) {
            throw new CLParsingException("no array at index " + v, this);
        }
        return (a)c0;
    }

    public a getArray(String s) {
        c c0 = this.get(s);
        if(c0 instanceof a) {
            return (a)c0;
        }
        StringBuilder stringBuilder0 = e.y("no array found for key <", s, ">, found [");
        stringBuilder0.append(c0.b());
        stringBuilder0.append("] : ");
        stringBuilder0.append(c0);
        throw new CLParsingException(stringBuilder0.toString(), this);
    }

    public a getArrayOrCreate(String s) {
        a a0 = this.getArrayOrNull(s);
        if(a0 != null) {
            return a0;
        }
        a a1 = new a(new char[0]);
        this.put(s, a1);
        return a1;
    }

    public a getArrayOrNull(String s) {
        c c0 = this.getOrNull(s);
        return c0 instanceof a ? ((a)c0) : null;
    }

    public boolean getBoolean(int v) {
        c c0 = this.get(v);
        if(!(c0 instanceof i)) {
            throw new CLParsingException("no boolean at index " + v, this);
        }
        return ((i)c0).getBoolean();
    }

    public boolean getBoolean(String s) {
        c c0 = this.get(s);
        if(c0 instanceof i) {
            return ((i)c0).getBoolean();
        }
        StringBuilder stringBuilder0 = e.y("no boolean found for key <", s, ">, found [");
        stringBuilder0.append(c0.b());
        stringBuilder0.append("] : ");
        stringBuilder0.append(c0);
        throw new CLParsingException(stringBuilder0.toString(), this);
    }

    public float getFloat(int v) {
        c c0 = this.get(v);
        if(c0 == null) {
            throw new CLParsingException("no float at index " + v, this);
        }
        return c0.getFloat();
    }

    public float getFloat(String s) {
        c c0 = this.get(s);
        if(c0 != null) {
            return c0.getFloat();
        }
        e.y("no float found for key <", s, ">, found [");
        throw new NullPointerException();
    }

    public float getFloatOrNaN(String s) {
        c c0 = this.getOrNull(s);
        return c0 instanceof androidx.constraintlayout.core.parser.e ? c0.getFloat() : NaNf;
    }

    public int getInt(int v) {
        c c0 = this.get(v);
        if(c0 == null) {
            throw new CLParsingException("no int at index " + v, this);
        }
        return c0.getInt();
    }

    public int getInt(String s) {
        c c0 = this.get(s);
        if(c0 != null) {
            return c0.getInt();
        }
        e.y("no int found for key <", s, ">, found [");
        throw new NullPointerException();
    }

    public g getObject(int v) {
        c c0 = this.get(v);
        if(!(c0 instanceof g)) {
            throw new CLParsingException("no object at index " + v, this);
        }
        return (g)c0;
    }

    public g getObject(String s) {
        c c0 = this.get(s);
        if(c0 instanceof g) {
            return (g)c0;
        }
        StringBuilder stringBuilder0 = e.y("no object found for key <", s, ">, found [");
        stringBuilder0.append(c0.b());
        stringBuilder0.append("] : ");
        stringBuilder0.append(c0);
        throw new CLParsingException(stringBuilder0.toString(), this);
    }

    public g getObjectOrNull(String s) {
        c c0 = this.getOrNull(s);
        return c0 instanceof g ? ((g)c0) : null;
    }

    public c getOrNull(int v) {
        return v < 0 || v >= this.g.size() ? null : ((c)this.g.get(v));
    }

    public c getOrNull(String s) {
        for(Object object0: this.g) {
            d d0 = (d)(((c)object0));
            if(d0.content().equals(s)) {
                return d0.getValue();
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public String getString(int v) {
        c c0 = this.get(v);
        if(!(c0 instanceof h)) {
            throw new CLParsingException("no string at index " + v, this);
        }
        return c0.content();
    }

    public String getString(String s) {
        c c0 = this.get(s);
        if(c0 instanceof h) {
            return c0.content();
        }
        StringBuilder stringBuilder0 = androidx.compose.ui.contentcapture.a.w("no string found for key <", s, ">, found [", (c0 == null ? null : c0.b()), "] : ");
        stringBuilder0.append(c0);
        throw new CLParsingException(stringBuilder0.toString(), this);
    }

    public String getStringOrNull(int v) {
        c c0 = this.getOrNull(v);
        return c0 instanceof h ? c0.content() : null;
    }

    public String getStringOrNull(String s) {
        c c0 = this.getOrNull(s);
        return c0 instanceof h ? c0.content() : null;
    }

    public boolean has(String s) {
        for(Object object0: this.g) {
            if(((c)object0) instanceof d && ((d)(((c)object0))).content().equals(s)) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public int hashCode() {
        return Objects.hash(new Object[]{this.g, super.hashCode()});
    }

    public ArrayList names() {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.g) {
            c c0 = (c)object0;
            if(c0 instanceof d) {
                arrayList0.add(((d)c0).content());
            }
        }
        return arrayList0;
    }

    public void put(String s, c c0) {
        for(Object object0: this.g) {
            d d0 = (d)(((c)object0));
            if(d0.content().equals(s)) {
                d0.set(c0);
                return;
            }
            if(false) {
                break;
            }
        }
        d d1 = (d)d.allocate(s, c0);
        this.g.add(d1);
    }

    public void putNumber(String s, float f) {
        this.put(s, new androidx.constraintlayout.core.parser.e(f));
    }

    public void putString(String s, String s1) {
        h h0 = new h(s1.toCharArray());
        h0.setStart(0L);
        h0.setEnd(((long)(s1.length() - 1)));
        this.put(s, h0);
    }

    public void remove(String s) {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.g) {
            c c0 = (c)object0;
            if(((d)c0).content().equals(s)) {
                arrayList0.add(c0);
            }
        }
        for(Object object1: arrayList0) {
            this.g.remove(((c)object1));
        }
    }

    public int size() {
        return this.g.size();
    }

    @Override  // androidx.constraintlayout.core.parser.c
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        for(Object object0: this.g) {
            if(stringBuilder0.length() > 0) {
                stringBuilder0.append("; ");
            }
            stringBuilder0.append(((c)object0));
        }
        return super.toString() + " = <" + stringBuilder0 + " >";
    }
}

