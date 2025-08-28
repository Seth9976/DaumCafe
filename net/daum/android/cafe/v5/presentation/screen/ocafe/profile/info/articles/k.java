package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.info.articles;

import dagger.internal.e;
import h7.b;

public final class k implements b {
    public final e b;

    public k(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new k(e0);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((OcafeProfilePostsFragment)object0));
    }

    public void injectMembers(OcafeProfilePostsFragment ocafeProfilePostsFragment0) {
        k.injectPostUpdateEventBus(ocafeProfilePostsFragment0, ((Qc.e)this.b.get()));
    }

    public static void injectPostUpdateEventBus(OcafeProfilePostsFragment ocafeProfilePostsFragment0, Qc.e e0) {
        ocafeProfilePostsFragment0.postUpdateEventBus = e0;
    }
}

