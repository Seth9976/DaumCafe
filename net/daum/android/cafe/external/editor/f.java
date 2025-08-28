package net.daum.android.cafe.external.editor;

import U7.l;
import android.content.Context;
import android.content.Intent;
import com.kakao.kphotopicker.GalleryPicker;
import com.kakao.kphotopicker.PhotoEditor;
import java.util.List;
import kotlin.jvm.internal.A;

public final class f implements i {
    public static final int $stable = 8;
    public final GalleryPicker a;
    public final long b;

    public f(PhotoEditor photoEditor0) {
        A.checkNotNullParameter(photoEditor0, "photoEditor");
        super();
        this.a = GalleryPicker.INSTANCE;
        this.b = -1L;
        GalleryPicker.INSTANCE.initialize(photoEditor0);
    }

    @Override  // net.daum.android.cafe.external.editor.i
    public List getMediaList(Intent intent0) {
        return this.a.getMediaList(intent0);
    }

    @Override  // net.daum.android.cafe.external.editor.i
    public long getUnlimitedFileSize() {
        return this.b;
    }

    @Override  // net.daum.android.cafe.external.editor.i
    public Intent newIntent(Context context0, int v, int v1, l l0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(l0, "configBuilder");
        return this.a.newIntent(context0, v, v1, l0);
    }

    @Override  // net.daum.android.cafe.external.editor.i
    public Intent newIntent(Context context0, int v, l l0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(l0, "configBuilder");
        return this.a.newIntent(context0, v, l0);
    }
}

