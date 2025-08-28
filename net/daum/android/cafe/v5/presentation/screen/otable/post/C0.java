package net.daum.android.cafe.v5.presentation.screen.otable.post;

import Mc.j;
import Qc.c;
import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.A;

public final class c0 implements b {
    public final e b;
    public final e c;
    public final e d;
    public final e e;
    public final e f;

    public c0(e e0, e e1, e e2, e e3, e e4) {
        super();
        this.b = e0;
        this.c = e1;
        this.d = e2;
        this.e = e3;
        this.f = e4;
    }

    public static b create(e e0, e e1, e e2, e e3, e e4) {
        return new c0(e0, e1, e2, e3, e4);
    }

    public static void injectFactory(OtablePostFragment otablePostFragment0, A a0) {
        otablePostFragment0.factory = a0;
    }

    public static void injectMainTabBarController(OtablePostFragment otablePostFragment0, MainTabBarController mainTabBarController0) {
        otablePostFragment0.mainTabBarController = mainTabBarController0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((OtablePostFragment)object0));
    }

    public void injectMembers(OtablePostFragment otablePostFragment0) {
        c0.injectProfileUpdateEventBus(otablePostFragment0, ((j)this.b.get()));
        c0.injectFactory(otablePostFragment0, ((A)this.c.get()));
        c0.injectMainTabBarController(otablePostFragment0, ((MainTabBarController)this.d.get()));
        c0.injectPostUpdateEventBus(otablePostFragment0, ((Qc.e)this.e.get()));
        c0.injectOtableEventBus(otablePostFragment0, ((c)this.f.get()));
    }

    public static void injectOtableEventBus(OtablePostFragment otablePostFragment0, c c0) {
        otablePostFragment0.otableEventBus = c0;
    }

    public static void injectPostUpdateEventBus(OtablePostFragment otablePostFragment0, Qc.e e0) {
        otablePostFragment0.postUpdateEventBus = e0;
    }

    public static void injectProfileUpdateEventBus(OtablePostFragment otablePostFragment0, j j0) {
        otablePostFragment0.profileUpdateEventBus = j0;
    }
}

