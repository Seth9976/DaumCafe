package net.daum.android.cafe.v5.di;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.kakao.kphotopicker.PhotoEditor;
import dagger.internal.b;
import dagger.internal.d;
import dagger.internal.e;
import net.daum.android.cafe.v5.domain.feature.o;

public final class f implements b {
    public final e a;
    public final e b;

    public f(e e0, e e1) {
        super();
        this.a = e0;
        this.b = e1;
    }

    public static f create(e e0, e e1) {
        return new f(e0, e1);
    }

    public PhotoEditor get() {
        return f.providePhotoEditor(((LifecycleCoroutineScope)this.a.get()), ((o)this.b.get()));
    }

    @Override  // dagger.internal.b
    public Object get() {
        return this.get();
    }

    public static PhotoEditor providePhotoEditor(LifecycleCoroutineScope lifecycleCoroutineScope0, o o0) {
        return (PhotoEditor)d.checkNotNullFromProvides(a.INSTANCE.providePhotoEditor(lifecycleCoroutineScope0, o0));
    }
}

