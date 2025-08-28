package P1;

import java.util.Objects;

public final class h {
    public final String a;
    public final String b;
    public final String c;

    public h(String s, String s1, String s2) {
        super();
        this.a = s;
        this.b = s1;
        this.c = s2;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof h ? Objects.equals(this.a, ((h)object0).a) && Objects.equals(this.b, ((h)object0).b) && Objects.equals(this.c, ((h)object0).c) : false;
    }

    public String getBrand() {
        return this.a;
    }

    public String getFullVersion() {
        return this.c;
    }

    public String getMajorVersion() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return Objects.hash(new Object[]{this.a, this.b, this.c});
    }

    @Override
    public String toString() {
        return this.a + "," + this.b + "," + this.c;
    }
}

