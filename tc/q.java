package Tc;

import java.util.List;

public interface q extends c {
    public static final p Companion;

    static {
        q.Companion = p.a;
    }

    boolean getCanPaginate();

    @Override  // Tc.c
    List getItems();
}

