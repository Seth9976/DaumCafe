package net.daum.android.cafe.activity.photo;

import android.content.Intent;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import net.daum.android.cafe.activity.cafe.menu.view.a;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.external.editor.KeditorServiceDomain;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u0014\u001A\u00020\u0011H\u0002R\u001E\u0010\u0004\u001A\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"Lnet/daum/android/cafe/activity/photo/PickPhotoActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "<init>", "()V", "pickPhotoProcessorFactory", "Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor$Factory;", "getPickPhotoProcessorFactory", "()Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor$Factory;", "setPickPhotoProcessorFactory", "(Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor$Factory;)V", "pickPhotoProcessor", "Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor;", "getPickPhotoProcessor", "()Lnet/daum/android/cafe/activity/photo/PickPhotoProcessor;", "pickPhotoProcessor$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "startPickPhoto", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PickPhotoActivity extends g {
    public static final int $stable = 8;
    public t pickPhotoProcessorFactory;
    public final l x;

    public PickPhotoActivity() {
        super();
        this.x = n.lazy(new a(this, 5));
    }

    public final t getPickPhotoProcessorFactory() {
        t t0 = this.pickPhotoProcessorFactory;
        if(t0 != null) {
            return t0;
        }
        A.throwUninitializedPropertyAccessException("pickPhotoProcessorFactory");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.photo.g
    public final void onCreate(Bundle bundle0) {
        KeditorServiceDomain keditorServiceDomain0;
        float f;
        boolean z;
        super.onCreate(bundle0);
        ((w)this.x.getValue()).setPickPhotoResultListener(new i(this));
        Object object0 = this.x.getValue();
        Intent intent0 = this.getIntent();
        if(intent0 == null) {
            z = false;
        }
        else {
            Bundle bundle1 = intent0.getExtras();
            z = bundle1 == null ? false : bundle1.getBoolean("resize");
        }
        Intent intent1 = this.getIntent();
        if(intent1 == null) {
            f = -1.0f;
        }
        else {
            Bundle bundle2 = intent1.getExtras();
            f = bundle2 == null ? -1.0f : bundle2.getFloat("cropRatio");
        }
        Intent intent2 = this.getIntent();
        if(intent2 == null) {
            keditorServiceDomain0 = null;
        }
        else {
            Bundle bundle3 = intent2.getExtras();
            keditorServiceDomain0 = bundle3 == null ? null : ((KeditorServiceDomain)y.getSerializableCompat(bundle3, "service_domain", KeditorServiceDomain.class));
        }
        w.startPickPhoto$default(((w)object0), 0, 0, keditorServiceDomain0, z, f, null, 35, null);
    }

    public final void setPickPhotoProcessorFactory(t t0) {
        A.checkNotNullParameter(t0, "<set-?>");
        this.pickPhotoProcessorFactory = t0;
    }
}

