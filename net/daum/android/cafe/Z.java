package net.daum.android.cafe;

import android.app.Service;
import k7.d;

public final class z implements D0 {
    public Service a;

    @Override  // net.daum.android.cafe.D0
    public d build() {
        return this.build();
    }

    public E0 build() {
        dagger.internal.d.checkBuilderRequirement(this.a, Service.class);
        return new A();  // 初始化器: Lnet/daum/android/cafe/E0;-><init>()V
    }

    @Override  // net.daum.android.cafe.D0
    public n7.d service(Service service0) {
        return this.service(service0);
    }

    public z service(Service service0) {
        this.a = (Service)dagger.internal.d.checkNotNull(service0);
        return this;
    }
}

