package com.google.firebase.sessions.settings;

import U7.l;
import android.util.Log;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.preferences.core.e;
import androidx.datastore.preferences.core.f;
import com.google.firebase.sessions.t;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/datastore/core/CorruptionException;", "ex", "Landroidx/datastore/preferences/core/e;", "invoke", "(Landroidx/datastore/core/CorruptionException;)Landroidx/datastore/preferences/core/e;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class SessionsSettings.Companion.dataStore.2 extends Lambda implements l {
    public static final SessionsSettings.Companion.dataStore.2 INSTANCE;

    static {
        SessionsSettings.Companion.dataStore.2.INSTANCE = new SessionsSettings.Companion.dataStore.2();
    }

    public SessionsSettings.Companion.dataStore.2() {
        super(1);
    }

    public final e invoke(CorruptionException corruptionException0) {
        A.checkNotNullParameter(corruptionException0, "ex");
        Log.w("SessionsSettings", "CorruptionException in settings DataStore in " + t.INSTANCE.getProcessName$com_google_firebase_firebase_sessions() + '.', corruptionException0);
        return f.createEmpty();
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((CorruptionException)object0));
    }
}

