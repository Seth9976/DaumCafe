package net.daum.android.cafe.v5.presentation.screen.otable.write;

import com.kakao.kphotopicker.PhotoEditor;
import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.external.editor.i;

public final class u implements b {
    public final e b;
    public final e c;

    public u(e e0, e e1) {
        super();
        this.b = e0;
        this.c = e1;
    }

    public static b create(e e0, e e1) {
        return new u(e0, e1);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((OtableWriteActivity)object0));
    }

    public void injectMembers(OtableWriteActivity otableWriteActivity0) {
        u.injectPhotoEditor(otableWriteActivity0, ((PhotoEditor)this.b.get()));
        u.injectPhotoPicker(otableWriteActivity0, ((i)this.c.get()));
    }

    public static void injectPhotoEditor(OtableWriteActivity otableWriteActivity0, PhotoEditor photoEditor0) {
        otableWriteActivity0.photoEditor = photoEditor0;
    }

    public static void injectPhotoPicker(OtableWriteActivity otableWriteActivity0, i i0) {
        otableWriteActivity0.photoPicker = i0;
    }
}

