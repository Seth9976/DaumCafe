package net.daum.android.cafe.activity.write.article.setting;

import Ib.A;
import U7.l;
import kotlin.L;
import net.daum.android.cafe.Z0;

public final class c implements l {
    public final int b;
    public final SettingWriteActivity c;

    public c(SettingWriteActivity settingWriteActivity0, int v) {
        this.b = v;
        this.c = settingWriteActivity0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        A a0 = null;
        SettingWriteActivity settingWriteActivity0 = this.c;
        boolean z = ((Boolean)object0).booleanValue();
        switch(this.b) {
            case 0: {
                settingWriteActivity0.h().setMustReadNotice(z);
                A a2 = settingWriteActivity0.r;
                if(a2 == null) {
                    kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    a0 = a2;
                }
                a0.settingLayoutMustReadNotice.setContentDescription(Z0.setting_item_must_read_notice_content_description);
                return L.INSTANCE;
            }
            case 1: {
                settingWriteActivity0.h().setScrap(z);
                A a3 = settingWriteActivity0.r;
                if(a3 == null) {
                    kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    a0 = a3;
                }
                a0.settingLayoutAllowScrap.setContentDescription(Z0.setting_item_allow_scrap_content_description);
                return L.INSTANCE;
            }
            case 2: {
                settingWriteActivity0.h().setCopy(z);
                A a4 = settingWriteActivity0.r;
                if(a4 == null) {
                    kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    a0 = a4;
                }
                a0.settingLayoutAllowCopy.setContentDescription(Z0.setting_item_allow_copy_content_description);
                return L.INSTANCE;
            }
            default: {
                settingWriteActivity0.h().setSearchOpen(z);
                A a1 = settingWriteActivity0.r;
                if(a1 == null) {
                    kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    a0 = a1;
                }
                a0.settingLayoutAllowSearch.setContentDescription(Z0.setting_item_allow_search_content_description);
                return L.INSTANCE;
            }
        }
    }
}

