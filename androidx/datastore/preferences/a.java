package androidx.datastore.preferences;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.A;

public abstract class a {
    public static final File preferencesDataStoreFile(Context context0, String s) {
        A.checkNotNullParameter(context0, "<this>");
        A.checkNotNullParameter(s, "name");
        return androidx.datastore.a.dataStoreFile(context0, s + ".preferences_pb");
    }
}

