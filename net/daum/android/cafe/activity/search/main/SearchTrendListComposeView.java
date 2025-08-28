package net.daum.android.cafe.activity.search.main;

import Fa.W;
import U7.l;
import android.content.Context;
import android.util.AttributeSet;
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
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem;
import ud.i;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u0018\u001A\u00020\u0012H\u0017¢\u0006\u0002\u0010\u0019J\u000E\u0010\u001A\u001A\u00020\u00122\u0006\u0010\f\u001A\u00020\u000ER\u000E\u0010\n\u001A\u00020\u000BX\u0082\u000E¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001A\b\u0012\u0004\u0012\u00020\u000E0\rX\u0082\u000E¢\u0006\u0002\n\u0000R4\u0010\u000F\u001A\u001C\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0010j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u0013X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001B"}, d2 = {"Lnet/daum/android/cafe/activity/search/main/SearchTrendListComposeView;", "Landroidx/compose/ui/platform/AbstractComposeView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "trendKeywordItem", "Landroidx/compose/runtime/MutableState;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTrendKeywordItem;", "listener", "Lkotlin/Function1;", "Lnet/daum/android/cafe/v5/presentation/model/home/HomeTrendKeywordItem$Keyword;", "", "Lnet/daum/android/cafe/extension/CafeConsumer;", "getListener", "()Lkotlin/jvm/functions/Function1;", "setListener", "(Lkotlin/jvm/functions/Function1;)V", "Content", "(Landroidx/compose/runtime/Composer;I)V", "setData", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchTrendListComposeView extends a {
    public static final int $stable = 8;
    public final n j;
    public final D0 k;
    public l l;

    public SearchTrendListComposeView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public SearchTrendListComposeView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public SearchTrendListComposeView(Context context0, AttributeSet attributeSet0, int v) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.j = new n(Section.top, Page.all_search, null, false, false, 28, null);
        this.k = S1.mutableStateOf$default(HomeTrendKeywordItem.Companion.empty(), null, 2, null);
    }

    public SearchTrendListComposeView(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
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
        o o1 = ((androidx.compose.runtime.s)o0).startRestartGroup(1909870063);
        if((((v & 6) == 0 ? (((androidx.compose.runtime.s)o1).changedInstance(this) ? 4 : 2) | v : v) & 3) != 2 || !((androidx.compose.runtime.s)o1).getSkipping()) {
            i.CafeTheme(false, false, b.rememberComposableLambda(0xDCE28790, true, new W(this, 8), o1, 54), o1, 0x180, 3);
        }
        else {
            ((androidx.compose.runtime.s)o1).skipToGroupEnd();
        }
        u1 u10 = ((androidx.compose.runtime.s)o1).endRestartGroup();
        if(u10 != null) {
            ((RecomposeScopeImpl)u10).updateScope(new Ad.b(this, v, 6));
        }
    }

    public final l getListener() {
        return this.l;
    }

    public final void setData(HomeTrendKeywordItem homeTrendKeywordItem0) {
        A.checkNotNullParameter(homeTrendKeywordItem0, "trendKeywordItem");
        this.k.setValue(homeTrendKeywordItem0);
    }

    public final void setListener(l l0) {
        this.l = l0;
    }
}

