package net.daum.android.cafe.activity.setting;

import android.view.View.OnClickListener;
import android.view.View;
import androidx.fragment.app.O;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.util.AppStateSender;
import net.daum.android.cafe.util.setting.PhotoSize;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.widget.setting.general.GeneralSettingSelectorItemView;

public final class g implements View.OnClickListener {
    public final int b;
    public final CafeBaseFragment c;

    public g(CafeBaseFragment cafeBaseFragment0, int v) {
        this.b = v;
        this.c = cafeBaseFragment0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        int v = 0;
        CafeBaseFragment cafeBaseFragment0 = this.c;
        if(this.b != 0) {
            A.checkNotNullParameter(view0, "v");
            int v1 = view0.getId();
            if(v1 == T0.view_setting_allow_scrap) {
                ((net.daum.android.cafe.activity.setting.T0)cafeBaseFragment0).onClickAllowScrap();
                return;
            }
            if(v1 == T0.view_setting_allow_copy) {
                ((net.daum.android.cafe.activity.setting.T0)cafeBaseFragment0).onClickAllowCopy();
                return;
            }
            if(v1 == T0.view_setting_default_photo_size || v1 == T0.view_setting_origin_photo_size) {
                for(Object object0: ((net.daum.android.cafe.activity.setting.T0)cafeBaseFragment0).m) {
                    if(v < 0) {
                        h0.throwIndexOverflow();
                    }
                    if(A.areEqual(view0, ((GeneralSettingSelectorItemView)object0))) {
                        SettingManager.setWriteAttachImageSetting(PhotoSize.Companion.get(v));
                        String s = PhotoSize.Companion.get(v).getSizeString();
                        AppStateSender.INSTANCE.sendSettingChangeLog("photosize", s);
                    }
                    ((GeneralSettingSelectorItemView)object0).setSelected(A.areEqual(view0, ((GeneralSettingSelectorItemView)object0)));
                    ++v;
                }
            }
            return;
        }
        int v2 = view0.getId();
        if(v2 == T0.fragment_chat_block_layout_member) {
            p p0 = p.newInstance(true);
            A.checkNotNullExpressionValue(p0, "newInstance(...)");
            O o0 = ((i)cafeBaseFragment0).getActivity();
            if(o0 instanceof SettingActivity) {
                ((SettingActivity)o0).addNewFragment(p0, p.TAG);
            }
        }
        else if(v2 == T0.fragment_chat_block_layout_cafe) {
            p p1 = p.newInstance(false);
            A.checkNotNullExpressionValue(p1, "newInstance(...)");
            O o1 = ((i)cafeBaseFragment0).getActivity();
            if(o1 instanceof SettingActivity) {
                ((SettingActivity)o1).addNewFragment(p1, p.TAG);
            }
        }
    }
}

