package net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable;

import I8.a;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.compose.f;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.z;
import kotlinx.serialization.h;
import kotlinx.serialization.json.b;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.s;
import net.daum.android.cafe.external.tiara.x;
import net.daum.android.cafe.v5.presentation.base.L;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableInfo;
import net.daum.android.cafe.v5.presentation.model.WriteSelectTableListType;
import net.daum.android.cafe.v5.presentation.model.WriteTargetTable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \u001C2\u00020\u0001:\u0001\u001CB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\f\u001A\u00020\r2\b\u0010\u000E\u001A\u0004\u0018\u00010\u000FH\u0014J\b\u0010\u0010\u001A\u00020\rH\u0002J\u001A\u0010\u0011\u001A\u00020\r2\b\u0010\u0012\u001A\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001A\u00020\u000BH\u0002J$\u0010\u0015\u001A\u00020\r2\b\u0010\u0012\u001A\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001A\u00020\u000B2\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017H\u0002J\u000E\u0010\u0018\u001A\u00020\u0019*\u0004\u0018\u00010\u0013H\u0002J\u001A\u0010\u001A\u001A\u00020\r2\b\u0010\u0012\u001A\u0004\u0018\u00010\u00132\u0006\u0010\u001B\u001A\u00020\u0019H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u0010\u0010\n\u001A\u0004\u0018\u00010\u000BX\u0082\u000E¢\u0006\u0002\n\u0000¨\u0006\u001D²\u0006\n\u0010\u001E\u001A\u00020\u001FX\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/write/selecttable/OtableWriteSelectTableActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/selecttable/OtableWriteSelectTableViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/write/selecttable/OtableWriteSelectTableViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "selectedTable", "Lnet/daum/android/cafe/v5/presentation/model/WriteSelectTableInfo;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "observeViewModel", "onClickTable", "writeSelectTableListType", "Lnet/daum/android/cafe/v5/presentation/model/WriteSelectTableListType;", "table", "sendUserAction", "toSomePlaceInfo", "Lnet/daum/android/cafe/external/tiara/ToSomePlaceInfo;", "userActionArea", "", "setSelectedTableResultAndFinish", "selectTableActionPositionName", "Companion", "app_prodRelease", "uiState", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/selecttable/OcafeWriteSelectTableUiState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableWriteSelectTableActivity extends c {
    public static final int $stable = 0;
    public static final String CONTENT = "CONTENT";
    public static final j Companion = null;
    public static final String SELECT_TABLE_ACTION_POSITION_NAME = "SELECT_TABLE_ACTION_POSITION_NAME";
    public static final String SELECT_TABLE_INFO = "SELECT_TABLE_INFO";
    public static final String SELECT_TABLE_SECTION_NAME = "SELECT_TABLE_SECTION_NAME";
    public static final String TITLE = "TITLE";
    public final OtableWriteSelectTableActivity.special..inlined.cafeViewModels.default.1 x;
    public WriteSelectTableInfo y;
    public static final z[] z;

    static {
        OtableWriteSelectTableActivity.z = new z[]{com.google.common.base.z.t(OtableWriteSelectTableActivity.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/write/selecttable/OtableWriteSelectTableViewModel;", 0)};
        OtableWriteSelectTableActivity.Companion = new j(null);
        OtableWriteSelectTableActivity.$stable = 8;
    }

    public OtableWriteSelectTableActivity() {
        super();
        g g0 = new g(this, 0);
        this.x = new OtableWriteSelectTableActivity.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), null, g0, this, null);
    }

    public static final OtableWriteSelectTableViewModel access$getViewModel(OtableWriteSelectTableActivity otableWriteSelectTableActivity0) {
        return otableWriteSelectTableActivity0.h();
    }

    public static final void access$onClickTable(OtableWriteSelectTableActivity otableWriteSelectTableActivity0, WriteSelectTableListType writeSelectTableListType0, WriteSelectTableInfo writeSelectTableInfo0) {
        otableWriteSelectTableActivity0.h().selectTable(writeSelectTableListType0, writeSelectTableInfo0);
    }

    public static final void access$sendUserAction(OtableWriteSelectTableActivity otableWriteSelectTableActivity0, WriteSelectTableListType writeSelectTableListType0, WriteSelectTableInfo writeSelectTableInfo0, x x0) {
        otableWriteSelectTableActivity0.getClass();
        String s = OtableWriteSelectTableActivity.i(writeSelectTableListType0);
        b.Default.getSerializersModule();
        h h0 = a.getNullable(x.Companion.serializer());
        net.daum.android.cafe.external.tiara.c c0 = new net.daum.android.cafe.external.tiara.c(null, null, null, null, null, null, null, null, null, String.valueOf(writeSelectTableInfo0.getTableId()), null, null, null, null, null, null, null, null, null, null, null, s, b.Default.encodeToString(h0, x0), null, null, null, null, 0x79FFDFF, null);
        s.clickUserAction(null, Page.tosomeplace_table, Layer.tosomeplace_table, c0);
    }

    public static final void access$setSelectedTable$p(OtableWriteSelectTableActivity otableWriteSelectTableActivity0, WriteSelectTableInfo writeSelectTableInfo0) {
        otableWriteSelectTableActivity0.y = writeSelectTableInfo0;
    }

    public static final void access$setSelectedTableResultAndFinish(OtableWriteSelectTableActivity otableWriteSelectTableActivity0, WriteSelectTableListType writeSelectTableListType0, String s) {
        WriteSelectTableInfo writeSelectTableInfo0 = otableWriteSelectTableActivity0.y;
        if(writeSelectTableInfo0 != null) {
            Intent intent0 = new Intent();
            intent0.putExtra("SELECT_TABLE_INFO", new WriteTargetTable(writeSelectTableInfo0.getTableId(), writeSelectTableInfo0.getName(), writeSelectTableInfo0.getType()));
            intent0.putExtra("SELECT_TABLE_SECTION_NAME", OtableWriteSelectTableActivity.i(writeSelectTableListType0));
            intent0.putExtra("SELECT_TABLE_ACTION_POSITION_NAME", s);
            otableWriteSelectTableActivity0.setResult(-1, intent0);
        }
        otableWriteSelectTableActivity0.finish();
    }

    public final OtableWriteSelectTableViewModel h() {
        return (OtableWriteSelectTableViewModel)this.x.getValue(this, OtableWriteSelectTableActivity.z[0]);
    }

    public static String i(WriteSelectTableListType writeSelectTableListType0) {
        switch((writeSelectTableListType0 == null ? -1 : k.$EnumSwitchMapping$0[writeSelectTableListType0.ordinal()])) {
            case -1: {
                return "search";
            }
            case 1: {
                return "created";
            }
            case 2: {
                return "tosomeplace";
            }
            case 3: {
                return "recent_visit";
            }
            case 4: {
                return "favorite_table";
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.c
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        L.launchWithLifecycle$default(this.h(), this, null, new OtableWriteSelectTableActivity.observeViewModel.1(this, null), 2, null);
        f.setContent$default(this, null, androidx.compose.runtime.internal.b.composableLambdaInstance(0xDE200EBF, true, new net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.h(this)), 1, null);
    }
}

