package net.daum.android.cafe.activity.setting.keyword;

import Kd.d;
import U7.l;
import Yb.g;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.setting.keyword.entity.ToastType;
import net.daum.android.cafe.activity.setting.keyword.state.LoadingState;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.model.Keywords;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z;

public final class a implements l {
    public final int b;
    public final h c;

    public a(h h0, int v) {
        this.b = v;
        this.c = h0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        int v = -1;
        boolean z = true;
        h h0 = this.c;
        switch(this.b) {
            case 0: {
                d d0 = h0.j == null ? null : h0.j.getProgress();
                if(((LoadingState)object0) != null) {
                    v = f.$EnumSwitchMapping$0[((LoadingState)object0).ordinal()];
                }
                switch(v) {
                    case 1: {
                        if(d0 != null) {
                            d0.dismiss();
                            return L.INSTANCE;
                        }
                        break;
                    }
                    case 2: {
                        if(d0 != null) {
                            d0.show();
                            return L.INSTANCE;
                        }
                        break;
                    }
                    default: {
                        return L.INSTANCE;
                    }
                }
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((Keywords)object0), "keywords");
                h0.onGetKeywords(((Keywords)object0));
                return L.INSTANCE;
            }
            case 2: {
                Void void0 = (Void)object0;
                h0.onKeywordDeleted();
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNullParameter(((ExceptionCode)object0), "code");
                h0.onException(((ExceptionCode)object0));
                return L.INSTANCE;
            }
            case 4: {
                if(((ToastType)object0) != null) {
                    v = f.$EnumSwitchMapping$1[((ToastType)object0).ordinal()];
                }
                switch(v) {
                    case 1: {
                        x0.showToast(h0.getContext(), Z0.KeywordNotiSettingFragment_notification_on_toast);
                        return L.INSTANCE;
                    }
                    case 2: {
                        x0.showToast(h0.getContext(), Z0.KeywordNotiSettingFragment_notification_off_toast);
                        return L.INSTANCE;
                    }
                    default: {
                        return L.INSTANCE;
                    }
                }
            }
            default: {
                A.checkNotNullParameter(((g)object0), "it");
                h0.getClass();
                if(!SettingManager.isPushSetting() || !SettingManager.isPushKeywordFeed()) {
                    h0.showAlert(Z0.KeyWordNotiSettingFragment_keyword_alert_not_allow_push, new c(h0));
                }
                else {
                    if(!z.isNotEmpty(h0.k) && !z.isNotEmpty(h0.m)) {
                        z = false;
                    }
                    h0.n = z;
                    KeywordNotiSettingViewModel keywordNotiSettingViewModel0 = h0.h;
                    if(keywordNotiSettingViewModel0 != null) {
                        keywordNotiSettingViewModel0.getKeywordList();
                        return L.INSTANCE;
                    }
                }
                return L.INSTANCE;
            }
        }
    }
}

