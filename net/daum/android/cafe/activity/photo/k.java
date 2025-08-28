package net.daum.android.cafe.activity.photo;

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
        this.injectMembers(((PickPhotoActivity)object0));
    }

    public void injectMembers(PickPhotoActivity pickPhotoActivity0) {
        k.injectPickPhotoProcessorFactory(pickPhotoActivity0, ((t)this.b.get()));
    }

    public static void injectPickPhotoProcessorFactory(PickPhotoActivity pickPhotoActivity0, t t0) {
        pickPhotoActivity0.pickPhotoProcessorFactory = t0;
    }
}

