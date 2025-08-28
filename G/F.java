package g;

import android.net.Uri;
import android.os.Bundle;
import android.os.IInterface;
import java.util.List;

public interface f extends IInterface {
    Bundle extraCommand(String arg1, Bundle arg2);

    boolean mayLaunchUrl(c arg1, Uri arg2, Bundle arg3, List arg4);

    boolean newSession(c arg1);

    boolean newSessionWithExtras(c arg1, Bundle arg2);

    int postMessage(c arg1, String arg2, Bundle arg3);

    boolean receiveFile(c arg1, Uri arg2, int arg3, Bundle arg4);

    boolean requestPostMessageChannel(c arg1, Uri arg2);

    boolean requestPostMessageChannelWithExtras(c arg1, Uri arg2, Bundle arg3);

    boolean updateVisuals(c arg1, Bundle arg2);

    boolean validateRelationship(c arg1, int arg2, Uri arg3, Bundle arg4);

    boolean warmup(long arg1);
}

