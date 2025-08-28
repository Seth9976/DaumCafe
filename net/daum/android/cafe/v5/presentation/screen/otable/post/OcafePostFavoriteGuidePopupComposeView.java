package net.daum.android.cafe.v5.presentation.screen.otable.post;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.OvershootInterpolator;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.internal.b;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.a;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.util.z0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001F2\u00020\u0001:\u0002\u001E\u001FB\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0019\u001A\u00020\u001AJ\u0006\u0010\u001B\u001A\u00020\u001AJ\r\u0010\u001C\u001A\u00020\u001AH\u0017¢\u0006\u0002\u0010\u001DR\u001C\u0010\n\u001A\u0004\u0018\u00010\u000BX\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000FR+\u0010\u0012\u001A\u00020\u00112\u0006\u0010\u0010\u001A\u00020\u00118F@FX\u0086\u008E\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001A\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OcafePostFavoriteGuidePopupComposeView;", "Landroidx/compose/ui/platform/AbstractComposeView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "listener", "Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OcafePostFavoriteGuidePopupComposeView$Listener;", "getListener", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OcafePostFavoriteGuidePopupComposeView$Listener;", "setListener", "(Lnet/daum/android/cafe/v5/presentation/screen/otable/post/OcafePostFavoriteGuidePopupComposeView$Listener;)V", "<set-?>", "", "tableName", "getTableName", "()Ljava/lang/String;", "setTableName", "(Ljava/lang/String;)V", "tableName$delegate", "Landroidx/compose/runtime/MutableState;", "setVisibleWithAnimation", "", "setGoneWithAnimation", "Content", "(Landroidx/compose/runtime/Composer;I)V", "Listener", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OcafePostFavoriteGuidePopupComposeView extends a {
    public static final int $stable;
    public static final h Companion;
    public i j;
    public final D0 k;
    public static final float l;

    static {
        OcafePostFavoriteGuidePopupComposeView.Companion = new h(null);
        OcafePostFavoriteGuidePopupComposeView.$stable = 8;
        OcafePostFavoriteGuidePopupComposeView.l = (float)z0.dp2px(0xA2);
    }

    public OcafePostFavoriteGuidePopupComposeView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public OcafePostFavoriteGuidePopupComposeView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public OcafePostFavoriteGuidePopupComposeView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.setElevation(this.getResources().getDimension(R0.cardview_elevation));
        this.k = S1.mutableStateOf$default("", null, 2, null);
    }

    public OcafePostFavoriteGuidePopupComposeView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    @Override  // androidx.compose.ui.platform.a
    public void Content(o o0, int v) {
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(0x46E770DD);
        if((((v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            ud.i.CafeTheme(false, false, b.rememberComposableLambda(-1449367106, true, new f(this, 0), o1, 54), o1, 0x180, 3);
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new net.daum.android.cafe.v5.presentation.screen.otable.home.latest.o(this, v, 2));
        }
    }

    public final i getListener() {
        return this.j;
    }

    public final String getTableName() {
        return (String)this.k.getValue();
    }

    public final void setGoneWithAnimation() {
        if(ViewKt.isVisible(this)) {
            this.animate().translationY(OcafePostFavoriteGuidePopupComposeView.l).setInterpolator(new OvershootInterpolator()).setDuration(300L).setListener(new j(this)).start();
        }
    }

    public final void setListener(i i0) {
        this.j = i0;
    }

    public final void setTableName(String s) {
        A.checkNotNullParameter(s, "<set-?>");
        this.k.setValue(s);
    }

    public final void setVisibleWithAnimation() {
        this.setVisibility(0);
        this.setTranslationY(OcafePostFavoriteGuidePopupComposeView.l);
        this.animate().translationY(0.0f).setDuration(300L).setInterpolator(new OvershootInterpolator()).start();
    }
}

