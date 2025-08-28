package r4;

import android.util.Log;
import com.google.android.gms.cloudmessaging.zze;

public final class j extends ClassLoader {
    public j() {
        super();
    }

    @Override
    public final Class loadClass(String s, boolean z) {
        switch(s) {
            case 0: {
                return super.loadClass(s, z);
            }
            case 76217: {
                break;
            }
            default: {
                if(!s.equals("com.google.android.gms.iid.MessengerCompat")) {
                    return super.loadClass(s, z);
                }
            }
        }
        if(Log.isLoggable("CloudMessengerCompat", 3)) {
            Log.d("CloudMessengerCompat", "Using renamed FirebaseIidMessengerCompat class");
        }
        return zze.class;
    }
}

