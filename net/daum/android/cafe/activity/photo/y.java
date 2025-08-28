package net.daum.android.cafe.activity.photo;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.activity.photo.di.a;
import net.daum.android.cafe.activity.photo.di.d;
import net.daum.android.cafe.external.editor.i;

public final class y implements b {
    public final e b;
    public final e c;
    public final e d;
    public final e e;

    public y(e e0, e e1, e e2, e e3) {
        super();
        this.b = e0;
        this.c = e1;
        this.d = e2;
        this.e = e3;
    }

    public static b create(e e0, e e1, e e2, e e3) {
        return new y(e0, e1, e2, e3);
    }

    public static void injectBitmapUtil(w w0, vb.b b0) {
        w0.bitmapUtil = b0;
    }

    public static void injectCafePickPhotoUploaderFactory(w w0, a a0) {
        w0.cafePickPhotoUploaderFactory = a0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((w)object0));
    }

    public void injectMembers(w w0) {
        y.injectPhotoPicker(w0, ((i)this.b.get()));
        y.injectPhotoUploaderFactory(w0, ((d)this.c.get()));
        y.injectCafePickPhotoUploaderFactory(w0, ((a)this.d.get()));
        y.injectBitmapUtil(w0, ((vb.b)this.e.get()));
    }

    public static void injectPhotoPicker(w w0, i i0) {
        w0.photoPicker = i0;
    }

    public static void injectPhotoUploaderFactory(w w0, d d0) {
        w0.photoUploaderFactory = d0;
    }
}

