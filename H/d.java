package H;

import V7.a;
import java.util.List;

public interface d extends b, a, List {
    default d subList(int v, int v1) {
        return new c(this, v, v1);
    }

    @Override
    default List subList(int v, int v1) {
        return this.subList(v, v1);
    }
}

