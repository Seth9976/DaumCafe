package net.daum.android.cafe;

import androidx.fragment.app.O;
import net.daum.android.cafe.activity.photo.H;
import net.daum.android.cafe.activity.photo.di.a;
import net.daum.android.cafe.activity.photo.di.d;
import net.daum.android.cafe.activity.photo.t;
import net.daum.android.cafe.activity.photo.w;
import net.daum.android.cafe.activity.photo.x;
import net.daum.android.cafe.activity.photo.y;
import net.daum.android.cafe.external.editor.i;
import vb.b;

public final class g implements t {
    public final j a;

    public g(j j0) {
        super();
        this.a = j0;
    }

    @Override  // net.daum.android.cafe.activity.photo.t
    public w create(H h0) {
        w w0 = x.newInstance(((O)this.a.b.o.get()), h0);
        y.injectPhotoPicker(w0, ((i)this.a.b.q.get()));
        y.injectPhotoUploaderFactory(w0, ((d)this.a.b.r.get()));
        y.injectCafePickPhotoUploaderFactory(w0, ((a)this.a.b.s.get()));
        y.injectBitmapUtil(w0, ((b)this.a.b.b.B.get()));
        return w0;
    }
}

