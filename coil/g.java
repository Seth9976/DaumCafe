package coil;

import androidx.glance.session.m;
import coil.request.l;

public interface g {
    public static final f Companion;
    public static final g NONE;

    static {
        g.Companion = f.a;
        g.NONE = new m(3);
    }

    h create(l arg1);
}

