package G5;

import c6.b;
import c6.c;
import java.util.Set;

public interface d {
    default Object get(x x0) {
        c c0 = this.getProvider(x0);
        return c0 == null ? null : c0.get();
    }

    default Object get(Class class0) {
        return this.get(x.unqualified(class0));
    }

    b getDeferred(x arg1);

    default b getDeferred(Class class0) {
        return this.getDeferred(x.unqualified(class0));
    }

    c getProvider(x arg1);

    default c getProvider(Class class0) {
        return this.getProvider(x.unqualified(class0));
    }

    default Set setOf(x x0) {
        return (Set)this.setOfProvider(x0).get();
    }

    default Set setOf(Class class0) {
        return this.setOf(x.unqualified(class0));
    }

    c setOfProvider(x arg1);

    default c setOfProvider(Class class0) {
        return this.setOfProvider(x.unqualified(class0));
    }
}

