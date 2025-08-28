package s0;

import android.app.RemoteInput.Builder;
import android.app.RemoteInput;
import android.content.Intent;
import android.os.Build.VERSION;
import android.os.Bundle;
import java.util.Set;

public abstract class s1 {
    public static void a(Object object0, Intent intent0, Bundle bundle0) {
        RemoteInput.addResultsToIntent(((RemoteInput[])object0), intent0, bundle0);
    }

    public static Bundle b(Intent intent0) {
        return RemoteInput.getResultsFromIntent(intent0);
    }

    public static RemoteInput fromCompat(x1 x10) {
        RemoteInput.Builder remoteInput$Builder0 = new RemoteInput.Builder(x10.getResultKey()).setLabel(x10.getLabel()).setChoices(x10.getChoices()).setAllowFreeFormInput(x10.getAllowFreeFormInput()).addExtras(x10.getExtras());
        Set set0 = x10.getAllowedDataTypes();
        if(set0 != null) {
            for(Object object0: set0) {
                t1.d(remoteInput$Builder0, ((String)object0), true);
            }
        }
        if(Build.VERSION.SDK_INT >= 29) {
            v1.b(remoteInput$Builder0, x10.getEditChoicesBeforeSending());
        }
        return remoteInput$Builder0.build();
    }
}

