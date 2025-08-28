package net.daum.android.cafe.v5.presentation.screen.home.create;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.v5.presentation.screen.ocafe.y;

public final class f implements b {
    public final e b;

    public f(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new f(e0);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((CreateGuideFragment)object0));
    }

    public void injectMembers(CreateGuideFragment createGuideFragment0) {
        f.injectUserStatusEventCollector(createGuideFragment0, ((y)this.b.get()));
    }

    public static void injectUserStatusEventCollector(CreateGuideFragment createGuideFragment0, y y0) {
        createGuideFragment0.userStatusEventCollector = y0;
    }
}

