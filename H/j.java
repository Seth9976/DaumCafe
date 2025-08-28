package H;

import U7.l;
import java.util.Collection;
import java.util.List;

public interface j extends d, h {
    @Override  // H.h
    h add(Object arg1);

    j add(int arg1, Object arg2);

    j add(Object arg1);

    @Override  // H.h
    h addAll(Collection arg1);

    j addAll(int arg1, Collection arg2);

    j addAll(Collection arg1);

    @Override  // H.h
    g builder();

    i builder();

    @Override  // H.h
    h clear();

    j clear();

    @Override  // H.h
    h remove(Object arg1);

    j remove(Object arg1);

    @Override  // H.h
    h removeAll(l arg1);

    @Override  // H.h
    h removeAll(Collection arg1);

    j removeAll(l arg1);

    j removeAll(Collection arg1);

    j removeAt(int arg1);

    @Override  // H.h
    h retainAll(Collection arg1);

    j retainAll(Collection arg1);

    j set(int arg1, Object arg2);

    @Override  // H.d
    default d subList(int v, int v1) {
        return d.super.subList(v, v1);
    }

    @Override  // H.d
    default List subList(int v, int v1) {
        return d.super.subList(v, v1);
    }
}

