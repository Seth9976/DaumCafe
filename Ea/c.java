package ea;

import Ib.A1;
import Q9.f;
import Qb.m;
import android.content.Context;
import android.graphics.drawable.Animatable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.z1;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.image.ImageViewerItem;
import net.daum.android.cafe.util.setting.SettingManager;

public final class c extends z1 {
    public static final int $stable;
    public static final b Companion;
    public final A1 b;
    public Animatable c;

    static {
        c.Companion = new b(null);
        c.$stable = 8;
    }

    public c(A1 a10, s s0) {
        super(a10.getRoot());
        this.b = a10;
    }

    public final void a() {
        A.checkNotNullExpressionValue(this.b.progressBar, "progressBar");
        this.b.progressBar.setVisibility(8);
        ConstraintLayout constraintLayout0 = this.b.errorLayout.getRoot();
        A.checkNotNullExpressionValue(constraintLayout0, "getRoot(...)");
        constraintLayout0.setVisibility(0);
    }

    public final void clearThenBind(ImageViewerItem imageViewerItem0) {
        A.checkNotNullParameter(imageViewerItem0, "item");
        Animatable animatable0 = this.c;
        if(animatable0 != null) {
            animatable0.stop();
        }
        this.c = null;
        A.checkNotNullExpressionValue(this.b.pinchImageView, "pinchImageView");
        m.clearImage(this.b.pinchImageView);
        A.checkNotNullExpressionValue(this.b.pinchPhotoView, "pinchPhotoView");
        m.clearImage(this.b.pinchPhotoView);
        A.checkNotNullExpressionValue(this.b.pinchImageView, "pinchImageView");
        this.b.pinchImageView.setVisibility(8);
        A.checkNotNullExpressionValue(this.b.pinchPhotoView, "pinchPhotoView");
        this.b.pinchPhotoView.setVisibility(8);
        ConstraintLayout constraintLayout0 = this.b.errorLayout.getRoot();
        A.checkNotNullExpressionValue(constraintLayout0, "getRoot(...)");
        constraintLayout0.setVisibility(8);
        A.checkNotNullExpressionValue(this.b.progressBar, "progressBar");
        this.b.progressBar.setVisibility(8);
        this.b.progressBar.setProgress(0);
        String s = SettingManager.isOriginalImageSetting() ? imageViewerItem0.getOriginURL() : imageViewerItem0.getImageURL();
        A.checkNotNullExpressionValue(this.b.progressBar, "progressBar");
        this.b.progressBar.setVisibility(0);
        Context context0 = this.itemView.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        m.loadImage$default(context0, s, null, new f(1, this, s), new a(this, 0), new a(this, 1), 2, null);
    }
}

