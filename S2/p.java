package s2;

import com.airbnb.lottie.C;
import com.airbnb.lottie.j;
import java.util.Arrays;
import java.util.List;
import n2.d;
import n2.e;

public final class p implements c {
    public final String a;
    public final List b;
    public final boolean c;

    public p(String s, List list0, boolean z) {
        super();
        this.a = s;
        this.b = list0;
        this.c = z;
    }

    public List getItems() {
        return this.b;
    }

    public String getName() {
        return this.a;
    }

    public boolean isHidden() {
        return this.c;
    }

    @Override  // s2.c
    public d toContent(C c0, j j0, t2.c c1) {
        return new e(c0, c1, this, j0);
    }

    @Override
    public String toString() {
        return "ShapeGroup{name=\'" + this.a + "\' Shapes: " + Arrays.toString(this.b.toArray()) + '}';
    }
}

