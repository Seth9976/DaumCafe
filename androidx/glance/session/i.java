package androidx.glance.session;

import android.content.Context;
import kotlin.coroutines.d;

public interface i {
    Object closeSession(String arg1, d arg2);

    Session getSession(String arg1);

    Object isSessionRunning(Context arg1, String arg2, d arg3);

    Object startSession(Context arg1, Session arg2, d arg3);
}

