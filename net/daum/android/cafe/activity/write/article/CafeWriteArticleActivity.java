package net.daum.android.cafe.activity.write.article;

import Ab.u;
import Ab.w;
import Kd.c;
import Ob.b;
import Ob.i;
import Ob.m;
import U7.a;
import U7.l;
import android.content.Intent;
import android.os.Bundle;
import android.text.Spanned;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.KeditorBuilderKt;
import com.kakao.keditor.KeditorView;
import com.kakao.keditor.plugin.attrs.item.FileUploadable;
import com.kakao.keditor.plugin.attrs.item.ImageUploadable;
import com.kakao.keditor.plugin.attrs.item.Uploadable;
import com.kakao.keditor.plugin.attrs.item.VideoUploadable;
import com.kakao.keditor.plugin.attrs.text.ColorType;
import com.kakao.keditor.toolbar.toolbaroverlay.text.TextColorMenuBtnView;
import com.kakao.keditor.util.eventbus.KeEvent;
import com.kakao.keditor.util.eventbus.ViewRequest.ResetAllItems;
import com.kakao.kphotopicker.PhotoEditor;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.s0;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.z;
import kotlinx.coroutines.k;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.setting.P;
import net.daum.android.cafe.activity.write.article.data.Setting;
import net.daum.android.cafe.activity.write.article.data.WriteType;
import net.daum.android.cafe.activity.write.article.data.dto.BoardHasCDMTemplate;
import net.daum.android.cafe.activity.write.article.draftlist.DraftListActivity;
import net.daum.android.cafe.activity.write.article.draftlist.g;
import net.daum.android.cafe.activity.write.article.opengraph.OpenGraphLoadViewModel;
import net.daum.android.cafe.activity.write.article.setting.SettingWriteActivity;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.X;
import net.daum.android.cafe.external.editor.plugin.attach.KeditorAttachConst;
import net.daum.android.cafe.external.editor.plugin.attach.KeditorUploadableType;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.util.setting.SettingManager;
import wb.d;
import wb.e;
import xd.y;

@Metadata(d1 = {"\u0000\u00B0\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000B\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00AE\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u00AE\u0001B\u0007\u00A2\u0006\u0004\b\u0005\u0010\u0006J\u0012\u00101\u001A\u0002022\b\u00103\u001A\u0004\u0018\u000104H\u0014J\b\u00105\u001A\u000202H\u0002J\b\u00106\u001A\u000202H\u0002J\u0012\u00107\u001A\u0002022\b\u00108\u001A\u0004\u0018\u000109H\u0002J\b\u0010:\u001A\u000202H\u0002J\u0012\u0010;\u001A\u0002022\b\b\u0001\u0010<\u001A\u00020=H\u0002J\b\u0010>\u001A\u000202H\u0002J\u0010\u0010?\u001A\u0002022\u0006\u0010@\u001A\u000209H\u0002J\u0010\u0010A\u001A\u0002022\u0006\u0010@\u001A\u000209H\u0002J\u0010\u0010B\u001A\u0002022\u0006\u0010@\u001A\u000209H\u0002J\u0018\u0010C\u001A\u0002022\u0006\u0010D\u001A\u00020E2\u0006\u0010F\u001A\u000209H\u0002J\u0018\u0010G\u001A\u0002022\u0006\u0010D\u001A\u00020E2\u0006\u0010H\u001A\u000209H\u0002J\u0010\u0010I\u001A\u0002022\u0006\u0010J\u001A\u00020KH\u0002J\b\u0010L\u001A\u000202H\u0002J\u0018\u0010M\u001A\u00020N2\u0006\u0010O\u001A\u00020P2\u0006\u0010Q\u001A\u00020RH\u0002J\b\u0010S\u001A\u000202H\u0002J\b\u0010T\u001A\u000202H\u0002J\b\u0010U\u001A\u000202H\u0002J\b\u0010V\u001A\u000202H\u0002J\u0010\u0010W\u001A\u0002022\u0006\u0010X\u001A\u00020YH\u0002J\b\u0010Z\u001A\u000202H\u0002J\u0010\u0010[\u001A\u0002022\u0006\u0010\\\u001A\u00020YH\u0002J\b\u0010]\u001A\u00020YH\u0002J\u0010\u0010^\u001A\u0002022\u0006\u0010_\u001A\u00020YH\u0002J\u0010\u0010`\u001A\u0002022\u0006\u0010_\u001A\u00020YH\u0002J\u0010\u0010a\u001A\u0002022\u0006\u0010b\u001A\u00020cH\u0002J\u0016\u0010d\u001A\u0002022\f\u0010e\u001A\b\u0012\u0004\u0012\u00020g0fH\u0002J\b\u0010h\u001A\u000202H\u0002J\u0010\u0010i\u001A\u0002022\u0006\u0010b\u001A\u00020cH\u0002J\b\u0010j\u001A\u000202H\u0002J\n\u0010k\u001A\u0004\u0018\u00010lH\u0002J\b\u0010m\u001A\u00020YH\u0002J\b\u0010n\u001A\u000209H\u0002J\b\u0010o\u001A\u000202H\u0002J\b\u0010p\u001A\u000202H\u0002J\b\u0010q\u001A\u000202H\u0002J\b\u0010r\u001A\u000202H\u0002J\u0016\u0010s\u001A\u0002022\f\u0010t\u001A\b\u0012\u0004\u0012\u00020K0fH\u0002J\u0016\u0010u\u001A\u0002022\f\u0010v\u001A\b\u0012\u0004\u0012\u0002090fH\u0002J\u001C\u0010w\u001A\b\u0012\u0004\u0012\u0002090x2\f\u0010t\u001A\b\u0012\u0004\u0012\u00020K0fH\u0002J\b\u0010y\u001A\u000202H\u0002J\b\u0010z\u001A\u000202H\u0002J\u0010\u0010{\u001A\u0002022\u0006\u0010|\u001A\u000209H\u0002J\b\u0010}\u001A\u000202H\u0002J0\u0010~\u001A\u0002022\u0006\u0010\u007F\u001A\u00020=2\u000E\u0010\u0080\u0001\u001A\t\u0012\u0004\u0012\u0002090\u0081\u00012\b\u0010\u0082\u0001\u001A\u00030\u0083\u0001H\u0016\u00A2\u0006\u0003\u0010\u0084\u0001J&\u0010\u0085\u0001\u001A\u0002022\u0006\u0010\u007F\u001A\u00020=2\u0007\u0010\u0086\u0001\u001A\u00020=2\n\u0010\u0087\u0001\u001A\u0005\u0018\u00010\u0088\u0001H\u0014J\t\u0010\u0089\u0001\u001A\u000202H\u0014J\u0013\u0010\u008A\u0001\u001A\u0002022\b\u0010\u008B\u0001\u001A\u00030\u008C\u0001H\u0002J\u0013\u0010\u008D\u0001\u001A\u0002022\b\u0010\u0087\u0001\u001A\u00030\u0088\u0001H\u0002J\u0013\u0010\u008E\u0001\u001A\u0002022\b\u0010\u0087\u0001\u001A\u00030\u0088\u0001H\u0002J\t\u0010\u008F\u0001\u001A\u00020YH\u0002J\t\u0010\u0090\u0001\u001A\u000202H\u0002J\t\u0010\u0091\u0001\u001A\u000202H\u0002J\t\u0010\u0092\u0001\u001A\u00020YH\u0016J.\u0010\u0093\u0001\u001A\u0002022\u000E\u0010\u0094\u0001\u001A\t\u0012\u0005\u0012\u00030\u0095\u00010f2\u0013\u0010\u0096\u0001\u001A\u000E\u0012\u0004\u0012\u0002020\u0097\u0001j\u0003`\u0098\u0001H\u0016J\t\u0010\u0099\u0001\u001A\u00020YH\u0016J\u008E\u0001\u0010\u009A\u0001\u001A\u0002022\b\u0010\u009B\u0001\u001A\u00030\u009C\u00012\u000F\u0010\u009D\u0001\u001A\n\u0012\u0004\u0012\u00020g\u0018\u00010f2\u000F\u0010\u009E\u0001\u001A\n\u0012\u0004\u0012\u00020g\u0018\u00010f2W\u0010\u009F\u0001\u001AR\u0012\u0016\u0012\u00140=\u00A2\u0006\u000F\b\u00A1\u0001\u0012\n\b\u00A2\u0001\u0012\u0005\b\b(\u00A3\u0001\u0012\u0016\u0012\u00140=\u00A2\u0006\u000F\b\u00A1\u0001\u0012\n\b\u00A2\u0001\u0012\u0005\b\b(\u00A4\u0001\u0012\u0017\u0012\u00150\u00A5\u0001\u00A2\u0006\u000F\b\u00A1\u0001\u0012\n\b\u00A2\u0001\u0012\u0005\b\b(\u00A6\u0001\u0012\u0004\u0012\u0002020\u00A0\u0001H\u0016J5\u0010\u00A7\u0001\u001A\u00020=2\b\u0010\u009B\u0001\u001A\u00030\u009C\u00012\u000F\u0010\u009D\u0001\u001A\n\u0012\u0004\u0012\u00020g\u0018\u00010f2\u000F\u0010\u009E\u0001\u001A\n\u0012\u0004\u0012\u00020g\u0018\u00010fH\u0002J5\u0010\u00A8\u0001\u001A\u0002022\u0007\u0010\u00A9\u0001\u001A\u0002092!\u0010\u00AA\u0001\u001A\u001C\u0012\u0005\u0012\u00030\u00AC\u0001\u0012\u0004\u0012\u0002020\u00AB\u0001j\n\u0012\u0005\u0012\u00030\u00AC\u0001`\u00AD\u0001H\u0016R\u000E\u0010\u0007\u001A\u00020\bX\u0082.\u00A2\u0006\u0002\n\u0000R\u0014\u0010\t\u001A\u00020\n8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b\u000B\u0010\fR\u000E\u0010\r\u001A\u00020\u000EX\u0082.\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000F\u001A\u00020\u0010X\u0082.\u00A2\u0006\u0002\n\u0000R\u001B\u0010\u0011\u001A\u00020\u00128BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001A\u0004\b\u0013\u0010\u0014R\u001B\u0010\u0017\u001A\u00020\u00188BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u001B\u0010\u001C\u001A\u0004\b\u0019\u0010\u001AR\u000E\u0010\u001D\u001A\u00020\u001EX\u0082.\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001F\u001A\u00020 X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001E\u0010!\u001A\u00020\"8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001E\u0010\'\u001A\u00020(8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0014\u0010-\u001A\u00020.X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b/\u00100\u00A8\u0006\u00AF\u0001"}, d2 = {"Lnet/daum/android/cafe/activity/write/article/CafeWriteArticleActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "Lnet/daum/android/cafe/external/editor/plugin/attach/KeditorUploadableAttacher;", "Lnet/daum/android/cafe/external/editor/plugin/attach/KeditorItemAttacher;", "Lnet/daum/android/cafe/external/editor/plugin/attach/KeditorOpenGraphLoader;", "<init>", "()V", "binding", "Lnet/daum/android/cafe/databinding/ActivityWriteArticleBinding;", "keditor", "Lcom/kakao/keditor/KeditorView;", "getKeditor", "()Lcom/kakao/keditor/KeditorView;", "progressDialog", "Lnet/daum/android/cafe/widget/progressdialog/CafeProgressDialog;", "oldDraftManager", "Lnet/daum/android/cafe/activity/write/memo/manager/TempMemoWriteManager;", "viewModel", "Lnet/daum/android/cafe/activity/write/article/CafeWriteArticleViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/write/article/CafeWriteArticleViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "openGraphLoadViewModel", "Lnet/daum/android/cafe/activity/write/article/opengraph/OpenGraphLoadViewModel;", "getOpenGraphLoadViewModel", "()Lnet/daum/android/cafe/activity/write/article/opengraph/OpenGraphLoadViewModel;", "openGraphLoadViewModel$delegate", "Lkotlin/Lazy;", "uploadProgressDialog", "Lnet/daum/android/cafe/widget/UploadProgressDialog;", "sharedDelegator", "Lnet/daum/android/cafe/activity/write/article/ContentSharedDelegator;", "photoEditor", "Lcom/kakao/kphotopicker/PhotoEditor;", "getPhotoEditor", "()Lcom/kakao/kphotopicker/PhotoEditor;", "setPhotoEditor", "(Lcom/kakao/kphotopicker/PhotoEditor;)V", "photoPicker", "Lnet/daum/android/cafe/external/editor/PhotoPicker;", "getPhotoPicker", "()Lnet/daum/android/cafe/external/editor/PhotoPicker;", "setPhotoPicker", "(Lnet/daum/android/cafe/external/editor/PhotoPicker;)V", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initProgress", "initViewModelObserve", "openBrowser", "redirectUrl", "", "showDialogContainBannedWordInWrite", "showAlertDialogMessage", "resId", "", "scrollTop", "onRequestMoveMemoWrite", "fldId", "showDialogConfirmMoveMemo", "moveMemoWrite", "confirmChangeBoard", "board", "Lnet/daum/android/cafe/activity/write/article/data/dto/BoardHasCDMTemplate;", "head", "applyBoardAndReloadContent", "headCont", "updateSelectBoardView", "selectedBoard", "Lnet/daum/android/cafe/model/Board;", "updateTitleFocus", "getSubjectColorSelector", "Lcom/kakao/keditor/plugin/itemspec/paragraph/overlay/ColorPickerOverlayMenu;", "softInputOverlay", "Lnet/daum/android/cafe/activity/write/article/util/softinput/SoftInputOverlay;", "colorType", "Lcom/kakao/keditor/plugin/attrs/text/ColorType;", "initView", "initDebug", "onClickDraftList", "initSubjectToolbar", "setTitleColorButtonSelected", "isSelected", "", "updateTitleColorAccessibility", "setSubjectToolbarVisible", "hasFocus", "hasHtmlItemInEditor", "onClickPostDraft", "finish", "draftArticle", "processAttachUpload", "action", "Lnet/daum/android/cafe/activity/write/article/CafePostAction;", "showUploadFail", "uploadFailedItems", "", "Lcom/kakao/keditor/plugin/attrs/item/Uploadable;", "onClickPostArticle", "doAfterUpload", "postArticle", "getInvalidCause", "Lnet/daum/android/cafe/activity/write/article/data/NotValidCause;", "isAlbumBoardButHasNotImage", "getPlainTextSubject", "requestDraftList", "showDialogForSelectDraftList", "startOldDraftList", "startDraftList", "showSelectBoardDialog", "boards", "showSelectHeadDialog", "heads", "getBoardNameList", "", "initEditor", "startSetting", "showAlert", "message", "initOldEditorTempWriteManager", "onRequestPermissionsResult", "requestCode", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onActivityResult", "resultCode", "data", "Landroid/content/Intent;", "onResume", "sendTiaraLog", "article", "Lnet/daum/android/cafe/model/Article;", "onDraftResult", "applyDraftContent", "isModifiedContent", "showCloseOrTempSaveDialog", "showCloseOrContinueWriteDialog", "checkFileAttachAvailable", "checkForFileAttach", "attachItems", "Lcom/kakao/keditor/plugin/itemspec/file/FileItem;", "attach", "Lkotlin/Function0;", "Lnet/daum/android/cafe/extension/CafeAction;", "checkNewPollAttachAvailable", "requestAttachableCount", "type", "Lnet/daum/android/cafe/external/editor/plugin/attach/KeditorUploadableType;", "fixedItems", "updatedItems", "response", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "count", "total", "", "maxBytes", "getCurrentAttachCount", "loadOpenGraph", "url", "callback", "Lkotlin/Function1;", "Lnet/daum/android/cafe/external/editor/plugin/attach/KeditorOpenGraphLoadResult;", "Lnet/daum/android/cafe/extension/CafeConsumer;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeWriteArticleActivity extends T implements b, i, m {
    public static final int $stable;
    public final CafeWriteArticleActivity.special..inlined.cafeViewModels.default.1 A;
    public final ViewModelLazy B;
    public y C;
    public static final s Companion;
    public final Q D;
    public final A E;
    public static final z[] F;
    public static String G;
    public PhotoEditor photoEditor;
    public net.daum.android.cafe.external.editor.i photoPicker;
    public Ib.z x;
    public c y;
    public u z;

    static {
        CafeWriteArticleActivity.F = new z[]{com.google.common.base.z.t(CafeWriteArticleActivity.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/write/article/CafeWriteArticleViewModel;", 0)};
        CafeWriteArticleActivity.Companion = new s(null);
        CafeWriteArticleActivity.$stable = 8;
        CafeWriteArticleActivity.G = "";
    }

    public CafeWriteArticleActivity() {
        super();
        h h0 = new h(this, 9);
        this.A = new CafeWriteArticleActivity.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), null, h0, this, null);
        net.daum.android.cafe.activity.write.article.CafeWriteArticleActivity.special..inlined.viewModels.default.1 cafeWriteArticleActivity$special$$inlined$viewModels$default$10 = new a() {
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
        this.B = new ViewModelLazy(G.getOrCreateKotlinClass(OpenGraphLoadViewModel.class), new a() {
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
        }, cafeWriteArticleActivity$special$$inlined$viewModels$default$10, new a(this) {
            final a $extrasProducer;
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

            public final n1.c invoke() {
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    n1.c c0 = (n1.c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
        this.D = new Q(this, new j(this, 1));
        this.E = new A(this);
    }

    public static final void access$doAfterUpload(CafeWriteArticleActivity cafeWriteArticleActivity0, net.daum.android.cafe.activity.write.article.c c0) {
        String s;
        if(!cafeWriteArticleActivity0.k().uploadFailedItems().isEmpty()) {
            Uploadable uploadable0 = (Uploadable)s0.first(cafeWriteArticleActivity0.k().uploadFailedItems());
            if(uploadable0 instanceof ImageUploadable) {
                s = cafeWriteArticleActivity0.getString(Z0.Common_message_upload_image);
            }
            else if(uploadable0 instanceof VideoUploadable) {
                s = cafeWriteArticleActivity0.getString(Z0.Common_message_upload_video);
            }
            else {
                s = uploadable0 instanceof FileUploadable ? cafeWriteArticleActivity0.getString(Z0.Common_message_upload_attachfile) : "";
            }
            kotlin.jvm.internal.A.checkNotNull(s);
            new xd.m(cafeWriteArticleActivity0, 0, 2, null).setTitle(s).setPositiveButton(Z0.ok, new net.daum.android.cafe.activity.profile.view.G(6)).show();
            return;
        }
        if(c0 instanceof net.daum.android.cafe.activity.write.article.a) {
            cafeWriteArticleActivity0.j(((net.daum.android.cafe.activity.write.article.a)c0).isFinish());
            return;
        }
        if(!(c0 instanceof net.daum.android.cafe.activity.write.article.b)) {
            throw new NoWhenBranchMatchedException();
        }
        cafeWriteArticleActivity0.l().removeNotAttachedItem(cafeWriteArticleActivity0.k().allUploadableItems());
        String s1 = cafeWriteArticleActivity0.k().exportToJson();
        cafeWriteArticleActivity0.l().postArticle(s1);
    }

    public static final y access$getUploadProgressDialog$p(CafeWriteArticleActivity cafeWriteArticleActivity0) {
        return cafeWriteArticleActivity0.C;
    }

    public static final boolean access$isModifiedContent(CafeWriteArticleActivity cafeWriteArticleActivity0) {
        return cafeWriteArticleActivity0.k().isModified();
    }

    public static final void access$setSubjectToolbarVisible(CafeWriteArticleActivity cafeWriteArticleActivity0, boolean z) {
        cafeWriteArticleActivity0.n(z);
    }

    public static final void access$showCloseOrContinueWriteDialog(CafeWriteArticleActivity cafeWriteArticleActivity0) {
        cafeWriteArticleActivity0.p();
    }

    public static final void access$showCloseOrTempSaveDialog(CafeWriteArticleActivity cafeWriteArticleActivity0) {
        cafeWriteArticleActivity0.q();
    }

    public static final void access$updateTitleColorAccessibility(CafeWriteArticleActivity cafeWriteArticleActivity0) {
        cafeWriteArticleActivity0.s();
    }

    @Override  // Ob.b
    public boolean checkFileAttachAvailable() {
        KeditorView keditorView0 = this.k();
        int v = this.l().getTotalAttachFileBytes();
        return Ob.a.INSTANCE.checkFileAttachAvailable(KeditorAttachConst.CAFE, keditorView0, 1, v);
    }

    @Override  // Ob.b
    public void checkForFileAttach(List list0, a a0) {
        kotlin.jvm.internal.A.checkNotNullParameter(list0, "attachItems");
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "attach");
        KeditorView keditorView0 = this.k();
        int v = this.l().getTotalAttachFileBytes();
        Ob.a.INSTANCE.checkForFileAttach(KeditorAttachConst.CAFE, keditorView0, list0, a0, v);
    }

    @Override  // Ob.b
    public boolean checkNewPollAttachAvailable() {
        KeditorView keditorView0 = this.k();
        return Ob.j.INSTANCE.checkPollAttachAvailable(KeditorAttachConst.CAFE, keditorView0);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final androidx.activity.G getOnBackPressedCallback() {
        return this.E;
    }

    public final PhotoEditor getPhotoEditor() {
        PhotoEditor photoEditor0 = this.photoEditor;
        if(photoEditor0 != null) {
            return photoEditor0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("photoEditor");
        return null;
    }

    public final net.daum.android.cafe.external.editor.i getPhotoPicker() {
        net.daum.android.cafe.external.editor.i i0 = this.photoPicker;
        if(i0 != null) {
            return i0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("photoPicker");
        return null;
    }

    public final void h(BoardHasCDMTemplate boardHasCDMTemplate0, String s) {
        this.l().applySelected(boardHasCDMTemplate0, s);
        if(boardHasCDMTemplate0.getTemplate().length() > 0) {
            KeditorView.load$default(this.k(), boardHasCDMTemplate0.getTemplate(), null, 2, null);
            return;
        }
        if(boardHasCDMTemplate0.isNickcover()) {
            KeEvent.INSTANCE.postInScope(ResetAllItems.INSTANCE);
        }
    }

    public final void i(Intent intent0) {
        CafeWriteArticleViewModel cafeWriteArticleViewModel0 = this.l();
        g g0 = DraftListActivity.Companion;
        cafeWriteArticleViewModel0.setDraftId(g0.getId(intent0));
        this.l().setDraftAddedFiles(g0.getContent(intent0));
        Ib.z z0 = this.x;
        if(z0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        Spanned spanned0 = g0.getTitle(intent0);
        z0.subjectField.setText(spanned0);
        String s = g0.getCDM(intent0);
        KeditorView.load$default(this.k(), s, null, 2, null);
    }

    public final void j(boolean z) {
        this.l().removeNotAttachedItem(this.k().allUploadableItems());
        String s = this.k().exportToJson();
        this.l().requestPostDraft(s, z);
    }

    public final KeditorView k() {
        Ib.z z0 = this.x;
        if(z0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        kotlin.jvm.internal.A.checkNotNullExpressionValue(z0.keditorView, "keditorView");
        return z0.keditorView;
    }

    public final CafeWriteArticleViewModel l() {
        return (CafeWriteArticleViewModel)this.A.getValue(this, CafeWriteArticleActivity.F[0]);
    }

    @Override  // Ob.i
    public void loadOpenGraph(String s, l l0) {
        kotlin.jvm.internal.A.checkNotNullParameter(s, "url");
        kotlin.jvm.internal.A.checkNotNullParameter(l0, "callback");
        ((OpenGraphLoadViewModel)this.B.getValue()).loadOpenGraph(s, l0);
    }

    public final void m(boolean z) {
        if(this.k().hasLocalUploadableItems()) {
            net.daum.android.cafe.activity.write.article.a a0 = new net.daum.android.cafe.activity.write.article.a(z);
            this.l().uploadItems(this.k().localUploadableItems(), a0);
            return;
        }
        if(((Boolean)k.runBlocking$default(null, new CafeWriteArticleActivity.hasHtmlItemInEditor.1(this, null), 1, null)).booleanValue()) {
            new xd.m(this, 0, 2, null).setTitle(Z0.alert_html_item_removed_on_draft).setPositiveButton(Z0.ok, new P(this, z, 1)).setNegativeButton(Z0.BoardFragment_notice_on, new net.daum.android.cafe.activity.write.article.i(this, 4)).show();
            return;
        }
        this.j(z);
    }

    public final void n(boolean z) {
        Ib.z z1 = this.x;
        Ib.z z2 = null;
        if(z1 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z1 = null;
        }
        ViewKt.setVisibleOrGone(z1.subjectFieldToolbar, z);
        Ib.z z3 = this.x;
        if(z3 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z3 = null;
        }
        boolean z4 = false;
        boolean z5 = z && this.l().isBoardManagerOrAdmin();
        ViewKt.setVisibleOrGone(z3.btnSubjectBold, z5);
        Ib.z z6 = this.x;
        if(z6 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z6 = null;
        }
        TextColorMenuBtnView textColorMenuBtnView0 = z6.btnSubjectColor;
        if(z && this.l().isBoardManagerOrAdmin()) {
            z4 = true;
        }
        ViewKt.setVisibleOrGone(textColorMenuBtnView0, z4);
        Ib.z z7 = this.x;
        if(z7 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            z2 = z7;
        }
        ViewKt.setVisibleOrGone(z2.keditorToolbar, !z);
    }

    public final void o(boolean z) {
        Ib.z z1 = this.x;
        if(z1 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z1 = null;
        }
        z1.btnSubjectColor.setSelected(z);
        this.s();
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onActivityResult(int v, int v1, Intent intent0) {
        super.onActivityResult(v, v1, intent0);
        u u0 = this.z;
        u u1 = null;
        if(u0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("oldDraftManager");
            u0 = null;
        }
        u0.initTempWriteCount();
        this.k().onActivityResult(v, v1, intent0);
        if(v1 == -1) {
            if(v == RequestCode.WRITE_ACTIVITY_MEMO_TEMP_WRITE_ARTICLE_LIST.getCode()) {
                if(intent0 != null) {
                    int v2 = w.getTempWriteArticleId(this, intent0);
                    u u2 = this.z;
                    if(u2 == null) {
                        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("oldDraftManager");
                    }
                    else {
                        u1 = u2;
                    }
                    u1.setTempWriteArticle(v2);
                }
            }
            else if(v == RequestCode.WRITE_ACTIVITY_ARTICLE_TEMP_WRITE_ARTICLE_LIST.getCode()) {
                if(intent0 != null) {
                    if(this.k().isEmpty()) {
                        Ib.z z0 = this.x;
                        if(z0 == null) {
                            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                            z0 = null;
                        }
                        if(z0.subjectField.getText().toString().length() == 0) {
                            this.i(intent0);
                            return;
                        }
                    }
                    new xd.m(this, 0, 2, null).setTitle(Z0.TempWriteManager_dialog_title_load).setPositiveButton(Z0.ok, new net.daum.android.cafe.activity.write.article.m(this, intent0, 0)).setNegativeButton(Z0.cancel, new net.daum.android.cafe.activity.profile.view.G(4)).show();
                }
            }
            else if(v == RequestCode.SETTING_ACTIVITY_WRITE.getCode() && intent0 != null) {
                this.l().setSetting(((Setting)net.daum.android.cafe.extension.y.requireSerializableExtraCompat(intent0, "WRITE_ARTICLE_SETTING_INFO", Setting.class)));
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.write.article.T
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        Ib.z z0 = Ib.z.inflate(this.getLayoutInflater());
        kotlin.jvm.internal.A.checkNotNullExpressionValue(z0, "inflate(...)");
        this.x = z0;
        Ib.z z1 = null;
        if(z0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        this.setContentView(z0.getRoot());
        c c0 = c.Companion.getInstance(this);
        this.y = c0;
        if(c0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("progressDialog");
            c0 = null;
        }
        boolean z2 = false;
        c0.setCancelable(false);
        c c1 = this.y;
        if(c1 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("progressDialog");
            c1 = null;
        }
        c1.afterSetContentView();
        this.C = new y(this, new j(this, 0));
        KeditorBuilderKt.keditor(this, new h(this, 0));
        Keditor keditor0 = Keditor.INSTANCE;
        Ib.z z3 = this.x;
        if(z3 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z3 = null;
        }
        kotlin.jvm.internal.A.checkNotNullExpressionValue(z3.keditorView, "keditorView");
        keditor0.initEditorView(z3.keditorView);
        Ib.z z4 = this.x;
        if(z4 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z4 = null;
        }
        h h0 = new h(this, 6);
        z4.keditorToolbar.onExtraClicked(h0);
        net.daum.android.cafe.activity.write.article.w w0 = new net.daum.android.cafe.activity.write.article.w(this);
        c c2 = this.y;
        if(c2 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("progressDialog");
            c2 = null;
        }
        u u0 = new u(this, c2, w0);
        this.z = u0;
        u0.exceptItemSavedBy316AfterVersion();
        u u1 = this.z;
        if(u1 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("oldDraftManager");
            u1 = null;
        }
        u1.initTempWriteCount();
        FlowKt.launchWithLifecycle$default(this.l().getPostProgressFlow(), this, null, new CafeWriteArticleActivity.initViewModelObserve.1(this, null), 2, null);
        this.l().getSelectedBoard().observe(this, new B(new h(this, 1)));
        this.l().getEventAskChangeBoard().observe(this, new B(new h(this, 2)));
        this.l().getHeads().observe(this, new B(new h(this, 3)));
        FlowKt.launchWithLifecycle$default(this.l().getSelectedHead(), this, null, new CafeWriteArticleActivity.initViewModelObserve.5(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.l().getSubjectText(), this, null, new CafeWriteArticleActivity.initViewModelObserve.6(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.l().getSubjectBold(), this, null, new CafeWriteArticleActivity.initViewModelObserve.7(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.l().getSubjectColor(), this, null, new CafeWriteArticleActivity.initViewModelObserve.8(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.l().getCdmJson(), this, null, new CafeWriteArticleActivity.initViewModelObserve.9(this, null), 2, null);
        this.l().getEventLoadingStatus().observe(this, new net.daum.android.cafe.activity.write.article.k(this));
        FlowKt.launchWithLifecycle$default(this.l().getDraftsCount(), this, null, new CafeWriteArticleActivity.initViewModelObserve.11(this, null), 2, null);
        this.l().getEventValidation().observe(this, new B(new h(this, 4)));
        this.l().getEventApiError().observe(this, new B(new h(this, 5)));
        FlowKt.launchWithLifecycle$default(this.l().getEditMode(), this, null, new CafeWriteArticleActivity.initViewModelObserve.14(this, null), 2, null);
        this.l().getEventDraft().observe(this, new B(new h(this, 7)));
        this.l().getEventComplete().observe(this, new B(new h(this, 8)));
        Ib.z z5 = this.x;
        if(z5 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z5 = null;
        }
        z5.subjectFieldToolbar.setVisibility(8);
        if(SettingManager.isReduceTitleSizeSetting()) {
            Ib.z z6 = this.x;
            if(z6 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
                z6 = null;
            }
            z6.subjectField.setTextSize(16.0f);
        }
        Ib.z z7 = this.x;
        if(z7 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z7 = null;
        }
        p p0 = new p(this);
        z7.subjectField.setOnFocusChangeListener(p0);
        Ib.z z8 = this.x;
        if(z8 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z8 = null;
        }
        q q0 = new q(this, 0);
        z8.btnSubjectBold.setOnClickListener(q0);
        Ib.z z9 = this.x;
        if(z9 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z9 = null;
        }
        q q1 = new q(this, 1);
        z9.btnSetting.setOnClickListener(q1);
        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
        d d0 = e.Companion;
        Ib.z z10 = this.x;
        if(z10 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z10 = null;
        }
        kotlin.jvm.internal.A.checkNotNullExpressionValue(z10.subjectFieldToolbar, "subjectFieldToolbar");
        e e0 = d0.withRootViewOf(z10.subjectFieldToolbar);
        e0.setFrameChangeListener(new r(ref$ObjectRef0, this));
        ref$ObjectRef0.element = new wb.b(e0);
        Ib.z z11 = this.x;
        if(z11 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z11 = null;
        }
        A9.b b0 = new A9.b(this, 6, ref$ObjectRef0, e0);
        z11.btnSubjectColor.setOnClickListener(b0);
        Ib.z z12 = this.x;
        if(z12 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z12 = null;
        }
        TextView textView0 = z12.writeArticleSelectedBoardName;
        if(this.l().getWriteType() == WriteType.Write) {
            z2 = true;
        }
        textView0.setEnabled(z2);
        Ib.z z13 = this.x;
        if(z13 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z13 = null;
        }
        kotlin.jvm.internal.A.checkNotNullExpressionValue(z13.btnTempArticleList, "btnTempArticleList");
        j j0 = new j(this, 2);
        ViewKt.onClick$default(z13.btnTempArticleList, 0L, 0, false, false, false, j0, 0x1F, null);
        Ib.z z14 = this.x;
        if(z14 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z14 = null;
        }
        kotlin.jvm.internal.A.checkNotNullExpressionValue(z14.keditorBtnTempSave, "keditorBtnTempSave");
        j j1 = new j(this, 3);
        ViewKt.onClick$default(z14.keditorBtnTempSave, 0L, 0, false, false, false, j1, 0x1F, null);
        Ib.z z15 = this.x;
        if(z15 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z15 = null;
        }
        kotlin.jvm.internal.A.checkNotNullExpressionValue(z15.btnPost, "btnPost");
        j j2 = new j(this, 4);
        ViewKt.onClick$default(z15.btnPost, 0L, 0, false, false, false, j2, 0x1F, null);
        Ib.z z16 = this.x;
        if(z16 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z16 = null;
        }
        kotlin.jvm.internal.A.checkNotNullExpressionValue(z16.llSelectBoard, "llSelectBoard");
        j j3 = new j(this, 5);
        ViewKt.onClick$default(z16.llSelectBoard, 0L, 0, false, false, false, j3, 0x1F, null);
        Ib.z z17 = this.x;
        if(z17 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z17 = null;
        }
        kotlin.jvm.internal.A.checkNotNullExpressionValue(z17.btnSelectHead, "btnSelectHead");
        j j4 = new j(this, 6);
        ViewKt.onClick$default(z17.btnSelectHead, 0L, 0, false, false, false, j4, 0x1F, null);
        Ib.z z18 = this.x;
        if(z18 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z18 = null;
        }
        kotlin.jvm.internal.A.checkNotNullExpressionValue(z18.btnClose, "btnClose");
        j j5 = new j(this, 7);
        ViewKt.onClick$default(z18.btnClose, 0L, 0, false, false, false, j5, 0x1F, null);
        Ib.z z19 = this.x;
        if(z19 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z19 = null;
        }
        kotlin.jvm.internal.A.checkNotNullExpressionValue(z19.subjectField, "subjectField");
        x x0 = new x(this);
        z19.subjectField.addTextChangedListener(x0);
        Ib.z z20 = this.x;
        if(z20 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z20 = null;
        }
        kotlin.jvm.internal.A.checkNotNullExpressionValue(z20.subjectField, "subjectField");
        net.daum.android.cafe.activity.write.article.y y0 = new net.daum.android.cafe.activity.write.article.y(this);
        z20.subjectField.addTextChangedListener(y0);
        Ib.z z21 = this.x;
        if(z21 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z21 = null;
        }
        kotlin.jvm.internal.A.checkNotNullExpressionValue(z21.subjectField, "subjectField");
        Ca.c c3 = new Ca.c(23);
        X.setEnterFilter(z21.subjectField, c3);
        Ib.z z22 = this.x;
        if(z22 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z22 = null;
        }
        kotlin.jvm.internal.A.checkNotNullExpressionValue(z22.subjectField, "subjectField");
        net.daum.android.cafe.activity.write.article.z z23 = new net.daum.android.cafe.activity.write.article.z(this);
        z22.subjectField.addTextChangedListener(z23);
        if(net.daum.android.cafe.util.setting.l.isDev()) {
            Ib.z z24 = this.x;
            if(z24 == null) {
                kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                z1 = z24;
            }
            net.daum.android.cafe.activity.write.article.l l0 = new net.daum.android.cafe.activity.write.article.l(this);
            z1.btnClose.setOnLongClickListener(l0);
        }
        this.D.injectSharedContent();
    }

    @Override  // androidx.fragment.app.O
    public void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
        kotlin.jvm.internal.A.checkNotNullParameter(arr_s, "permissions");
        kotlin.jvm.internal.A.checkNotNullParameter(arr_v, "grantResults");
        super.onRequestPermissionsResult(v, arr_s, arr_v);
        this.D.onResultForSharedPermission(v, arr_s, arr_v);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity
    public final void onResume() {
        super.onResume();
        this.l().updateDraftsCount$app_prodRelease();
    }

    public final void p() {
        new xd.m(this, 0, 2, null).setTitle(Z0.WriteFragment_dialog_title_cancel).setMessage(Z0.WriteFragment_dialog_title_cancel_message).setNeutralButton(Z0.WriteFragment_dialog_title_cancel_continue_write, new net.daum.android.cafe.activity.profile.view.G(8)).setPositiveButton(Z0.WriteFragment_dialog_title_cancel_exit_button, new net.daum.android.cafe.activity.write.article.i(this, 5)).setUseDpText().show();
    }

    public final void q() {
        new xd.m(this, 0, 2, null).setTitle(Z0.WriteFragment_dialog_title_cancel).setMessage(Z0.WriteFragment_dialog_title_cancel_message).setNeutralButton(Z0.WriteFragment_dialog_title_cancel_save_temp_button, new net.daum.android.cafe.activity.write.article.i(this, 0)).setPositiveButton(Z0.WriteFragment_dialog_title_cancel_exit_button, new net.daum.android.cafe.activity.write.article.i(this, 1)).setUseDpText().show();
    }

    public final void r() {
        net.daum.android.cafe.activity.write.article.setting.d d0 = SettingWriteActivity.Companion;
        Board board0 = (Board)this.l().getSelectedBoard().getValue();
        if(board0 == null) {
            board0 = new Board();
        }
        d0.startActivity(this, board0, this.l().getMember(), this.l().getSetting());
    }

    @Override  // Ob.m
    public void requestAttachableCount(KeditorUploadableType keditorUploadableType0, List list0, List list1, U7.q q0) {
        kotlin.jvm.internal.A.checkNotNullParameter(keditorUploadableType0, "type");
        kotlin.jvm.internal.A.checkNotNullParameter(q0, "response");
        this.l().removeNotAttachedItem(this.k().allUploadableItems());
        int v = list1 == null || list1.isEmpty() ? this.l().getCurrentAttachCount(keditorUploadableType0, this.k().localUploadableItems()) : this.l().getCurrentAttachCountWhileEditing(keditorUploadableType0, list0, list1);
        Ob.l.INSTANCE.requestAttachableCount(this, KeditorAttachConst.CAFE, keditorUploadableType0, v, q0);
    }

    public final void s() {
        ColorType colorType0 = (ColorType)((net.daum.android.cafe.v5.presentation.base.i)this.l().getSubjectColor()).getValue();
        Ib.z z0 = this.x;
        Ib.z z1 = null;
        if(z0 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
            z0 = null;
        }
        TextColorMenuBtnView textColorMenuBtnView0 = z0.btnSubjectColor;
        kotlin.jvm.internal.A.checkNotNullExpressionValue(textColorMenuBtnView0, "btnSubjectColor");
        kotlin.reflect.d d0 = G.getOrCreateKotlinClass(Button.class);
        net.daum.android.cafe.activity.write.article.X x0 = new net.daum.android.cafe.activity.write.article.X(colorType0, this, 2);
        Ib.z z2 = this.x;
        if(z2 == null) {
            kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            z1 = z2;
        }
        net.daum.android.cafe.extension.j.applyAccessibilityInfo$default(textColorMenuBtnView0, d0, x0, this.getString((z1.btnSubjectColor.isSelected() ? Z0.acc_fold : Z0.acc_unfold)), null, null, null, 56, null);
    }

    public final void setPhotoEditor(PhotoEditor photoEditor0) {
        kotlin.jvm.internal.A.checkNotNullParameter(photoEditor0, "<set-?>");
        this.photoEditor = photoEditor0;
    }

    public final void setPhotoPicker(net.daum.android.cafe.external.editor.i i0) {
        kotlin.jvm.internal.A.checkNotNullParameter(i0, "<set-?>");
        this.photoPicker = i0;
    }
}

