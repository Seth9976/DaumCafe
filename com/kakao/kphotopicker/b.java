package com.kakao.kphotopicker;

import android.media.MediaScannerConnection.OnScanCompletedListener;
import android.net.Uri;

public final class b implements MediaScannerConnection.OnScanCompletedListener {
    public final PhotoPickerActivity a;

    public b(PhotoPickerActivity photoPickerActivity0) {
        super();
        this.a = photoPickerActivity0;
    }

    @Override  // android.media.MediaScannerConnection$OnScanCompletedListener
    public final void onScanCompleted(String s, Uri uri0) {
        PhotoPickerActivity.onSuccessTakePicture$lambda$11(this.a, s, uri0);
    }
}

