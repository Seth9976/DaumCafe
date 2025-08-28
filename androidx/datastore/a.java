package androidx.datastore;

import android.content.Context;
import java.io.File;
import kotlin.jvm.internal.A;

public abstract class a {
    public static final File dataStoreFile(Context context0, String s) {
        A.checkNotNullParameter(context0, "<this>");
        A.checkNotNullParameter(s, "fileName");
        return new File(context0.getApplicationContext().getFilesDir(), "datastore/" + s);
    }
}

