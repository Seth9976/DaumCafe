package androidx.core.util;

import Bd.g;
import N5.a;
import android.annotation.SuppressLint;
import java.util.Objects;

public interface n {
    @SuppressLint({"MissingNullability"})
    default n and(@SuppressLint({"MissingNullability"}) n n0) {
        Objects.requireNonNull(n0);
        return new m(this, n0, 1);
    }

    @SuppressLint({"MissingNullability"})
    static n isEqual(@SuppressLint({"MissingNullability"}) Object object0) {
        return object0 == null ? new a(27) : new g(object0, 12);
    }

    @SuppressLint({"MissingNullability"})
    default n negate() {
        return new g(this, 13);
    }

    @SuppressLint({"MissingNullability"})
    static n not(@SuppressLint({"MissingNullability"}) n n0) {
        Objects.requireNonNull(n0);
        return n0.negate();
    }

    @SuppressLint({"MissingNullability"})
    default n or(@SuppressLint({"MissingNullability"}) n n0) {
        Objects.requireNonNull(n0);
        return new m(this, n0, 0);
    }

    boolean test(Object arg1);
}

