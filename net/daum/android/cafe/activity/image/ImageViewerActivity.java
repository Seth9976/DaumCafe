package net.daum.android.cafe.activity.image;

import Ib.g;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.i0;
import kotlin.enums.EnumEntriesList;
import kotlin.enums.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import n1.c;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;
import net.daum.android.cafe.download.CafeDownloadManager;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Comment;
import net.daum.android.cafe.model.Comments;
import net.daum.android.cafe.model.image.ImageItem;
import net.daum.android.cafe.model.image.ImageViewerItem;
import net.daum.android.cafe.util.Permission;
import net.daum.android.cafe.util.k0;
import net.daum.android.cafe.util.z0;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0003*+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015H\u0014J\b\u0010\u001A\u001A\u00020\u0013H\u0002J\u0010\u0010\u001B\u001A\u00020\u00172\u0006\u0010\u001C\u001A\u00020\u001DH\u0016J\b\u0010\u001E\u001A\u00020\u0013H\u0016J\b\u0010\u001F\u001A\u00020\u0013H\u0016J\u0006\u0010 \u001A\u00020\u0013J\u0006\u0010!\u001A\u00020\u0013J\u0010\u0010\"\u001A\u00020\u00132\b\u0010#\u001A\u0004\u0018\u00010$J\"\u0010%\u001A\u00020\u00132\b\u0010#\u001A\u0004\u0018\u00010$2\b\u0010&\u001A\u0004\u0018\u00010\'2\u0006\u0010(\u001A\u00020)R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u000E\u0010\n\u001A\u00020\u000BX\u0082.¢\u0006\u0002\n\u0000R\u001E\u0010\f\u001A\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\u000F\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001A\u00020\u0017X\u0096D¢\u0006\b\n\u0000\u001A\u0004\b\u0018\u0010\u0019¨\u0006-"}, d2 = {"Lnet/daum/android/cafe/activity/image/ImageViewerActivity;", "Lnet/daum/android/cafe/activity/CafeBaseAppCompatActivity;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/activity/image/ImageViewerActivityViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/image/ImageViewerActivityViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "binding", "Lnet/daum/android/cafe/databinding/ActivityImageViewerBinding;", "cafeDownloadManager", "Lnet/daum/android/cafe/download/CafeDownloadManager;", "getCafeDownloadManager", "()Lnet/daum/android/cafe/download/CafeDownloadManager;", "setCafeDownloadManager", "(Lnet/daum/android/cafe/download/CafeDownloadManager;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "needRequestOrientationPortrait", "", "getNeedRequestOrientationPortrait", "()Z", "observeViewModel", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "onAttachedToWindow", "onResume", "download", "downloadAll", "landCommentToArticleView", "comment", "Lnet/daum/android/cafe/model/Comment;", "landCommentToCommentView", "comments", "Lnet/daum/android/cafe/model/Comments;", "targetId", "", "Mode", "IntentBuilder", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ImageViewerActivity extends b {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lnet/daum/android/cafe/activity/image/ImageViewerActivity$Mode;", "", "<init>", "(Ljava/lang/String;I)V", "GALLERY", "COMMENTS", "TABLE_COMMENTS", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Mode extends Enum {
        private static final a $ENTRIES;
        private static final Mode[] $VALUES;
        public static final enum Mode COMMENTS;
        public static final enum Mode GALLERY;
        public static final enum Mode TABLE_COMMENTS;

        private static final Mode[] $values() [...] // Inlined contents

        static {
            Mode.GALLERY = new Mode("GALLERY", 0);
            Mode.COMMENTS = new Mode("COMMENTS", 1);
            Mode.TABLE_COMMENTS = new Mode("TABLE_COMMENTS", 2);
            Mode[] arr_imageViewerActivity$Mode = {Mode.GALLERY, Mode.COMMENTS, Mode.TABLE_COMMENTS};
            Mode.$VALUES = arr_imageViewerActivity$Mode;
            A.checkNotNullParameter(arr_imageViewerActivity$Mode, "entries");
            Mode.$ENTRIES = new EnumEntriesList(arr_imageViewerActivity$Mode);
        }

        private Mode(String s, int v) {
            super(s, v);
        }

        public static a getEntries() {
            return Mode.$ENTRIES;
        }

        public static Mode valueOf(String s) {
            return (Mode)Enum.valueOf(Mode.class, s);
        }

        public static Mode[] values() {
            return (Mode[])Mode.$VALUES.clone();
        }
    }

    public static final int $stable = 0;
    public static final String COMMENT_LIST_KEY = "COMMENT_LIST_KEY";
    public static final String CURRENT_INDEX = "CURRENT_INDEX";
    public static final f Companion = null;
    public static final String IMAGE_ITEM_LIST_KEY = "IMAGE_ITEM_LIST_KEY";
    public static final String IS_COPY_ENABLED = "IS_COPY_ENABLED";
    public static final String IS_FROM_COMMENT = "IS_FROM_COMMENT";
    public static final String MODE = "MODE";
    public static final String SELECTED_COMMENT = "SELECTED_COMMENT";
    public static final String SHOW_DOWNLOAD_BUTTON = "SHOW_DOWNLOAD_BUTTON";
    public CafeDownloadManager cafeDownloadManager;
    public final ViewModelLazy v;
    public g w;

    static {
        ImageViewerActivity.Companion = new f(null);
        ImageViewerActivity.$stable = 8;
    }

    public ImageViewerActivity() {
        super();
        net.daum.android.cafe.activity.image.ImageViewerActivity.special..inlined.viewModels.default.1 imageViewerActivity$special$$inlined$viewModels$default$10 = new U7.a() {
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
        this.v = new ViewModelLazy(G.getOrCreateKotlinClass(k.class), new U7.a() {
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
        }, imageViewerActivity$special$$inlined$viewModels$default$10, new U7.a(this) {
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
    }

    @Override  // net.daum.android.cafe.activity.a
    public boolean dispatchTouchEvent(MotionEvent motionEvent0) {
        A.checkNotNullParameter(motionEvent0, "ev");
        try {
            return super.dispatchTouchEvent(motionEvent0);
        }
        catch(Exception exception0) {
            Log.e("ImageViewerActivity", "dispatchTouchEvent()", exception0);
            return false;
        }
    }

    public final void download() {
        if(!k0.hasPermissionOrRequest(this, Permission.READ_WRITE_SHARED_STORAGE, RequestCode.IMAGE_VIEWER_ACTIVITY.getCode())) {
            return;
        }
        t.click$default(Section.image_viewer, Page.image_viewer_page, Layer.download_btn, null, null, null, 56, null);
        ImageViewerItem imageViewerItem0 = this.h().getCurrentGalleryItem();
        if(imageViewerItem0 != null) {
            String s = imageViewerItem0.getOriginURL();
            if(s != null) {
                this.getCafeDownloadManager().download(s);
            }
        }
    }

    public final void downloadAll() {
        Layer layer0;
        if(!k0.hasPermissionOrRequest(this, Permission.READ_WRITE_SHARED_STORAGE, RequestCode.IMAGE_VIEWER_ACTIVITY.getCode())) {
            return;
        }
        Iterable iterable0 = this.h().getGalleryItemList();
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(iterable0, 10));
        for(Object object0: iterable0) {
            arrayList0.add(((ImageViewerItem)object0).getOriginURL());
        }
        androidx.lifecycle.G.getLifecycleScope(this);
        this.getCafeDownloadManager().downloadAll(arrayList0);
        Section section0 = Section.image_viewer;
        Page page0 = Page.image_viewer_page;
        switch(h.$EnumSwitchMapping$0[this.h().getMode().ordinal()]) {
            case 1: {
                layer0 = Layer.download_all_p_btn;
                break;
            }
            case 2: {
                layer0 = Layer.download_all_c_btn;
                break;
            }
            case 3: {
                layer0 = Layer.download_all_c_btn;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        net.daum.android.cafe.external.tiara.a a0 = new net.daum.android.cafe.external.tiara.a();
        String s = this.h().getGrpCode();
        if(s != null) {
            a0.grpCode(s);
        }
        String s1 = this.h().getFldId();
        if(s1 != null) {
            a0.fldId(s1);
        }
        String s2 = this.h().getDataId();
        if(s2 != null) {
            a0.dataId(s2);
        }
        Long long0 = this.h().getTableId();
        if(long0 != null) {
            a0.tableId(String.valueOf(long0.longValue()));
        }
        String s3 = this.h().getPostId();
        if(s3 != null) {
            a0.postId(s3);
        }
        t.click(section0, page0, layer0, a0.build());
    }

    public final CafeDownloadManager getCafeDownloadManager() {
        CafeDownloadManager cafeDownloadManager0 = this.cafeDownloadManager;
        if(cafeDownloadManager0 != null) {
            return cafeDownloadManager0;
        }
        A.throwUninitializedPropertyAccessException("cafeDownloadManager");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.a
    public boolean getNeedRequestOrientationPortrait() {
        return false;
    }

    public final k h() {
        return (k)this.v.getValue();
    }

    public static final net.daum.android.cafe.activity.image.g intent(Context context0) {
        return ImageViewerActivity.Companion.intent(context0);
    }

    public final void landCommentToArticleView(Comment comment0) {
        Intent intent0 = new Intent();
        intent0.putExtra("COMMENT", comment0);
        this.setResult(-1, intent0);
        this.finish();
    }

    public final void landCommentToCommentView(Comment comment0, Comments comments0, int v) {
        Intent intent0 = new Intent();
        intent0.putExtra("COMMENT", comment0);
        intent0.putExtra("COMMENTS", comments0);
        intent0.putExtra("TARGET_ID", v);
        this.setResult(-1, intent0);
        this.finish();
    }

    @Override  // android.app.Activity
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        g g0 = this.w;
        if(g0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            g0 = null;
        }
        ((ImageViewerFragment)g0.fragmentContainer.getFragment()).setHasDisplayCutout(z0.hasDisplayCutout(this));
    }

    @Override  // net.daum.android.cafe.activity.image.b
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        g g0 = g.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(g0, "inflate(...)");
        this.w = g0;
        if(g0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            g0 = null;
        }
        this.setContentView(g0.getRoot());
        this.h().getFinishEvent().observe(this, new i(new o(this, 2)));
        this.h().init();
    }

    @Override  // net.daum.android.cafe.activity.a
    public void onResume() {
        super.onResume();
        if(this.isFirstOnResume()) {
            this.n = false;
            t.pageView(Section.image_viewer, Page.image_viewer_page);
        }
    }

    public final void setCafeDownloadManager(CafeDownloadManager cafeDownloadManager0) {
        A.checkNotNullParameter(cafeDownloadManager0, "<set-?>");
        this.cafeDownloadManager = cafeDownloadManager0;
    }

    public static final void start(Context context0, String s) {
        ImageViewerActivity.Companion.start(context0, s);
    }

    public static final void start(Context context0, ImageItem imageItem0) {
        ImageViewerActivity.Companion.start(context0, imageItem0);
    }
}

