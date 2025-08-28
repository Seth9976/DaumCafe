package net.daum.android.cafe.activity.photo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.editor.KeditorServiceDomain;
import net.daum.android.cafe.uploader.UploadContentType;

public final class m {
    public static final int $stable;
    public static final l Companion;
    public final Bundle a;

    static {
        m.Companion = new l(null);
        m.$stable = 8;
    }

    public m() {
        super();
        this.a = new Bundle();
    }

    public static final m builder() {
        return m.Companion.builder();
    }

    public final m cropRatio(float f) {
        this.a.putFloat("cropRatio", f);
        return this;
    }

    public final m needResize() {
        this.a.putBoolean("resize", true);
        return this;
    }

    public final m needUpload(String s, UploadContentType uploadContentType0, String s1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(uploadContentType0, "type");
        A.checkNotNullParameter(s1, "target");
        this.a.putString("grpCode", s);
        this.a.putString("uploadType", uploadContentType0.name());
        this.a.putString("target", s1);
        return this;
    }

    public final Intent newIntent(Context context0, KeditorServiceDomain keditorServiceDomain0) {
        A.checkNotNullParameter(context0, "context");
        Intent intent0 = new Intent(context0, PickPhotoActivity.class);
        intent0.putExtras(this.a);
        if(keditorServiceDomain0 != null) {
            intent0.putExtra("service_domain", keditorServiceDomain0);
        }
        return intent0;
    }

    public static Intent newIntent$default(m m0, Context context0, KeditorServiceDomain keditorServiceDomain0, int v, Object object0) {
        if((v & 2) != 0) {
            keditorServiceDomain0 = null;
        }
        return m0.newIntent(context0, keditorServiceDomain0);
    }

    public final void startActivity(Activity activity0, int v) {
        A.checkNotNullParameter(activity0, "activity");
        Intent intent0 = new Intent(activity0, PickPhotoActivity.class);
        intent0.putExtras(this.a);
        activity0.startActivityForResult(intent0, v);
    }
}

