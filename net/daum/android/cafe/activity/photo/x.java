package net.daum.android.cafe.activity.photo;

import androidx.fragment.app.O;
import dagger.internal.e;
import net.daum.android.cafe.activity.photo.di.a;
import net.daum.android.cafe.activity.photo.di.d;
import net.daum.android.cafe.external.editor.i;
import vb.b;

public final class x {
    public final e a;
    public final e b;
    public final e c;
    public final e d;
    public final e e;

    public x(e e0, e e1, e e2, e e3, e e4) {
        super();
        this.a = e0;
        this.b = e1;
        this.c = e2;
        this.d = e3;
        this.e = e4;
    }

    public static x create(e e0, e e1, e e2, e e3, e e4) {
        return new x(e0, e1, e2, e3, e4);
    }

    public w get(H h0) {
        w w0 = x.newInstance(((O)this.a.get()), h0);
        y.injectPhotoPicker(w0, ((i)this.b.get()));
        y.injectPhotoUploaderFactory(w0, ((d)this.c.get()));
        y.injectCafePickPhotoUploaderFactory(w0, ((a)this.d.get()));
        y.injectBitmapUtil(w0, ((b)this.e.get()));
        return w0;
    }

    public static w newInstance(O o0, H h0) {
        return new w(o0, h0);
    }
}

