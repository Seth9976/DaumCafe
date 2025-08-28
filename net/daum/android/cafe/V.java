package net.daum.android.cafe;

import dagger.internal.a;
import dagger.internal.e;
import net.daum.android.cafe.v5.di.components.homemain.d;

public final class v extends A0 {
    public final e a;

    public v(F f0) {
        super();
        this.a = a.provider(new u());  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // net.daum.android.cafe.A0
    public d viewModelStoreOwner() {
        return (d)this.a.get();
    }
}

