package v9;

import android.content.Context;
import android.util.AttributeSet;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.model.CafeDataModel;
import w9.c;

public abstract class a extends c implements w {
    public static final int $stable = 8;

    public a(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public a(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public a(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
    }

    public a(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    @Override  // w9.c
    public abstract int getUnfoldHeight();

    @Override  // v9.w
    public abstract void onChangedOffset(float arg1);

    public abstract void onPause();

    public abstract void onResume();

    public abstract void onUpdateData(CafeDataModel arg1);

    public abstract void refreshBannerAd();

    @Override  // w9.c
    public abstract void showFoldContent();

    @Override  // w9.c
    public abstract void showUnfoldContent();
}

