package net.daum.android.cafe.v5.di;

import com.kakao.kphotopicker.PhotoEditor;
import dagger.internal.b;
import dagger.internal.d;
import dagger.internal.e;
import net.daum.android.cafe.external.editor.i;

public final class g implements b {
    public final e a;

    public g(e e0) {
        super();
        this.a = e0;
    }

    public static g create(e e0) {
        return new g(e0);
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public i get() {
        return g.providePhotoPicker(((PhotoEditor)this.a.get()));
    }

    public static i providePhotoPicker(PhotoEditor photoEditor0) {
        return (i)d.checkNotNullFromProvides(a.INSTANCE.providePhotoPicker(photoEditor0));
    }
}

