package net.daum.android.cafe.v5.presentation.screen.otable.write;

import Ib.r;
import U7.l;
import android.content.Intent;
import android.os.Parcelable;
import android.widget.ImageView;
import androidx.activity.result.f;
import com.kakao.keditor.KeditorBuilder;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.T;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.v5.presentation.model.TableType;
import net.daum.android.cafe.v5.presentation.model.WriteTargetTable;
import net.daum.android.cafe.v5.presentation.screen.otable.write.setting.OtableWriteSettingActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.write.setting.c;

public final class j implements l {
    public final int b;
    public final OtableWriteActivity c;

    public j(OtableWriteActivity otableWriteActivity0, int v) {
        this.b = v;
        this.c = otableWriteActivity0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        TableType tableType0 = null;
        OtableWriteActivity otableWriteActivity0 = this.c;
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((KeditorBuilder)object0), "$this$keditor");
                ((KeditorBuilder)object0).config(new E(1));
                ((KeditorBuilder)object0).imageLoader(new E(2));
                ((KeditorBuilder)object0).itemSpecList(new g(otableWriteActivity0, 1));
                ((KeditorBuilder)object0).pluginSpecs(new g(otableWriteActivity0, 2));
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((ImageView)object0), "it");
                f f0 = otableWriteActivity0.G;
                c c0 = OtableWriteSettingActivity.Companion;
                WriteTargetTable writeTargetTable0 = otableWriteActivity0.i().getMode().getWriteTargetTable();
                if(writeTargetTable0 != null) {
                    tableType0 = writeTargetTable0.getTableType();
                }
                f0.launch(c0.newIntent(otableWriteActivity0, tableType0, otableWriteActivity0.i().getPostSetting()));
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((String)object0), "title");
                net.daum.android.cafe.v5.presentation.screen.otable.search.composable.j j0 = new net.daum.android.cafe.v5.presentation.screen.otable.search.composable.j(3, otableWriteActivity0, ((String)object0));
                if(otableWriteActivity0.h().hasLocalUploadableItems()) {
                    OtableWriteViewModel otableWriteViewModel0 = otableWriteActivity0.i();
                    r r0 = otableWriteActivity0.A;
                    if(r0 == null) {
                        A.throwUninitializedPropertyAccessException("binding");
                    }
                    else {
                        tableType0 = r0;
                    }
                    otableWriteViewModel0.uploadItems(tableType0.keditorView.localUploadableItems(), new g(j0, 9));
                    return L.INSTANCE;
                }
                j0.invoke();
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((B)object0), "factory");
                Intent intent0 = otableWriteActivity0.getIntent();
                A.checkNotNullExpressionValue(intent0, "getIntent(...)");
                Parcelable parcelable0 = y.getParcelableExtraCompat(intent0, "MODE", OtableWriteMode.class);
                A.checkNotNull(parcelable0);
                return ((T)(((B)object0))).create(((OtableWriteMode)parcelable0));
            }
        }
    }
}

