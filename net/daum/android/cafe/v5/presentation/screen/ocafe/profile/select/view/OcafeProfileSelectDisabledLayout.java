package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.select.view;

import Ib.T1;
import Qb.m;
import Qb.z;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007\u0012\b\b\u0002\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000E\u0010\r\u001A\u00020\u000E2\u0006\u0010\u000F\u001A\u00020\u0010R\u000E\u0010\u000B\u001A\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/select/view/OcafeProfileSelectDisabledLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "binding", "Lnet/daum/android/cafe/databinding/ItemOcafeProfileSelectPublicBinding;", "bind", "", "item", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileSelectDisabledLayout extends ConstraintLayout {
    public static final int $stable = 8;
    public final T1 b;

    public OcafeProfileSelectDisabledLayout(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 0, 14, null);
    }

    public OcafeProfileSelectDisabledLayout(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 0, 12, null);
    }

    public OcafeProfileSelectDisabledLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, v, 0, 8, null);
    }

    public OcafeProfileSelectDisabledLayout(Context context0, AttributeSet attributeSet0, int v, int v1) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v, v1);
        T1 t10 = T1.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(t10, "inflate(...)");
        this.b = t10;
    }

    public OcafeProfileSelectDisabledLayout(Context context0, AttributeSet attributeSet0, int v, int v1, int v2, s s0) {
        if((v2 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v2 & 4) != 0) {
            v = 0;
        }
        if((v2 & 8) != 0) {
            v1 = 0;
        }
        this(context0, attributeSet0, v, v1);
    }

    public final void bind(OcafeProfile ocafeProfile0) {
        A.checkNotNullParameter(ocafeProfile0, "item");
        A.checkNotNullExpressionValue(this.b.sivImage, "sivImage");
        String s = ocafeProfile0.getImage().getSmall();
        z z0 = z.Companion.getBorderCropKeepRatio().placeholder(S0.image_default);
        m.loadImage$default(this.b.sivImage, s, z0, null, null, null, 28, null);
        this.b.tvName.setText(ocafeProfile0.getNickname());
    }
}

