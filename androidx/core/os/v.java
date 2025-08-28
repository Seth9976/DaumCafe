package androidx.core.os;

import android.content.Context;
import android.os.UserManager;

public abstract class v {
    public static boolean a(Context context0) {
        return ((UserManager)context0.getSystemService(UserManager.class)).isUserUnlocked();
    }
}

