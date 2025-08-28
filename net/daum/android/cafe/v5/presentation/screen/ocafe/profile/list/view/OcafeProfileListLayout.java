package net.daum.android.cafe.v5.presentation.screen.ocafe.profile.list.view;

import Aa.b;
import Ib.Q1;
import Qb.m;
import Qb.z;
import U7.l;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.v5.presentation.model.OcafeProfile;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000E\u0010\u0014\u001A\u00020\u000F2\u0006\u0010\u0015\u001A\u00020\u000ER\u000E\u0010\n\u001A\u00020\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\f\u001A\u0010\u0012\u0004\u0012\u00020\u000E\u0012\u0004\u0012\u00020\u000F\u0018\u00010\rX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/ocafe/profile/list/view/OcafeProfileListLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lnet/daum/android/cafe/databinding/ItemOcafeProfileListBinding;", "onClick", "Lkotlin/Function1;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeProfile;", "", "getOnClick", "()Lkotlin/jvm/functions/Function1;", "setOnClick", "(Lkotlin/jvm/functions/Function1;)V", "bind", "item", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafeProfileListLayout extends ConstraintLayout {
    public static final int $stable = 8;
    public final Q1 b;
    public l c;

    public OcafeProfileListLayout(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public OcafeProfileListLayout(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public OcafeProfileListLayout(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        Q1 q10 = Q1.inflate(LayoutInflater.from(context0), this, true);
        A.checkNotNullExpressionValue(q10, "inflate(...)");
        this.b = q10;
    }

    public OcafeProfileListLayout(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final void bind(OcafeProfile ocafeProfile0) {
        A.checkNotNullParameter(ocafeProfile0, "item");
        A.checkNotNullExpressionValue(this.b.sivImage, "sivImage");
        String s = ocafeProfile0.getImage().getSmall();
        z z0 = z.Companion.getBorderCropKeepRatio().placeholder(S0.image_default);
        m.loadImage$default(this.b.sivImage, s, z0, null, null, null, 28, null);
        this.b.tvName.setText(ocafeProfile0.getNickname());
        boolean z1 = ocafeProfile0.getIntroduction().length() > 0;
        ViewKt.setVisibleOrGone(this.b.tvIntroduction, z1);
        this.b.tvIntroduction.setText(ocafeProfile0.getIntroduction());
        ConstraintLayout constraintLayout0 = this.b.getRoot();
        A.checkNotNullExpressionValue(constraintLayout0, "getRoot(...)");
        ViewKt.onClick$default(constraintLayout0, 0L, 0, false, false, false, new b(19, this, ocafeProfile0), 0x1F, null);
    }

    public final l getOnClick() {
        return this.c;
    }

    public final void setOnClick(l l0) {
        this.c = l0;
    }
}

