package net.daum.android.cafe.activity.profile;

import La.a;
import La.b;
import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.RequestResult;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class i implements l {
    public final int b;
    public final ProfileActivityViewModel c;

    public i(ProfileActivityViewModel profileActivityViewModel0, int v) {
        this.b = v;
        this.c = profileActivityViewModel0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        ProfileActivityViewModel profileActivityViewModel0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((RequestResult)object0), "it");
                profileActivityViewModel0.A.setValue(b.INSTANCE);
                ProfileActivityViewModel.loadProfile$default(profileActivityViewModel0, false, 1, null);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                a a0 = new a(((Throwable)object0));
                profileActivityViewModel0.A.setValue(a0);
                profileActivityViewModel0.setShowProgressLayout(false);
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((ErrorLayoutType)object0), "it");
                profileActivityViewModel0.x.setValue(((ErrorLayoutType)object0));
                profileActivityViewModel0.setShowProgressLayout(false);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNull(((Boolean)object0));
                profileActivityViewModel0.setShowProgressLayout(((Boolean)object0).booleanValue());
                return L.INSTANCE;
            }
        }
    }
}

