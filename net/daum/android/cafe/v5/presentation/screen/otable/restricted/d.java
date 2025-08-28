package net.daum.android.cafe.v5.presentation.screen.otable.restricted;

import android.content.Context;
import android.content.Intent;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.webbrowser.WebBrowserActivity;
import net.daum.android.cafe.v5.presentation.model.TableRestrictedType;

public final class d {
    public static final int $stable;
    public static final d INSTANCE;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final Intent newIntent(Context context0, TableRestrictedType tableRestrictedType0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(tableRestrictedType0, "type");
        switch(c.$EnumSwitchMapping$0[tableRestrictedType0.ordinal()]) {
            case 1: {
                return WebBrowserActivity.Companion.intent(context0).url(OcafeRestrictedGuideActivityHelper.GuideType.TEMP_RESTRICTED.getUrl()).get();
            }
            case 2: 
            case 3: {
                return WebBrowserActivity.Companion.intent(context0).url(OcafeRestrictedGuideActivityHelper.GuideType.ADMIN_DELETED.getUrl()).get();
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final Intent newIntent(Context context0, OcafeRestrictedGuideActivityHelper.GuideType ocafeRestrictedGuideActivityHelper$GuideType0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(ocafeRestrictedGuideActivityHelper$GuideType0, "type");
        return WebBrowserActivity.Companion.intent(context0).url(ocafeRestrictedGuideActivityHelper$GuideType0.getUrl()).get();
    }
}

