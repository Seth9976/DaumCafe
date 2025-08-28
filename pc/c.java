package pc;

import B.e;
import android.content.Context;
import net.daum.android.cafe.uploader.UploadContentType;
import net.daum.android.cafe.util.AppStateSender;
import net.daum.android.cafe.util.V;

public final class c extends n {
    public c(Context context0, String s) {
        super(UploadContentType.ATTACH_FILE, s);
    }

    @Override  // pc.n
    public final void d(int v, String s) {
        StringBuilder stringBuilder0 = e.w("", v, "|path=", s, "|size=");
        stringBuilder0.append(V.getFileSize(s));
        AppStateSender.sendUploadError(stringBuilder0.toString());
    }
}

