package Y;

import android.os.Build.VERSION;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;

public abstract class i {
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_AUTO = 0;
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_NO = 2;
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_NO_EXCLUDE_DESCENDANTS = 8;
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_YES = 1;
    public static final int IMPORTANT_FOR_CONTENT_CAPTURE_YES_EXCLUDE_DESCENDANTS = 4;

    public static a getAutofillId(View view0) {
        return a.toAutofillIdCompat(f.getAutofillId(view0));
    }

    public static e getContentCaptureSession(View view0) {
        if(Build.VERSION.SDK_INT >= 29) {
            ContentCaptureSession contentCaptureSession0 = g.a(view0);
            return contentCaptureSession0 == null ? null : e.toContentCaptureSessionCompat(contentCaptureSession0, view0);
        }
        return null;
    }

    public static void setImportantForContentCapture(View view0, int v) {
        if(Build.VERSION.SDK_INT >= 30) {
            h.a(view0, v);
        }
    }
}

