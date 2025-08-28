package q2;

import androidx.compose.animation.j0;
import java.util.List;

public final class d {
    public final List a;
    public final char b;
    public final double c;
    public final String d;
    public final String e;

    public d(List list0, char c, double f, double f1, String s, String s1) {
        super();
        this.a = list0;
        this.b = c;
        this.c = f1;
        this.d = s;
        this.e = s1;
    }

    public List getShapes() {
        return this.a;
    }

    public double getWidth() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return d.hashFor(this.b, this.e, this.d);
    }

    public static int hashFor(char c, String s, String s1) {
        return s1.hashCode() + j0.e(c * 0x1F, 0x1F, s);
    }
}

