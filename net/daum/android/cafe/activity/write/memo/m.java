package net.daum.android.cafe.activity.write.memo;

import com.kakao.kphotopicker.PhotoEditor;
import dagger.internal.e;
import h7.b;

public final class m implements b {
    public final e b;

    public m(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new m(e0);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((WriteMemoActivity)object0));
    }

    public void injectMembers(WriteMemoActivity writeMemoActivity0) {
        m.injectPhotoEditor(writeMemoActivity0, ((PhotoEditor)this.b.get()));
    }

    public static void injectPhotoEditor(WriteMemoActivity writeMemoActivity0, PhotoEditor photoEditor0) {
        writeMemoActivity0.photoEditor = photoEditor0;
    }
}

