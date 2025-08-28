package net.daum.android.cafe.v5.presentation.screen.otable.details.modify;

import dagger.internal.e;
import h7.b;
import net.daum.android.cafe.activity.photo.t;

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
        this.injectMembers(((OtableModifyFragment)object0));
    }

    public void injectMembers(OtableModifyFragment otableModifyFragment0) {
        k.injectPickPhotoProcessorFactory(otableModifyFragment0, ((t)this.b.get()));
    }

    public static void injectPickPhotoProcessorFactory(OtableModifyFragment otableModifyFragment0, t t0) {
        otableModifyFragment0.pickPhotoProcessorFactory = t0;
    }
}

