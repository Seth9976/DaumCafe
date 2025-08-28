package androidx.datastore.core;

import U7.l;
import U7.p;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.h;

public interface u {
    h getUpdateNotifications();

    Object getVersion(d arg1);

    Object incrementAndGetVersion(d arg1);

    Object lock(l arg1, d arg2);

    Object tryLock(p arg1, d arg2);
}

