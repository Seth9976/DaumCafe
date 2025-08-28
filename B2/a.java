package b2;

import android.content.res.AssetManager;
import com.kakao.kandinsky.core.filter.repository.FilterRepository;
import dagger.internal.b;
import dagger.internal.e;

public final class a implements b {
    public final I7.a a;

    public a(e e0) {
        super();
        this.a = e0;
    }

    @Override  // dagger.internal.b
    public final Object get() {
        return new FilterRepository(((AssetManager)this.a.get()));
    }
}

