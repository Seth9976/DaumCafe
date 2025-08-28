package coil.intercept;

import coil.request.l;
import coil.size.j;
import kotlin.coroutines.d;

public interface c {
    l getRequest();

    j getSize();

    Object proceed(l arg1, d arg2);

    c withRequest(l arg1);

    c withSize(j arg1);
}

