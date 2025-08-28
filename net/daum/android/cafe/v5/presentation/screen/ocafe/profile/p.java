package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.activity.photo.t;

public final class p implements b {
    public final e b;

    public p(e e0) {
        super();
        this.b = e0;
    }

    public static b create(e e0) {
        return new p(e0);
    }

    @Override  // h7.b
    public void injectMembers(Object object0) {
        this.injectMembers(((OcafeProfileCreateOrEditFragment)object0));
    }

    public void injectMembers(OcafeProfileCreateOrEditFragment ocafeProfileCreateOrEditFragment0) {
        p.injectPickPhotoProcessorFactory(ocafeProfileCreateOrEditFragment0, ((t)this.b.get()));
    }

    public static void injectPickPhotoProcessorFactory(OcafeProfileCreateOrEditFragment ocafeProfileCreateOrEditFragment0, t t0) {
        ocafeProfileCreateOrEditFragment0.pickPhotoProcessorFactory = t0;
    }
}

