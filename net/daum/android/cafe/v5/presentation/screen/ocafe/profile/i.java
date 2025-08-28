package net.daum.android.cafe.v5.presentation.screen.ocafe.profile;

import Na.b;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.webkit.JsPromptResult;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.activity.myfeed.subscribe.entity.FilterType;
import net.daum.android.cafe.activity.photo.w;
import net.daum.android.cafe.external.editor.KeditorServiceDomain;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.util.setting.PhotoSize;
import net.daum.android.cafe.v5.presentation.screen.otable.write.setting.OtableWriteSettingActivity;
import ob.h;
import pa.x;

public final class i implements DialogInterface.OnClickListener {
    public final int b;
    public final Object c;

    public i(Object object0, int v) {
        this.b = v;
        this.c = object0;
        super();
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public final void onClick(DialogInterface dialogInterface0, int v) {
        Layer layer0;
        Object object0 = this.c;
        switch(this.b) {
            case 0: {
                switch(v) {
                    case 0: {
                        w.startPickPhoto$default(((w)((OcafeProfileCreateOrEditFragment)object0).s.getValue()), 0, 0, KeditorServiceDomain.TABLE, true, 0.0f, null, 35, null);
                        CafeBaseFragment.clickCode$default(((OcafeProfileCreateOrEditFragment)object0), Layer.camera_picker_btn, null, null, null, 14, null);
                        break;
                    }
                    case 1: {
                        ((OcafeProfileCreateOrEditFragment)object0).n().fetchTableRandomProfileImage();
                        CafeBaseFragment.clickCode$default(((OcafeProfileCreateOrEditFragment)object0), Layer.camera_random_btn, null, null, null, 14, null);
                    }
                }
                dialogInterface0.dismiss();
                return;
            }
            case 1: {
                ((OtableWriteSettingActivity)object0).h().setPhotoSize(PhotoSize.Companion.get(v));
                a.clickCode$default(((OtableWriteSettingActivity)object0), (v == 0 ? Layer.image_size_standard : Layer.image_size_original), null, null, null, 14, null);
                dialogInterface0.dismiss();
                return;
            }
            case 2: {
                ((JsPromptResult)object0).cancel();
                return;
            }
            case 3: {
                dialogInterface0.dismiss();
                A.checkNotNullExpressionValue(((h)object0).b.btnKeywordAdd, "btnKeywordAdd");
                ((h)object0).b(((h)object0).b.btnKeywordAdd);
                return;
            }
            case 4: {
                A.checkNotNullParameter(dialogInterface0, "dialog");
                dialogInterface0.dismiss();
                ((b)object0).run();
                return;
            }
            default: {
                FilterType filterType0 = FilterType.Companion.get(v);
                ((x)object0).c.invoke(filterType0, "");
                switch(pa.w.$EnumSwitchMapping$0[filterType0.ordinal()]) {
                    case 1: {
                        layer0 = Layer.filter_all;
                        break;
                    }
                    case 2: {
                        layer0 = Layer.filter_keyword;
                        break;
                    }
                    case 3: {
                        layer0 = Layer.filter_following;
                        break;
                    }
                    case 4: {
                        layer0 = Layer.filter_hot_issue;
                        break;
                    }
                    case 5: {
                        layer0 = Layer.filter_board;
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                t.click$default(Section.top, Page.my_feed, layer0, null, null, null, 56, null);
                dialogInterface0.dismiss();
            }
        }
    }
}

