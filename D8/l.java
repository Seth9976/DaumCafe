package D8;

import java.util.Collection;

public interface l extends e, i {
    @Override  // D8.i
    i add(Object arg1);

    l add(int arg1, Object arg2);

    l add(Object arg1);

    @Override  // D8.i
    i addAll(Collection arg1);

    l addAll(int arg1, Collection arg2);

    l addAll(Collection arg1);

    @Override  // D8.i
    h builder();

    j builder();

    @Override  // D8.i
    i clear();

    l clear();

    @Override  // D8.i
    i remove(Object arg1);

    l remove(Object arg1);

    @Override  // D8.i
    i removeAll(U7.l arg1);

    @Override  // D8.i
    i removeAll(Collection arg1);

    l removeAll(U7.l arg1);

    l removeAll(Collection arg1);

    l removeAt(int arg1);

    @Override  // D8.i
    i retainAll(Collection arg1);

    l retainAll(Collection arg1);

    l set(int arg1, Object arg2);

    @Override  // D8.e
    e subList(int arg1, int arg2);
}

