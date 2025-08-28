package net.daum.android.cafe.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.ImageView.ScaleType;
import androidx.appcompat.widget.AppCompatImageButton;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.b1;
import net.daum.android.cafe.extension.j;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.Subscribed;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.UnSubscribed;
import net.daum.android.cafe.favorite.FavoriteState.None;
import net.daum.android.cafe.favorite.FavoriteState;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ$\u0010\u0013\u001A\u00020\u00142\b\b\u0003\u0010\u0015\u001A\u00020\u00072\b\b\u0003\u0010\u0016\u001A\u00020\u00072\b\b\u0003\u0010\u0017\u001A\u00020\u0007R$\u0010\n\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\u000B@FX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000FR\u000E\u0010\u0010\u001A\u00020\u0007X\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u0011\u001A\u00020\u0007X\u0082\u000E¢\u0006\u0002\n\u0000R\u000E\u0010\u0012\u001A\u00020\u0007X\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lnet/daum/android/cafe/widget/FavoriteButton;", "Landroidx/appcompat/widget/AppCompatImageButton;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "state", "Lnet/daum/android/cafe/favorite/FavoriteState;", "getState", "()Lnet/daum/android/cafe/favorite/FavoriteState;", "setState", "(Lnet/daum/android/cafe/favorite/FavoriteState;)V", "resourceIdNo", "resourceIdYes", "resourceIdSubscribe", "setResourceId", "", "no", "yes", "subscribe", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class FavoriteButton extends AppCompatImageButton {
    public static final int $stable = 8;
    public FavoriteState e;
    public int f;
    public int g;
    public int h;

    public FavoriteButton(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public FavoriteButton(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public FavoriteButton(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.e = None.INSTANCE;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, b1.FavoriteButton);
        A.checkNotNullExpressionValue(typedArray0, "obtainStyledAttributes(...)");
        this.f = typedArray0.getResourceId(b1.FavoriteButton_drawable_no, S0.ic_24_favorite_off);
        this.g = typedArray0.getResourceId(b1.FavoriteButton_drawable_yes, S0.ic_24_favorite_on);
        this.h = typedArray0.getResourceId(b1.FavoriteButton_drawable_subscribe, S0.ic_24_alarm_on);
        typedArray0.recycle();
        this.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.setSoundEffectsEnabled(false);
        j.applyAccessibilityInfo$default(this, G.getOrCreateKotlinClass(Button.class), null, null, null, null, null, 62, null);
    }

    public FavoriteButton(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    public final FavoriteState getState() {
        return this.e;
    }

    public final void setResourceId(int v, int v1, int v2) {
        this.f = v;
        this.g = v1;
        this.h = v2;
    }

    public static void setResourceId$default(FavoriteButton favoriteButton0, int v, int v1, int v2, int v3, Object object0) {
        if((v3 & 1) != 0) {
            v = S0.ic_24_favorite_off;
        }
        if((v3 & 2) != 0) {
            v1 = S0.ic_24_favorite_on;
        }
        if((v3 & 4) != 0) {
            v2 = S0.ic_24_alarm_on;
        }
        favoriteButton0.setResourceId(v, v1, v2);
    }

    public final void setState(FavoriteState favoriteState0) {
        String s;
        A.checkNotNullParameter(favoriteState0, "state");
        this.e = favoriteState0;
        if(A.areEqual(favoriteState0, None.INSTANCE)) {
            this.setImageResource(this.f);
            s = this.getContext().getString(Z0.FavoriteButton_no_content_description);
        }
        else if(A.areEqual(favoriteState0, UnSubscribed.INSTANCE)) {
            this.setImageResource(this.g);
            s = this.getContext().getString(Z0.FavoriteButton_yes_content_description);
        }
        else if(A.areEqual(favoriteState0, Subscribed.INSTANCE)) {
            this.setImageResource(this.h);
            s = this.getContext().getString(Z0.FavoriteButton_subscribe_content_description);
        }
        else {
            throw new NoWhenBranchMatchedException();
        }
        this.setContentDescription(s);
    }
}

