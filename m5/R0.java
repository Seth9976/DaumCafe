package M5;

import androidx.compose.animation.j0;

public final class r0 extends s1 {
    public final String a;

    public r0(String s) {
        super();
        this.a = s;
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(object0 instanceof s1) {
            String s = ((s1)object0).getContent();
            return this.a.equals(s);
        }
        return false;
    }

    @Override  // M5.s1
    public String getContent() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    @Override
    public String toString() {
        return j0.r(new StringBuilder("Log{content="), this.a, "}");
    }
}

