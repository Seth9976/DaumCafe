package net.daum.android.cafe.v5.presentation.screen.otable.write;

import Ib.r;
import Ob.i;
import Ob.m;
import U7.q;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.result.f;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorBuilderKt;
import com.kakao.keditor.KeditorView;
import com.kakao.kphotopicker.PhotoEditor;
import j.p;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.z;
import n1.c;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.write.article.Q;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.X;
import net.daum.android.cafe.external.editor.plugin.attach.KeditorAttachConst;
import net.daum.android.cafe.external.editor.plugin.attach.KeditorUploadableType;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.v5.presentation.screen.otable.write.grammarcheck.OtableGrammarCheckViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.write.opengraph.OtableOpenGraphLoadViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.OtableWriteSelectTableActivity;

@Metadata(d1 = {"\u0000\u008C\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u0082\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004\u0081\u0001\u0082\u0001B\u0007\u00A2\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010D\u001A\u00020E2\b\u0010F\u001A\u0004\u0018\u00010GH\u0014J\u0010\u0010H\u001A\u00020E2\u0006\u0010 \u001A\u00020!H\u0002J\u0010\u0010I\u001A\u00020E2\u0006\u0010 \u001A\u00020!H\u0002J\u0010\u0010J\u001A\u00020E2\u0006\u0010 \u001A\u00020!H\u0002J3\u0010K\u001A\u00020L2\u0006\u0010M\u001A\u00020N2!\u0010O\u001A\u001D\u0012\u0013\u0012\u00110:\u00A2\u0006\f\bQ\u0012\b\bR\u0012\u0004\b\b(S\u0012\u0004\u0012\u00020E0PH\u0002J\u001A\u0010T\u001A\u00020E2\u0010\u0010O\u001A\f\u0012\u0004\u0012\u00020E0Uj\u0002`VH\u0002J\u0010\u0010W\u001A\u00020E2\u0006\u0010 \u001A\u00020!H\u0002J+\u0010X\u001A\u00020E2\u0006\u0010Y\u001A\u00020Z2\f\u0010[\u001A\b\u0012\u0004\u0012\u00020:0\\2\u0006\u0010]\u001A\u00020^H\u0016\u00A2\u0006\u0002\u0010_J\"\u0010`\u001A\u00020E2\u0006\u0010Y\u001A\u00020Z2\u0006\u0010a\u001A\u00020Z2\b\u0010b\u001A\u0004\u0018\u00010BH\u0014J\u0010\u0010c\u001A\u00020E2\u0006\u0010d\u001A\u00020GH\u0014J\b\u0010e\u001A\u00020EH\u0002J\u0010\u0010f\u001A\u00020E2\u0006\u0010g\u001A\u00020hH\u0002J}\u0010i\u001A\u00020E2\u0006\u0010j\u001A\u00020k2\u000E\u0010l\u001A\n\u0012\u0004\u0012\u00020n\u0018\u00010m2\u000E\u0010o\u001A\n\u0012\u0004\u0012\u00020n\u0018\u00010m2K\u0010p\u001AG\u0012\u0013\u0012\u00110Z\u00A2\u0006\f\bQ\u0012\b\bR\u0012\u0004\b\b(r\u0012\u0013\u0012\u00110Z\u00A2\u0006\f\bQ\u0012\b\bR\u0012\u0004\b\b(s\u0012\u0013\u0012\u00110t\u00A2\u0006\f\bQ\u0012\b\bR\u0012\u0004\b\b(u\u0012\u0004\u0012\u00020E0qH\u0016J\b\u0010v\u001A\u00020LH\u0016J(\u0010w\u001A\u00020E2\f\u0010x\u001A\b\u0012\u0004\u0012\u00020y0m2\u0010\u0010z\u001A\f\u0012\u0004\u0012\u00020E0Uj\u0002`VH\u0016J\b\u0010{\u001A\u00020LH\u0016J/\u0010|\u001A\u00020E2\u0006\u0010}\u001A\u00020:2\u001D\u0010~\u001A\u0019\u0012\u0004\u0012\u00020\u007F\u0012\u0004\u0012\u00020E0Pj\t\u0012\u0004\u0012\u00020\u007F`\u0080\u0001H\u0016R\u001B\u0010\u0007\u001A\u00020\b8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000B\u0010\f\u001A\u0004\b\t\u0010\nR\u001B\u0010\r\u001A\u00020\u000E8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\u000F\u0010\u0010R\u001B\u0010\u0013\u001A\u00020\u00148BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0017\u0010\u0012\u001A\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001A\u00020\u00198BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b\u001A\u0010\u001BR\u0014\u0010\u001C\u001A\u00020\u001D8TX\u0094\u0004\u00A2\u0006\u0006\u001A\u0004\b\u001E\u0010\u001FR\u000E\u0010 \u001A\u00020!X\u0082.\u00A2\u0006\u0002\n\u0000R\u0014\u0010\"\u001A\u00020#8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b$\u0010%R\u000E\u0010&\u001A\u00020\'X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001E\u0010(\u001A\u00020)8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001E\u0010.\u001A\u00020/8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b0\u00101\"\u0004\b2\u00103R\u001B\u00104\u001A\u0002058BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b8\u0010\u0012\u001A\u0004\b6\u00107R\u000E\u00109\u001A\u00020:X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010;\u001A\u00020:X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010<\u001A\u00020=X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b>\u0010?R\u0014\u0010@\u001A\b\u0012\u0004\u0012\u00020B0AX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0014\u0010C\u001A\b\u0012\u0004\u0012\u00020B0AX\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006\u0083\u0001"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "Lnet/daum/android/cafe/external/editor/plugin/attach/KeditorUploadableAttacher;", "Lnet/daum/android/cafe/external/editor/plugin/attach/KeditorItemAttacher;", "Lnet/daum/android/cafe/external/editor/plugin/attach/KeditorOpenGraphLoader;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "grammarViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/grammarcheck/OtableGrammarCheckViewModel;", "getGrammarViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/write/grammarcheck/OtableGrammarCheckViewModel;", "grammarViewModel$delegate", "Lkotlin/Lazy;", "openGraphLoadViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/opengraph/OtableOpenGraphLoadViewModel;", "getOpenGraphLoadViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/write/opengraph/OtableOpenGraphLoadViewModel;", "openGraphLoadViewModel$delegate", "page", "Lnet/daum/android/cafe/external/tiara/Page;", "getPage", "()Lnet/daum/android/cafe/external/tiara/Page;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "binding", "Lnet/daum/android/cafe/databinding/ActivityOtableWriteBinding;", "keditorView", "Lcom/kakao/keditor/KeditorView;", "getKeditorView", "()Lcom/kakao/keditor/KeditorView;", "sharedDelegator", "Lnet/daum/android/cafe/activity/write/article/ContentSharedDelegator;", "photoEditor", "Lcom/kakao/kphotopicker/PhotoEditor;", "getPhotoEditor", "()Lcom/kakao/kphotopicker/PhotoEditor;", "setPhotoEditor", "(Lcom/kakao/kphotopicker/PhotoEditor;)V", "photoPicker", "Lnet/daum/android/cafe/external/editor/PhotoPicker;", "getPhotoPicker", "()Lnet/daum/android/cafe/external/editor/PhotoPicker;", "setPhotoPicker", "(Lnet/daum/android/cafe/external/editor/PhotoPicker;)V", "progressDialog", "Lnet/daum/android/cafe/v5/presentation/screen/view/ShotProgressDialog;", "getProgressDialog", "()Lnet/daum/android/cafe/v5/presentation/screen/view/ShotProgressDialog;", "progressDialog$delegate", "selectTableSectionName", "", "selectTableActionPositionName", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "onResultForWriteSetting", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "onResultForSelectTable", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initEditor", "initView", "initDebugCdmCopyPaste", "checkForWrite", "", "etTitle", "Landroid/widget/EditText;", "write", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "title", "checkForUpload", "Lkotlin/Function0;", "Lnet/daum/android/cafe/extension/CafeAction;", "observeViewModel", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onActivityResult", "resultCode", "data", "onSaveInstanceState", "outState", "showCloseOrContinueWriteDialog", "goSelectTable", "actionPositionForLog", "Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteActivity$SelectTableActionPosition;", "requestAttachableCount", "type", "Lnet/daum/android/cafe/external/editor/plugin/attach/KeditorUploadableType;", "fixedItems", "", "Lcom/kakao/keditor/plugin/attrs/item/Uploadable;", "updatedItems", "response", "Lkotlin/Function3;", "count", "total", "", "maxBytes", "checkFileAttachAvailable", "checkForFileAttach", "attachItems", "Lcom/kakao/keditor/plugin/itemspec/file/FileItem;", "attach", "checkNewPollAttachAvailable", "loadOpenGraph", "url", "callback", "Lnet/daum/android/cafe/external/editor/plugin/attach/KeditorOpenGraphLoadResult;", "Lnet/daum/android/cafe/extension/CafeConsumer;", "SelectTableActionPosition", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableWriteActivity extends b implements Ob.b, i, m {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteActivity$SelectTableActionPosition;", "", "positionName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPositionName", "()Ljava/lang/String;", "SELECTOR", "POST_BTN", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class SelectTableActionPosition extends Enum {
        private static final a $ENTRIES;
        private static final SelectTableActionPosition[] $VALUES;
        public static final enum SelectTableActionPosition POST_BTN;
        public static final enum SelectTableActionPosition SELECTOR;
        private final String positionName;

        private static final SelectTableActionPosition[] $values() [...] // Inlined contents

        static {
            SelectTableActionPosition.SELECTOR = new SelectTableActionPosition("SELECTOR", 0, "selector");
            SelectTableActionPosition.POST_BTN = new SelectTableActionPosition("POST_BTN", 1, "post_btn");
            SelectTableActionPosition[] arr_otableWriteActivity$SelectTableActionPosition = {SelectTableActionPosition.SELECTOR, SelectTableActionPosition.POST_BTN};
            SelectTableActionPosition.$VALUES = arr_otableWriteActivity$SelectTableActionPosition;
            A.checkNotNullParameter(arr_otableWriteActivity$SelectTableActionPosition, "entries");
            SelectTableActionPosition.$ENTRIES = new EnumEntriesList(arr_otableWriteActivity$SelectTableActionPosition);
        }

        private SelectTableActionPosition(String s, int v, String s1) {
            super(s, v);
            this.positionName = s1;
        }

        public static a getEntries() {
            return SelectTableActionPosition.$ENTRIES;
        }

        public final String getPositionName() {
            return this.positionName;
        }

        public static SelectTableActionPosition valueOf(String s) {
            return (SelectTableActionPosition)Enum.valueOf(SelectTableActionPosition.class, s);
        }

        public static SelectTableActionPosition[] values() {
            return (SelectTableActionPosition[])SelectTableActionPosition.$VALUES.clone();
        }
    }

    public static final int $stable = 0;
    public r A;
    public final Q B;
    public final l C;
    public static final o Companion = null;
    public String D;
    public String E;
    public final net.daum.android.cafe.v5.presentation.screen.otable.write.r F;
    public final f G;
    public final f H;
    public static final z[] I = null;
    public static final String MODE = "MODE";
    public PhotoEditor photoEditor;
    public net.daum.android.cafe.external.editor.i photoPicker;
    public final OtableWriteActivity.special..inlined.cafeViewModels.default.1 x;
    public final ViewModelLazy y;
    public final ViewModelLazy z;

    static {
        OtableWriteActivity.I = new z[]{com.google.common.base.z.t(OtableWriteActivity.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/write/OtableWriteViewModel;", 0)};
        OtableWriteActivity.Companion = new o(null);
        OtableWriteActivity.$stable = 8;
    }

    public OtableWriteActivity() {
        super();
        j j0 = new j(this, 3);
        this.x = new OtableWriteActivity.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), null, j0, this, null);
        net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteActivity.special..inlined.viewModels.default.1 otableWriteActivity$special$$inlined$viewModels$default$10 = new U7.a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final J0 invoke() {
                return this.$this_viewModels.getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.y = new ViewModelLazy(G.getOrCreateKotlinClass(OtableGrammarCheckViewModel.class), new U7.a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_viewModels.getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, otableWriteActivity$special$$inlined$viewModels$default$10, new U7.a(this) {
            final U7.a $extrasProducer;
            final ComponentActivity $this_viewModels;

            {
                this.$extrasProducer = a0;
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
        net.daum.android.cafe.v5.presentation.screen.otable.write.OtableWriteActivity.special..inlined.viewModels.default.4 otableWriteActivity$special$$inlined$viewModels$default$40 = new U7.a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final J0 invoke() {
                return this.$this_viewModels.getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.z = new ViewModelLazy(G.getOrCreateKotlinClass(OtableOpenGraphLoadViewModel.class), new U7.a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_viewModels.getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, otableWriteActivity$special$$inlined$viewModels$default$40, new U7.a(this) {
            final U7.a $extrasProducer;
            final ComponentActivity $this_viewModels;

            {
                this.$extrasProducer = a0;
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
        this.B = new Q(this, new g(this, 7));
        this.C = n.lazy(new g(this, 8));
        this.D = "";
        this.E = "";
        this.F = new net.daum.android.cafe.v5.presentation.screen.otable.write.r(this);
        this.G = this.registerForActivityResult(new p(), new net.daum.android.cafe.v5.presentation.screen.otable.write.n(this, 0));
        this.H = this.registerForActivityResult(new p(), new net.daum.android.cafe.v5.presentation.screen.otable.write.n(this, 1));
    }

    public static final net.daum.android.cafe.v5.presentation.screen.view.z access$getProgressDialog(OtableWriteActivity otableWriteActivity0) {
        return (net.daum.android.cafe.v5.presentation.screen.view.z)otableWriteActivity0.C.getValue();
    }

    public static final OtableWriteViewModel access$getViewModel(OtableWriteActivity otableWriteActivity0) {
        return otableWriteActivity0.i();
    }

    public static final void access$goSelectTable(OtableWriteActivity otableWriteActivity0, SelectTableActionPosition otableWriteActivity$SelectTableActionPosition0) {
        otableWriteActivity0.j(otableWriteActivity$SelectTableActionPosition0);
    }

    public static final void access$showCloseOrContinueWriteDialog(OtableWriteActivity otableWriteActivity0) {
        otableWriteActivity0.getClass();
        new xd.m(otableWriteActivity0, 0, 2, null).setTitle(Z0.WriteFragment_dialog_title_cancel).setMessage(Z0.WriteFragment_dialog_title_cancel_message).setPositiveButton(Z0.WriteFragment_dialog_title_cancel_exit_button, new h(otableWriteActivity0)).setNeutralButton(Z0.WriteFragment_dialog_title_cancel_continue_write, new net.daum.android.cafe.v5.presentation.screen.otable.write.i()).show();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // Ob.b
    public boolean checkFileAttachAvailable() {
        KeditorView keditorView0 = this.h();
        return Ob.a.checkFileAttachAvailable$default(Ob.a.INSTANCE, KeditorAttachConst.TABLE, keditorView0, 1, 0, 8, null);
    }

    @Override  // Ob.b
    public void checkForFileAttach(List list0, U7.a a0) {
        A.checkNotNullParameter(list0, "attachItems");
        A.checkNotNullParameter(a0, "attach");
        KeditorView keditorView0 = this.h();
        Ob.a.checkForFileAttach$default(Ob.a.INSTANCE, KeditorAttachConst.TABLE, keditorView0, list0, a0, 0, 16, null);
    }

    @Override  // Ob.b
    public boolean checkNewPollAttachAvailable() {
        KeditorView keditorView0 = this.h();
        return Ob.j.INSTANCE.checkPollAttachAvailable(KeditorAttachConst.TABLE, keditorView0);
    }

    // 去混淆评级： 低(20)
    @Override  // net.daum.android.cafe.activity.a
    public final net.daum.android.cafe.external.tiara.n g() {
        return this.i().getMode().isModify() ? new net.daum.android.cafe.external.tiara.n(Section.table_write, Page.modify_page, null, false, false, 28, null) : new net.daum.android.cafe.external.tiara.n(Section.table_write, Page.write_page, null, false, false, 28, null);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final androidx.activity.G getOnBackPressedCallback() {
        return this.F;
    }

    public final PhotoEditor getPhotoEditor() {
        PhotoEditor photoEditor0 = this.photoEditor;
        if(photoEditor0 != null) {
            return photoEditor0;
        }
        A.throwUninitializedPropertyAccessException("photoEditor");
        return null;
    }

    public final net.daum.android.cafe.external.editor.i getPhotoPicker() {
        net.daum.android.cafe.external.editor.i i0 = this.photoPicker;
        if(i0 != null) {
            return i0;
        }
        A.throwUninitializedPropertyAccessException("photoPicker");
        return null;
    }

    public final KeditorView h() {
        r r0 = this.A;
        if(r0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            r0 = null;
        }
        A.checkNotNullExpressionValue(r0.keditorView, "keditorView");
        return r0.keditorView;
    }

    public final OtableWriteViewModel i() {
        return (OtableWriteViewModel)this.x.getValue(this, OtableWriteActivity.I[0]);
    }

    public final void j(SelectTableActionPosition otableWriteActivity$SelectTableActionPosition0) {
        net.daum.android.cafe.v5.presentation.screen.otable.write.selecttable.j j0 = OtableWriteSelectTableActivity.Companion;
        r r0 = this.A;
        r r1 = null;
        if(r0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            r0 = null;
        }
        String s = r0.etTitle.getText().toString();
        r r2 = this.A;
        if(r2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            r1 = r2;
        }
        Intent intent0 = j0.newIntent(this, s, r1.keditorView.exportToJson(), otableWriteActivity$SelectTableActionPosition0.getPositionName());
        this.H.launch(intent0);
    }

    @Override  // Ob.i
    public void loadOpenGraph(String s, U7.l l0) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(l0, "callback");
        ((OtableOpenGraphLoadViewModel)this.z.getValue()).loadOpenGraph(s, l0);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onActivityResult(int v, int v1, Intent intent0) {
        super.onActivityResult(v, v1, intent0);
        this.h().onActivityResult(v, v1, intent0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.write.b
    public final void onCreate(Bundle bundle0) {
        r r4;
        super.onCreate(bundle0);
        r r0 = r.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(r0, "inflate(...)");
        this.A = r0;
        if(r0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            r0 = null;
        }
        this.setContentView(r0.getRoot());
        r r1 = this.A;
        if(r1 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            r1 = null;
        }
        KeditorBuilderKt.keditor(this, new j(this, 0));
        A.checkNotNullExpressionValue(r1.keditorView, "keditorView");
        Keditor.INSTANCE.initEditorView(r1.keditorView);
        j j0 = new j(this, 1);
        r1.keditorToolbar.onExtraClicked(j0);
        r r2 = this.A;
        if(r2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            r2 = null;
        }
        boolean z = net.daum.android.cafe.util.setting.l.isDev();
        ViewKt.setVisibleOrGone(r2.btnDebugCdmCopy, z);
        ViewKt.setVisibleOrGone(r2.btnDebugCdmPaste, z);
        if(z) {
            A.checkNotNullExpressionValue(r2.btnDebugCdmCopy, "btnDebugCdmCopy");
            k k0 = new k(this, r2, 0);
            ViewKt.onClick$default(r2.btnDebugCdmCopy, 0L, 0, false, false, false, k0, 0x1F, null);
            A.checkNotNullExpressionValue(r2.btnDebugCdmPaste, "btnDebugCdmPaste");
            g g0 = new g(this, 5);
            ViewKt.onClick$default(r2.btnDebugCdmPaste, 0L, 0, false, false, false, g0, 0x1F, null);
        }
        if(this.i().getMode().isWrite()) {
            A.checkNotNullExpressionValue(r2.llSelectTable, "llSelectTable");
            g g1 = new g(this, 0);
            ViewKt.onClick$default(r2.llSelectTable, 0L, 0, false, false, false, g1, 0x1F, null);
        }
        int v = this.i().getMode().isWrite() ? 0 : 8;
        r2.ivSelectTable.setVisibility(v);
        A.checkNotNullExpressionValue(r2.btnClose, "btnClose");
        g g2 = new g(this, 4);
        ViewKt.onClick$default(r2.btnClose, 0L, 0, false, false, false, g2, 0x1F, null);
        A.checkNotNullExpressionValue(r2.btnPost, "btnPost");
        k k1 = new k(this, r2, 1);
        ViewKt.onClick$default(r2.btnPost, 0L, 0, false, false, false, k1, 0x1F, null);
        A.checkNotNullExpressionValue(r2.etTitle, "etTitle");
        net.daum.android.cafe.v5.presentation.screen.otable.write.p p0 = new net.daum.android.cafe.v5.presentation.screen.otable.write.p(r2);
        r2.etTitle.addTextChangedListener(p0);
        A.checkNotNullExpressionValue(r2.etTitle, "etTitle");
        E e0 = new E(3);
        X.setEnterFilter(r2.etTitle, e0);
        net.daum.android.cafe.v5.presentation.screen.otable.write.m m0 = new net.daum.android.cafe.v5.presentation.screen.otable.write.m(r2);
        r2.etTitle.setOnFocusChangeListener(m0);
        r r3 = this.A;
        if(r3 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            r4 = null;
        }
        else {
            r4 = r3;
        }
        FlowKt.launchWithLifecycle$default(this.i().getShowAlertMessageEvent(), this, null, new OtableWriteActivity.observeViewModel.1(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.i().getTableNameFlow(), this, null, new OtableWriteActivity.observeViewModel.2(r4, this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.i().getTitleFlow(), this, null, new OtableWriteActivity.observeViewModel.3(r4, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.i().getContentFlow(), this, null, new OtableWriteActivity.observeViewModel.4(r4, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.i().getUiEvent(), this, null, new OtableWriteActivity.observeViewModel.5(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.i().getPostProgressDialogFlow(), this, null, new OtableWriteActivity.observeViewModel.6(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.i().getSelectTableEvent(), this, null, new OtableWriteActivity.observeViewModel.7(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(((OtableGrammarCheckViewModel)this.y.getValue()).getGrammarCheckEvent(), this, null, new OtableWriteActivity.observeViewModel.8(this, null), 2, null);
        String s = this.i().getContent();
        if(s != null) {
            KeditorView.load$default(this.h(), s, null, 2, null);
        }
        this.B.injectSharedContent();
    }

    @Override  // androidx.fragment.app.O
    public void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
        A.checkNotNullParameter(arr_s, "permissions");
        A.checkNotNullParameter(arr_v, "grantResults");
        super.onRequestPermissionsResult(v, arr_s, arr_v);
        this.B.onResultForSharedPermission(v, arr_s, arr_v);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onSaveInstanceState(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "outState");
        super.onSaveInstanceState(bundle0);
        this.i().setContent(this.h().exportToJson());
    }

    @Override  // Ob.m
    public void requestAttachableCount(KeditorUploadableType keditorUploadableType0, List list0, List list1, q q0) {
        A.checkNotNullParameter(keditorUploadableType0, "type");
        A.checkNotNullParameter(q0, "response");
        KeditorView keditorView0 = this.h();
        Ob.l.INSTANCE.requestAttachableCount(KeditorAttachConst.TABLE, keditorView0, keditorUploadableType0, q0);
    }

    public final void setPhotoEditor(PhotoEditor photoEditor0) {
        A.checkNotNullParameter(photoEditor0, "<set-?>");
        this.photoEditor = photoEditor0;
    }

    public final void setPhotoPicker(net.daum.android.cafe.external.editor.i i0) {
        A.checkNotNullParameter(i0, "<set-?>");
        this.photoPicker = i0;
    }
}

