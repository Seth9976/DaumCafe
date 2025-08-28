package net.daum.android.cafe.download;

import android.media.MediaScannerConnection.OnScanCompletedListener;
import android.net.Uri;
import android.util.Log;

public final class i implements MediaScannerConnection.OnScanCompletedListener {
    @Override  // android.media.MediaScannerConnection$OnScanCompletedListener
    public final void onScanCompleted(String s, Uri uri0) {
        Log.i("MediaScannerConnection", "connectedfile " + s + " was scanned seccessfully: " + uri0);
    }
}

