package net.daum.android.cafe.v5.di;

import K8.c;
import android.app.Activity;
import androidx.lifecycle.F;
import androidx.lifecycle.G;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.kakao.kphotopicker.PhotoEditor;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.external.editor.e;
import net.daum.android.cafe.external.editor.f;
import net.daum.android.cafe.external.editor.i;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.domain.feature.o;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity;
import net.daum.android.cafe.v5.presentation.screen.ocafe.y;

public final class a {
    public static final int $stable;
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final c provideAddfileDownloadHelper() {
        return new c();
    }

    public final LifecycleCoroutineScope provideLifecycleScope(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        return G.getLifecycleScope(((F)activity0));
    }

    public final y provideOcafeUserStatusEventCollector(Activity activity0, OcafeUserStatusController ocafeUserStatusController0) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(ocafeUserStatusController0, "ocafeUserStatusController");
        return new y(((CafeNewBaseAppCompatActivity)activity0), ocafeUserStatusController0);
    }

    public final PhotoEditor providePhotoEditor(LifecycleCoroutineScope lifecycleCoroutineScope0, o o0) {
        A.checkNotNullParameter(lifecycleCoroutineScope0, "scope");
        A.checkNotNullParameter(o0, "signatureFeature");
        return new e(lifecycleCoroutineScope0, o0);
    }

    public final i providePhotoPicker(PhotoEditor photoEditor0) {
        A.checkNotNullParameter(photoEditor0, "photoEditor");
        return new f(photoEditor0);
    }
}

