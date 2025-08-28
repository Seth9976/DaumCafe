package net.daum.android.cafe.activity.write.memo;

import Ab.o;
import Ab.u;
import Ab.v;
import Ab.w;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import java.io.Serializable;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.write.article.data.WriteType;
import net.daum.android.cafe.activity.write.article.data.dto.BoardInfoWithTemplate;
import net.daum.android.cafe.activity.write.memo.constants.WriteContentType;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.ArticleForUpdate;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.write.AttachableImage;
import net.daum.android.cafe.model.write.WritableBoardListResult;
import net.daum.android.cafe.model.write.WritableDataInfo;
import net.daum.android.cafe.model.write.WriteArticleEntity;
import net.daum.android.cafe.model.write.WriteArticleSettingInfo;
import net.daum.android.cafe.util.C0;
import net.daum.android.cafe.util.x0;
import xd.m;
import zb.c;
import zb.d;

@Metadata(d1 = {"\u0000\u00C8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 }2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001}B\u0007\u00A2\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010.\u001A\u00020/2\b\u00100\u001A\u0004\u0018\u000101H\u0016J\b\u00102\u001A\u00020/H\u0002J&\u00103\u001A\u0004\u0018\u0001042\u0006\u00105\u001A\u0002062\b\u00107\u001A\u0004\u0018\u0001082\b\u00100\u001A\u0004\u0018\u000101H\u0016J\u001A\u00109\u001A\u00020/2\u0006\u0010:\u001A\u0002042\b\u00100\u001A\u0004\u0018\u000101H\u0016J\b\u0010;\u001A\u00020/H\u0002J\b\u0010<\u001A\u00020/H\u0002J\b\u0010=\u001A\u00020/H\u0002J\b\u0010>\u001A\u00020/H\u0002J\u0010\u0010?\u001A\u00020/2\b\u0010\u0018\u001A\u0004\u0018\u00010\u0019J\b\u0010@\u001A\u00020/H\u0016J\b\u0010A\u001A\u00020/H\u0016J\b\u0010B\u001A\u00020\u001BH\u0002J\b\u0010C\u001A\u00020/H\u0016J\u0010\u0010D\u001A\u00020/2\u0006\u0010E\u001A\u00020\u000EH\u0016J\u0012\u0010F\u001A\u00020/2\b\u0010G\u001A\u0004\u0018\u00010HH\u0016J\b\u0010I\u001A\u00020/H\u0002J\u0010\u0010J\u001A\u00020/2\u0006\u0010K\u001A\u00020LH\u0016J\b\u0010M\u001A\u00020/H\u0002J\b\u0010N\u001A\u00020/H\u0002J\u0010\u0010O\u001A\u00020/2\u0006\u0010P\u001A\u00020QH\u0016J\b\u0010R\u001A\u00020/H\u0016J\u0010\u0010S\u001A\u00020/2\u0006\u0010T\u001A\u00020\u0011H\u0016J\u0010\u0010U\u001A\u00020/2\u0006\u0010T\u001A\u00020\u0011H\u0002J\b\u0010V\u001A\u00020/H\u0002J\u0010\u0010W\u001A\u00020/2\u0006\u0010X\u001A\u00020YH\u0016J\u000E\u0010Z\u001A\u00020/2\u0006\u0010[\u001A\u00020 J\u0010\u0010\\\u001A\u00020/2\u0006\u0010]\u001A\u00020 H\u0016J\u0016\u0010^\u001A\u00020/2\u000E\u0010_\u001A\n\u0012\u0004\u0012\u00020a\u0018\u00010`J\u0010\u0010b\u001A\u00020/2\b\u0010c\u001A\u0004\u0018\u00010aJ\b\u0010d\u001A\u00020/H\u0016J\u0010\u0010e\u001A\u00020/2\u0006\u0010f\u001A\u00020\u001BH\u0016J\u0010\u0010g\u001A\u00020/2\u0006\u0010h\u001A\u00020aH\u0016J\u0010\u0010i\u001A\u00020/2\u0006\u0010h\u001A\u00020aH\u0016J\u0012\u0010j\u001A\u00020/2\b\u0010k\u001A\u0004\u0018\u00010lH\u0016J\u0012\u0010m\u001A\u00020/2\b\u0010n\u001A\u0004\u0018\u00010\u000EH\u0016J\u0010\u0010o\u001A\u00020/2\b\u0010k\u001A\u0004\u0018\u00010lJ\u0006\u0010p\u001A\u00020/J\u0006\u0010q\u001A\u00020\u0019J\b\u0010r\u001A\u00020/H\u0002J\u000E\u0010s\u001A\u00020/2\u0006\u0010t\u001A\u00020 J\u0010\u0010u\u001A\u00020/2\u0006\u0010v\u001A\u00020 H\u0016J\u0010\u0010w\u001A\u00020/2\u0006\u0010x\u001A\u00020\u0019H\u0016J\u0010\u0010y\u001A\u00020\u001B2\u0006\u0010\u0018\u001A\u00020\u0019H\u0002J\u0010\u0010z\u001A\u00020/2\u0006\u0010x\u001A\u00020\u0019H\u0002J\u0006\u0010{\u001A\u00020/J\b\u0010|\u001A\u00020/H\u0002R\u001B\u0010\u0007\u001A\u00020\b8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000B\u0010\f\u001A\u0004\b\t\u0010\nR\u0010\u0010\r\u001A\u0004\u0018\u00010\u000EX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u000F\u001A\u0004\u0018\u00010\u000EX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001A\u0004\u0018\u00010\u0011X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0012\u001A\u00020\u0013X\u0082.\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001A\u0004\u0018\u00010\u0015X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001A\u0004\u0018\u00010\u0017X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001A\u0004\u0018\u00010\u0019X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001A\u001A\u00020\u001BX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001E\u0010\u001D\u001A\u00020\u001B2\u0006\u0010\u001C\u001A\u00020\u001B@BX\u0086\u000E\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001D\u0010\u001ER\u000E\u0010\u001F\u001A\u00020 X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010!\u001A\u00020 X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\"\u001A\u0004\u0018\u00010#X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010$\u001A\u0004\u0018\u00010%X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010&\u001A\u0004\u0018\u00010\'X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010(\u001A\u00020\u001BX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010)\u001A\u0004\u0018\u00010\u000EX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010*\u001A\u00020+X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b,\u0010-\u00A8\u0006~"}, d2 = {"Lnet/daum/android/cafe/activity/write/memo/WriteFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "Lnet/daum/android/cafe/activity/write/memo/listener/WriteDataManagerListener;", "Lnet/daum/android/cafe/activity/write/memo/listener/WriteFragmentViewListener;", "Lnet/daum/android/cafe/activity/write/memo/manager/TempWriteDataManagerListener;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/activity/write/memo/WriteMemoViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/write/memo/WriteMemoViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "grpCode", "", "fldId", "articleFromParam", "Lnet/daum/android/cafe/model/Article;", "writeType", "Lnet/daum/android/cafe/activity/write/article/data/WriteType;", "progressDialog", "Lnet/daum/android/cafe/widget/progressdialog/CafeProgressDialog;", "viewController", "Lnet/daum/android/cafe/activity/write/memo/view/WriteFragmentViewController;", "writeArticleEntity", "Lnet/daum/android/cafe/model/write/WriteArticleEntity;", "isWriteFromShare", "", "value", "isUpdateArticleMode", "()Z", "updateDataId", "", "tempArticleId", "loadWriteDataManager", "Lnet/daum/android/cafe/activity/write/memo/manager/LoadWriteDataManager;", "saveWriteDataManager", "Lnet/daum/android/cafe/activity/write/memo/manager/SaveWriteDataManager;", "tempWriteManager", "Lnet/daum/android/cafe/activity/write/memo/manager/TempMemoWriteManager;", "isAutoSaveWhenPauseByNoUserAction", "lastRequestFldid", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initData", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "doAfterViews", "initListener", "initDataFromIntent", "loadCafeBoardList", "setWriteArticleEntity", "onResume", "onPause", "enableToAutoSave", "finishWrite", "failedWriteWithSpam", "resultMessage", "resultArticleTemplateBoard", "boardInfoWithTemplate", "Lnet/daum/android/cafe/activity/write/article/data/dto/BoardInfoWithTemplate;", "showRetryAlert", "initCafeBoardList", "result", "Lnet/daum/android/cafe/model/write/WritableBoardListResult;", "initDataByWriteType", "restoreWriteArticleEntity", "initFormsFromArticleForUpdate", "articleForUpdate", "Lnet/daum/android/cafe/model/ArticleForUpdate;", "retryWriteArticle", "finishWriteActivityWithSuccess", "article", "sendTiaraLog", "finishWithRemovingAutoSavedArticle", "onSelectBoard", "board", "Lnet/daum/android/cafe/model/Board;", "performIconClick", "requestCode", "startPickPhotoActivity", "imageCount", "addAttachableImage", "attachableImageList", "", "Lnet/daum/android/cafe/model/write/AttachableImage;", "applyEditedPhoto", "editedAttachableImage", "startTempWriteArticleListActivity", "saveTempWriteArticle", "finish", "previewPhoto", "attachableImage", "goToEditPhoto", "goToWriteArticleSetting", "writeArticleSettingInfo", "Lnet/daum/android/cafe/model/write/WriteArticleSettingInfo;", "requestArticleTemplateBoard", "fldid", "applyWriteArticleSettingInfo", "writeArticle", "makeWriteArticleEntity", "showVideoUploadFromTypeMobileAlert", "setTempWriteArticle", "tempWriteArticleId", "setTempWriteArticleCount", "count", "tempWriteArticleInit", "tempWriteArticleEntity", "needTrim", "load", "consumeBackKey", "showExitConfirmDialog", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class WriteFragment extends a implements v, c, d {
    public static final int $stable;
    public u A;
    public boolean B;
    public String C;
    public static final h Companion;
    public final j D;
    public static final String TAG;
    public final l m;
    public String n;
    public String o;
    public Article p;
    public WriteType q;
    public Kd.c r;
    public Bb.v s;
    public WriteArticleEntity t;
    public boolean u;
    public boolean v;
    public int w;
    public int x;
    public Ab.d y;
    public o z;

    static {
        WriteFragment.Companion = new h(null);
        WriteFragment.$stable = 8;
        String s = WriteFragment.class.getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        WriteFragment.TAG = s;
    }

    public WriteFragment() {
        super();
        net.daum.android.cafe.activity.write.memo.WriteFragment.special..inlined.viewModels.default.2 writeFragment$special$$inlined$viewModels$default$20 = new U7.a() {
            final U7.a $ownerProducer;

            {
                this.$ownerProducer = a0;
                super(0);
            }

            public final P0 invoke() {
                return (P0)this.$ownerProducer.invoke();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, writeFragment$special$$inlined$viewModels$default$20);
        this.m = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(net.daum.android.cafe.activity.write.memo.n.class), new U7.a() {
            final l $owner$delegate;

            {
                this.$owner$delegate = l0;
                super(0);
            }

            public final O0 invoke() {
                return FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate).getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, new U7.a(l0) {
            final U7.a $extrasProducer;
            final l $owner$delegate;

            {
                this.$extrasProducer = a0;
                this.$owner$delegate = l0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final n1.c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    n1.c c0 = (n1.c)a0.invoke();
                    if(c0 != null) {
                        return c0;
                    }
                }
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                return r0 != null ? r0.getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
            }
        }, new U7.a(l0) {
            final l $owner$delegate;
            final J $this_viewModels;

            {
                this.$this_viewModels = j0;
                this.$owner$delegate = l0;
                super(0);
            }

            public final J0 invoke() {
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                if(r0 != null) {
                    J0 j00 = r0.getDefaultViewModelProviderFactory();
                    return j00 == null ? this.$this_viewModels.getDefaultViewModelProviderFactory() : j00;
                }
                return this.$this_viewModels.getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.x = -1;
        this.D = new j(this);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.write.memo.WriteFragment.special..inlined.viewModels.default.1 extends Lambda implements U7.a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.write.memo.WriteFragment.special..inlined.viewModels.default.1(J j0) {
                this.$this_viewModels = j0;
                super(0);
            }

            public final J invoke() {
                return this.$this_viewModels;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public final void addAttachableImage(List list0) {
        Bb.v v0 = this.s;
        if(v0 != null) {
            v0.addWritableLayout(list0);
        }
    }

    public final void applyEditedPhoto(AttachableImage attachableImage0) {
        Bb.v v0 = this.s;
        if(v0 != null) {
            v0.applyEditedWritableData(attachableImage0);
        }
    }

    public final void applyWriteArticleSettingInfo(WriteArticleSettingInfo writeArticleSettingInfo0) {
        Bb.v v0 = this.s;
        if(v0 != null) {
            v0.setWriteArticleSettingInfo(writeArticleSettingInfo0);
        }
    }

    public final void consumeBackKey() {
        if(this.s != null && this.s.isEmptyContents()) {
            this.m();
            return;
        }
        Context context0 = this.getContext();
        if(C0.isEnableToShowDialog(context0)) {
            Context context1 = this.requireContext();
            A.checkNotNullExpressionValue(context1, "requireContext(...)");
            new m(context1, 0, 2, null).setTitle(Z0.WriteFragment_dialog_title_cancel).setMessage(Z0.WriteFragment_dialog_title_cancel_message).setPositiveButton(Z0.WriteFragment_dialog_title_cancel_exit_button, new Bb.m(19, context0, this)).setNeutralButton(Z0.WriteFragment_dialog_title_cancel_save_temp_button, new g(this, 0)).setCancelable(true).setOnCancelListener(new Ab.g(4)).show();
        }
    }

    @Override  // zb.c
    public void failedWriteWithSpam(String s) {
        A.checkNotNullParameter(s, "resultMessage");
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        new m(context0, 0, 2, null).setTitle(s).setPositiveButton(Z0.ok, new g(this, 2)).setCancelable(false).setDismissable(false).show();
    }

    @Override  // zb.c, Ab.v
    public void finishWrite() {
        if(!this.isAdded()) {
            return;
        }
        this.m();
    }

    @Override  // zb.c
    public void finishWriteActivityWithSuccess(Article article0) {
        A.checkNotNullParameter(article0, "article");
        if(!this.isAdded()) {
            return;
        }
        Section section0 = Section.cafe;
        net.daum.android.cafe.external.tiara.g g0 = Page.Companion;
        WriteType writeType0 = this.q;
        if(writeType0 == null) {
            A.throwUninitializedPropertyAccessException("writeType");
            writeType0 = null;
        }
        net.daum.android.cafe.external.tiara.u.pageViewWithQuery(section0, g0.getWritePageType(writeType0), article0);
        if(this.u) {
            o o0 = this.z;
            if(o0 != null) {
                o0.createNotification(article0);
            }
        }
        else {
            Intent intent0 = new Intent();
            intent0.putExtra("WriteArticleInfo", article0);
            O o1 = this.getActivity();
            if(o1 != null) {
                o1.setResult(-1, intent0);
            }
        }
        this.m();
    }

    @Override  // zb.d
    public void goToEditPhoto(AttachableImage attachableImage0) {
        A.checkNotNullParameter(attachableImage0, "attachableImage");
        O o0 = this.getActivity();
        if(o0 instanceof WriteMemoActivity) {
            this.B = false;
            ((WriteMemoActivity)o0).goToEditPhoto(attachableImage0);
        }
    }

    @Override  // zb.d
    public void goToWriteArticleSetting(WriteArticleSettingInfo writeArticleSettingInfo0) {
        if(writeArticleSettingInfo0 == null) {
            return;
        }
        O o0 = this.getActivity();
        if(o0 instanceof WriteMemoActivity) {
            this.B = false;
            ((WriteMemoActivity)o0).goToWriteArticleSetting(writeArticleSettingInfo0);
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final androidx.activity.G h() {
        return this.D;
    }

    @Override  // zb.c
    public void initCafeBoardList(WritableBoardListResult writableBoardListResult0) {
        A.checkNotNullParameter(writableBoardListResult0, "result");
        if(!this.isAdded()) {
            return;
        }
        Bb.v v0 = this.s;
        if(v0 != null) {
            v0.initBoardList(this.o, writableBoardListResult0);
        }
        if(this.p == null) {
            Bb.v v4 = this.s;
            if(v4 != null) {
                v4.showTempCabinet();
            }
        }
        else {
            Bb.v v1 = this.s;
            if(v1 != null) {
                v1.disableBoardView();
            }
            WriteType writeType0 = this.q;
            if(writeType0 == null) {
                A.throwUninitializedPropertyAccessException("writeType");
                writeType0 = null;
            }
            if(writeType0 == WriteType.Modify) {
                Bb.v v2 = this.s;
                if(v2 != null) {
                    v2.setNavigationTitle(this.requireContext().getString(Z0.NavigationBar_string_title_modify));
                }
                Ab.d d0 = this.y;
                if(d0 != null) {
                    d0.setEditWriteMode(this.p);
                }
            }
            else {
                Bb.v v3 = this.s;
                if(v3 != null) {
                    v3.showTempCabinet();
                }
            }
        }
        WriteType writeType1 = this.q;
        if(writeType1 == null) {
            A.throwUninitializedPropertyAccessException("writeType");
            writeType1 = null;
        }
        if(writeType1 != WriteType.Modify) {
            WriteArticleEntity writeArticleEntity0 = this.t;
            if(writeArticleEntity0 != null) {
                A.checkNotNull(writeArticleEntity0);
                this.x = writeArticleEntity0.getTempArticleId();
                Bb.v v5 = this.s;
                if(v5 != null) {
                    v5.setContents(this.t);
                }
                this.t = null;
            }
        }
    }

    @Override  // zb.c
    public void initFormsFromArticleForUpdate(ArticleForUpdate articleForUpdate0) {
        A.checkNotNullParameter(articleForUpdate0, "articleForUpdate");
        this.v = true;
        this.w = articleForUpdate0.getDataid();
        Bb.v v0 = this.s;
        if(v0 != null) {
            v0.setContents(articleForUpdate0);
        }
    }

    public final boolean isUpdateArticleMode() {
        return this.v;
    }

    public final void m() {
        this.B = false;
        u u0 = this.A;
        if(u0 != null) {
            u0.removeAutoSaveTempWriteArticle();
        }
        O o0 = this.getActivity();
        if(o0 != null) {
            o0.finish();
        }
    }

    public final WriteArticleEntity makeWriteArticleEntity() {
        WriteArticleEntity writeArticleEntity0 = new WriteArticleEntity();
        Bb.v v0 = this.s;
        if(v0 != null) {
            v0.composeWriteArticleEntity(writeArticleEntity0);
        }
        writeArticleEntity0.setGrpcode(this.n);
        writeArticleEntity0.setUpdateArticle(this.v);
        if(this.v) {
            writeArticleEntity0.setDataid(this.w);
        }
        writeArticleEntity0.setTempArticleId(this.x);
        writeArticleEntity0.setSuffix("M");
        return writeArticleEntity0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        Bundle bundle1 = this.getArguments();
        A.checkNotNull(bundle1);
        this.n = bundle1.getString("GRPCODE");
        this.o = bundle1.getString("FLDID");
        this.p = (Article)bundle1.getSerializable("ARTICLE");
        Serializable serializable0 = bundle1.getSerializable("WRITE_TYPE");
        A.checkNotNull(serializable0, "null cannot be cast to non-null type net.daum.android.cafe.activity.write.article.data.WriteType");
        this.q = (WriteType)serializable0;
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        Kd.c c0 = Kd.c.Companion.getInstance(context0);
        this.r = c0;
        if(c0 != null) {
            c0.afterSetContentView();
        }
        super.onCreate(bundle0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        View view0 = layoutInflater0.inflate(V0.fragment_write, viewGroup0, false);
        this.s = new Bb.v(this.getActivity(), view0, this.n, this.o);
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        if(!C0.isDestroyingViews(this) && this.B && (this.s == null || !this.s.isEmptyContents())) {
            u u0 = this.A;
            if(u0 != null) {
                u0.autoSaveTempWriteArticle(this.makeWriteArticleEntity());
            }
        }
        super.onPause();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        this.B = true;
        u u0 = this.A;
        if(u0 != null) {
            u0.initTempWriteCount();
        }
    }

    @Override  // zb.d
    public void onSelectBoard(Board board0) {
        A.checkNotNullParameter(board0, "board");
        Bb.v v0 = this.s;
        if(v0 != null) {
            v0.onSelectBoard(board0);
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        O o0 = this.getActivity();
        if(o0 != null && w.isIntentFromWeb2App(o0.getIntent().getAction())) {
            this.u = true;
        }
        this.y = new Ab.d(((net.daum.android.cafe.activity.write.memo.n)this.m.getValue()).getWriteArticleRepository(), this.getContext(), this.r, this, this.n);
        this.z = new o(this.getContext(), this, this.n);
        this.A = new u(this.getContext(), this.r, this);
        Bb.v v0 = this.s;
        if(v0 != null) {
            v0.setWriteFragmentViewListener(this);
        }
        Ab.d d0 = this.y;
        if(d0 != null) {
            d0.loadCafeBoardList();
        }
        o o1 = this.z;
        if(o1 != null) {
            o1.setGrpcode(this.n);
        }
    }

    public final void performIconClick(int v) {
        Bb.v v1 = this.s;
        if(v1 != null) {
            v1.performIconClick(v);
        }
    }

    @Override  // zb.d
    public void previewPhoto(AttachableImage attachableImage0) {
        A.checkNotNullParameter(attachableImage0, "attachableImage");
        O o0 = this.getActivity();
        if(o0 instanceof WriteMemoActivity) {
            this.B = false;
            ((WriteMemoActivity)o0).previewPhoto(attachableImage0, this.n, this.o);
        }
    }

    @Override  // zb.d
    public void requestArticleTemplateBoard(String s) {
        this.C = s;
        Ab.d d0 = this.y;
        if(d0 != null) {
            d0.loadArticleTemplateBoard(s);
        }
    }

    @Override  // zb.c
    public void resultArticleTemplateBoard(BoardInfoWithTemplate boardInfoWithTemplate0) {
        if(boardInfoWithTemplate0 == null) {
            Context context0 = this.getContext();
            if(context0 != null) {
                new m(context0, 0, 2, null).setTitle(Z0.WriteFragment_retry_board_info_message).setPositiveButton(Z0.AlertDialog_select_button_retry, new g(this, 3)).setNegativeButton(Z0.cancel, new net.daum.android.cafe.activity.profile.view.G(13)).setCancelable(false).show();
            }
            Bb.v v0 = this.s;
            if(v0 != null) {
                v0.showBottomBarWhenEmptyFldid(true);
            }
            return;
        }
        Bb.v v1 = this.s;
        if(v1 != null) {
            v1.setResultBoardAndTemplate(boardInfoWithTemplate0);
        }
    }

    @Override  // zb.c
    public void retryWriteArticle() {
        this.writeArticle();
    }

    @Override  // zb.d
    public void saveTempWriteArticle(boolean z) {
        u u0 = this.A;
        if(u0 != null) {
            u0.saveTempWriteArticle(this.makeWriteArticleEntity(), z);
        }
    }

    public final void setTempWriteArticle(int v) {
        u u0 = this.A;
        if(u0 != null) {
            u0.setTempWriteArticle(v);
        }
    }

    @Override  // Ab.v
    public void setTempWriteArticleCount(int v) {
        Bb.v v1 = this.s;
        if(v1 != null) {
            v1.updateTempCabinetCount(v);
        }
    }

    public final void setWriteArticleEntity(WriteArticleEntity writeArticleEntity0) {
        this.t = writeArticleEntity0;
    }

    @Override  // zb.d
    public void startPickPhotoActivity(int v) {
        this.B = false;
        net.daum.android.cafe.activity.photo.m m0 = net.daum.android.cafe.activity.photo.m.Companion.builder().needResize();
        O o0 = this.requireActivity();
        A.checkNotNullExpressionValue(o0, "requireActivity(...)");
        m0.startActivity(o0, RequestCode.PICK_PHOTO_MULTI.getCode());
    }

    @Override  // zb.d
    public void startTempWriteArticleListActivity() {
        this.B = false;
        u u0 = this.A;
        if(u0 != null) {
            u0.startTempWriteArticleListActivity();
        }
    }

    @Override  // Ab.v
    public void tempWriteArticleInit(WriteArticleEntity writeArticleEntity0) {
        A.checkNotNullParameter(writeArticleEntity0, "tempWriteArticleEntity");
        List list0 = writeArticleEntity0.getWritableDataInfoList();
        if(list0.size() <= 2) {
            int v = 0;
            int v1 = 0;
            int v2 = 0;
            for(Object object0: list0) {
                WriteContentType writeContentType0 = ((WritableDataInfo)object0).getType();
                switch((writeContentType0 == null ? -1 : i.$EnumSwitchMapping$0[writeContentType0.ordinal()])) {
                    case 1: {
                        ++v;
                        break;
                    }
                    case 2: {
                        ++v1;
                        break;
                    }
                    default: {
                        ++v2;
                    }
                }
                if(v1 <= 2 && v <= 2 && v2 <= 0) {
                    continue;
                }
                goto label_27;
            }
            x0.showToast(this.getContext(), Z0.TempWriteManager_toast_load_success);
            this.x = writeArticleEntity0.getTempArticleId();
            Bb.v v3 = this.s;
            if(v3 != null) {
                v3.setContents(writeArticleEntity0);
            }
            Bb.v v4 = this.s;
            if(v4 != null) {
                v4.setTemporaryArticle(true);
            }
            return;
        }
    label_27:
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        new m(context0, 0, 2, null).setTitle(Z0.TempWriteManager_dialog_title_load_temp_article).setPositiveButton(Z0.ok, new Bb.m(20, this, writeArticleEntity0)).setNegativeButton(Z0.cancel, new net.daum.android.cafe.activity.profile.view.G(11)).show();
    }

    public final void writeArticle() {
        if(C0.isDestroyingViews(this)) {
            return;
        }
        this.B = false;
        this.t = this.makeWriteArticleEntity();
        O o0 = this.getActivity();
        if(!w.checkValidationWriteArticleEntity(o0, this.t)) {
            return;
        }
        if(!w.isVideoUploadFromTypeMobile(o0, this.t)) {
            o o1 = this.z;
            if(o1 != null) {
                o1.writeArticle(this.t);
            }
        }
        else if(C0.isEnableToShowDialog(this.getContext())) {
            Context context0 = this.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            new m(context0, 0, 2, null).setTitle(Z0.WriteFragment_message_attach_video_upload_type_mobile).setPositiveButton(Z0.ok, new g(this, 1)).setNegativeButton(Z0.cancel, new net.daum.android.cafe.activity.profile.view.G(12)).show();
        }
    }
}

