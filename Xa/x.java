package Xa;

import Ib.e1;
import Qb.m;
import Qb.z;
import Ya.c;
import android.content.Context;
import android.content.Intent;
import android.text.Spanned;
import android.view.LayoutInflater;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.activity.lock.LockScreenActivity;
import net.daum.android.cafe.image.g;
import net.daum.android.cafe.model.Cafe;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

public final class x implements C {
    public static final int $stable = 8;
    public final B a;

    public x(B b0) {
        A.checkNotNullParameter(b0, "fragment");
        super();
        this.a = b0;
    }

    @Override  // Xa.C
    public void onUpdateData(Object object0) {
        this.a.getBinding().cafeHeader.setVisibility(0);
        this.a.getBinding().selectBtnSearch.setVisibility(0);
        this.a.getBinding().searchableErrorLayout.setVisibility(8);
        c c0 = this.a.r;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            c0 = null;
        }
        c0.setData(object0);
    }

    @Override  // Xa.C
    public void setHasResult(boolean z) {
        B b0 = this.a;
        b0.getBinding().searchableErrorLayout.setVisibility((z ? 8 : 0));
        if(z) {
            b0.getBinding().searchableErrorLayout.hide();
            return;
        }
        b0.getBinding().searchableErrorLayout.show(ErrorLayoutType.NO_RESULT_FILTERED);
    }

    @Override  // Xa.C
    public void setHeaderData(Cafe cafe0) {
        A.checkNotNullParameter(cafe0, "cafe");
        e1 e10 = e1.inflate(LayoutInflater.from(this.a.getContext()));
        A.checkNotNullExpressionValue(e10, "inflate(...)");
        A.checkNotNullExpressionValue(e10.fragmentSearchableSelectBoardHeaderCafeIcon, "fragmentSearchableSelectBoardHeaderCafeIcon");
        A.checkNotNullExpressionValue(e10.fragmentSearchableSelectBoardHeaderCafeName, "fragmentSearchableSelectBoardHeaderCafeName");
        String s = net.daum.android.cafe.image.c.convertImageSize(cafe0.getIconImage(), new g(100, 100).stillImage());
        z z0 = z.Companion.getProfileCircleIcon();
        m.loadBitmap$default(e10.fragmentSearchableSelectBoardHeaderCafeIcon, s, z0, null, null, 12, null);
        Spanned spanned0 = cafe0.getEscapedGrpname();
        e10.fragmentSearchableSelectBoardHeaderCafeName.setText(spanned0);
        this.a.getBinding().cafeHeader.setVisibility(0);
        this.a.getBinding().cafeHeader.removeAllViews();
        this.a.getBinding().cafeHeader.addView(e10.getRoot());
    }

    @Override  // Xa.C
    public void setLoadingProgress(boolean z) {
        B b0 = this.a;
        if(z) {
            b0.getBinding().searchableProgress.show();
            return;
        }
        b0.getBinding().searchableProgress.hide();
    }

    @Override  // Xa.C
    public void showErrorLayout(ErrorLayoutType errorLayoutType0) {
        A.checkNotNullParameter(errorLayoutType0, "errorLayoutType");
        this.a.getBinding().cafeHeader.setVisibility(8);
        this.a.getBinding().selectBtnSearch.setVisibility(8);
        this.a.getBinding().searchableProgress.hide();
        this.a.getBinding().searchableErrorLayout.setVisibility(0);
        this.a.getBinding().searchableErrorLayout.show(errorLayoutType0);
    }

    @Override  // Xa.C
    public void unLockLongTimeNoVisit(String s) {
        Context context0 = this.a.getContext();
        Intent intent0 = LockScreenActivity.Companion.getRestIntentNotiKeyword(context0, s, 0x64000000);
        this.a.startActivityForResult(intent0, RequestCode.UNLOCK_REST_USER.getCode());
    }
}

