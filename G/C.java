package g;

import android.net.Uri;
import android.os.Bundle;
import android.os.IInterface;

public interface c extends IInterface {
    void extraCallback(String arg1, Bundle arg2);

    Bundle extraCallbackWithResult(String arg1, Bundle arg2);

    void onMessageChannelReady(Bundle arg1);

    void onNavigationEvent(int arg1, Bundle arg2);

    void onPostMessage(String arg1, Bundle arg2);

    void onRelationshipValidationResult(int arg1, Uri arg2, boolean arg3, Bundle arg4);
}

