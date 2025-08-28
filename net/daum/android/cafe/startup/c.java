package net.daum.android.cafe.startup;

import cc.a;
import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.activity.homemain.apphome.AppHomeMigrationRepository;
import net.daum.android.cafe.activity.homemain.apphome.AppHomeRepository;
import net.daum.android.cafe.v5.data.repository.U;

public final class c implements b {
    public final e b;
    public final e c;
    public final e d;
    public final e e;
    public final e f;
    public final e g;

    public c(e e0, e e1, e e2, e e3, e e4, e e5) {
        super();
        this.b = e0;
        this.c = e1;
        this.d = e2;
        this.e = e3;
        this.f = e4;
        this.g = e5;
    }

    public static b create(e e0, e e1, e e2, e e3, e e4, e e5) {
        return new c(e0, e1, e2, e3, e4, e5);
    }

    public static void injectAppHomeMigrationRepository(LoginStateInitializer loginStateInitializer0, AppHomeMigrationRepository appHomeMigrationRepository0) {
        loginStateInitializer0.appHomeMigrationRepository = appHomeMigrationRepository0;
    }

    public static void injectAppHomeRepository(LoginStateInitializer loginStateInitializer0, AppHomeRepository appHomeRepository0) {
        loginStateInitializer0.appHomeRepository = appHomeRepository0;
    }

    public static void injectGetExceptionStateUseCase(LoginStateInitializer loginStateInitializer0, a a0) {
        loginStateInitializer0.getExceptionStateUseCase = a0;
    }

    public static void injectGetLastLoginUserIdUseCase(LoginStateInitializer loginStateInitializer0, cc.b b0) {
        loginStateInitializer0.getLastLoginUserIdUseCase = b0;
    }

    public static void injectGetLoginStateChangedUseCase(LoginStateInitializer loginStateInitializer0, cc.c c0) {
        loginStateInitializer0.getLoginStateChangedUseCase = c0;
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((LoginStateInitializer)object0));
    }

    public void injectMembers(LoginStateInitializer loginStateInitializer0) {
        c.injectGetLoginStateChangedUseCase(loginStateInitializer0, ((cc.c)this.b.get()));
        c.injectGetExceptionStateUseCase(loginStateInitializer0, ((a)this.c.get()));
        c.injectGetLastLoginUserIdUseCase(loginStateInitializer0, ((cc.b)this.d.get()));
        c.injectAppHomeRepository(loginStateInitializer0, ((AppHomeRepository)this.e.get()));
        c.injectAppHomeMigrationRepository(loginStateInitializer0, ((AppHomeMigrationRepository)this.f.get()));
        c.injectVisitLogClearRepository(loginStateInitializer0, ((U)this.g.get()));
    }

    public static void injectVisitLogClearRepository(LoginStateInitializer loginStateInitializer0, U u0) {
        loginStateInitializer0.visitLogClearRepository = u0;
    }
}

