package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo;

public interface l {
    ClipData getClip();

    Bundle getExtras();

    int getFlags();

    Uri getLinkUri();

    int getSource();

    ContentInfo getWrapped();
}

