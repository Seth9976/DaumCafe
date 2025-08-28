package com.kakao.kphotopicker;

import U7.a;
import android.content.ClipData.Item;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ContentValues;
import android.content.Intent;
import android.graphics.BitmapFactory.Options;
import android.graphics.BitmapFactory;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore.Images.Media;
import android.provider.MediaStore.Video.Media;
import android.widget.Toast;
import androidx.activity.ComponentActivity;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.f;
import androidx.core.content.FileProvider;
import androidx.fragment.app.J;
import androidx.fragment.app.Q0;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import com.kakao.editortracker.EditorTrackDomain;
import com.kakao.editortracker.EditorTracker;
import com.kakao.editortracker.EditorTrackerConfig.Builder;
import com.kakao.editortracker.KeditorTracker;
import com.kakao.editortracker.data.Action;
import com.kakao.kphotopicker.camera.CameraBottomSheetDialogFragment;
import com.kakao.kphotopicker.camera.CameraBottomSheetViewModel;
import com.kakao.kphotopicker.loader.GalleryType;
import com.kakao.kphotopicker.picker.MediaItem.Photo;
import com.kakao.kphotopicker.picker.MediaItem;
import com.kakao.kphotopicker.util.Logger;
import com.kakao.kphotopicker.util.MediaPermissionState;
import com.kakao.kphotopicker.util.PermissionUtil;
import j.p;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import l.w;
import n1.c;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000E\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001A\u00020\u00062\b\u0010\u0005\u001A\u0004\u0018\u00010\u0004H\u0014\u00A2\u0006\u0004\b\u0007\u0010\bJ\u000F\u0010\t\u001A\u00020\u0006H\u0014\u00A2\u0006\u0004\b\t\u0010\u0003J\u001F\u0010\u000E\u001A\u00020\u00062\u0006\u0010\u000B\u001A\u00020\n2\b\b\u0002\u0010\r\u001A\u00020\f\u00A2\u0006\u0004\b\u000E\u0010\u000FJ/\u0010\u0017\u001A\u00020\u00062\u0006\u0010\u0011\u001A\u00020\u00102\u000E\u0010\u0014\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001A\u00020\u0015H\u0016\u00A2\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001A\u00020\u0006\u00A2\u0006\u0004\b\u0019\u0010\u0003J\u000F\u0010\u001A\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\u001A\u0010\u0003J#\u0010\u001D\u001A\u000E\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u001C2\u0006\u0010\u001B\u001A\u00020\u0013H\u0002\u00A2\u0006\u0004\b\u001D\u0010\u001EJ\u000F\u0010\u001F\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\u001F\u0010\u0003J\u000F\u0010 \u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b \u0010\u0003J\u000F\u0010!\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b!\u0010\u0003J\u000F\u0010\"\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b\"\u0010\u0003J\u000F\u0010#\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b#\u0010\u0003J\u000F\u0010%\u001A\u00020$H\u0002\u00A2\u0006\u0004\b%\u0010&J\u000F\u0010\'\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b\'\u0010(J\u000F\u0010)\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b)\u0010(J\u000F\u0010*\u001A\u00020\fH\u0002\u00A2\u0006\u0004\b*\u0010(J\u000F\u0010+\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b+\u0010\u0003J\u0011\u0010-\u001A\u0004\u0018\u00010,H\u0002\u00A2\u0006\u0004\b-\u0010.J\u0019\u00100\u001A\u0004\u0018\u00010,2\u0006\u0010/\u001A\u00020,H\u0003\u00A2\u0006\u0004\b0\u00101J\u000F\u00102\u001A\u00020,H\u0002\u00A2\u0006\u0004\b2\u0010.J\u000F\u00103\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b3\u0010\u0003J\u000F\u00104\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b4\u0010\u0003J\u0019\u00106\u001A\u00020\u00062\b\u00105\u001A\u0004\u0018\u00010,H\u0002\u00A2\u0006\u0004\b6\u00107J\u000F\u00108\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b8\u0010\u0003J\u000F\u00109\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b9\u0010\u0003J\u000F\u0010:\u001A\u00020\u0006H\u0002\u00A2\u0006\u0004\b:\u0010\u0003R\u001E\u0010=\u001A\n\u0012\u0004\u0012\u00020<\u0018\u00010;8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b=\u0010>R\u001B\u0010D\u001A\u00020?8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b@\u0010A\u001A\u0004\bB\u0010CR\u001B\u0010I\u001A\u00020E8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\bF\u0010A\u001A\u0004\bG\u0010HR\u001B\u0010N\u001A\u00020J8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\bK\u0010A\u001A\u0004\bL\u0010MR\"\u0010R\u001A\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010P0P0O8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bR\u0010SR\"\u0010T\u001A\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010P0P0O8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bT\u0010SR\"\u0010U\u001A\u0010\u0012\f\u0012\n Q*\u0004\u0018\u00010P0P0O8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\bU\u0010SR\u0018\u0010V\u001A\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010Y\u001A\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\bY\u0010Z\u00A8\u0006["}, d2 = {"Lcom/kakao/kphotopicker/PhotoPickerActivity;", "Ll/w;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lkotlin/L;", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "Landroidx/fragment/app/J;", "fragment", "", "addToBackStack", "replaceFragment", "(Landroidx/fragment/app/J;Z)V", "", "requestCode", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "onClickCameraIcon", "initObserve", "absolutePath", "Lkotlin/Pair;", "getImageBounds", "(Ljava/lang/String;)Lkotlin/Pair;", "showPermissionDialogForGallery", "showTakePicturePermissionDialog", "showTakeVideoPermissionDialog", "permissionRequestAndTakePicture", "permissionRequestAndTakeVideo", "Lcom/kakao/kphotopicker/util/MediaPermissionState;", "checkPermissionForGallery", "()Lcom/kakao/kphotopicker/util/MediaPermissionState;", "requestPermissionForGallery", "()Z", "requestPermissionsToTakePicture", "requestPermissionsToTakeVideo", "takePicture", "Landroid/net/Uri;", "getCaptureImageFileUri", "()Landroid/net/Uri;", "externalContentUri", "createMediaContent", "(Landroid/net/Uri;)Landroid/net/Uri;", "createImageFile", "takeVideo", "onSuccessTakePicture", "uri", "onSuccessTakeVideo", "(Landroid/net/Uri;)V", "onFailTakePicture", "onFailTakeVideo", "scanFolders", "", "Lcom/kakao/kphotopicker/picker/MediaItem$Photo;", "requestOriginalPhotoList", "Ljava/util/List;", "Lcom/kakao/kphotopicker/camera/CameraBottomSheetViewModel;", "cameraBottomSheetViewModel$delegate", "Lkotlin/l;", "getCameraBottomSheetViewModel", "()Lcom/kakao/kphotopicker/camera/CameraBottomSheetViewModel;", "cameraBottomSheetViewModel", "Lcom/kakao/kphotopicker/PickerViewModel;", "pickerViewModel$delegate", "getPickerViewModel", "()Lcom/kakao/kphotopicker/PickerViewModel;", "pickerViewModel", "Lcom/kakao/editortracker/EditorTracker;", "editorTracker$delegate", "getEditorTracker", "()Lcom/kakao/editortracker/EditorTracker;", "editorTracker", "Landroidx/activity/result/f;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "takePictureResultLauncher", "Landroidx/activity/result/f;", "takeVideoResultLauncher", "editPhotoResultLauncher", "captureRequestUri", "Landroid/net/Uri;", "Ljava/io/File;", "captureRequestFile", "Ljava/io/File;", "kphotopicker_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class PhotoPickerActivity extends w {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public final class WhenMappings {
        public static final int[] $EnumSwitchMapping$0;

        static {
            int[] arr_v = new int[GalleryType.values().length];
            try {
                arr_v[GalleryType.AllMedia.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[GalleryType.VideoOnly.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                arr_v[GalleryType.ImageOnly.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            WhenMappings.$EnumSwitchMapping$0 = arr_v;
        }
    }

    private final l cameraBottomSheetViewModel$delegate;
    private File captureRequestFile;
    private Uri captureRequestUri;
    private final f editPhotoResultLauncher;
    private final l editorTracker$delegate;
    private final l pickerViewModel$delegate;
    private List requestOriginalPhotoList;
    private final f takePictureResultLauncher;
    private final f takeVideoResultLauncher;

    public PhotoPickerActivity() {
        super();
        com.kakao.kphotopicker.PhotoPickerActivity.special..inlined.viewModels.default.1 photoPickerActivity$special$$inlined$viewModels$default$10 = new a() {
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
        this.cameraBottomSheetViewModel$delegate = new ViewModelLazy(G.getOrCreateKotlinClass(CameraBottomSheetViewModel.class), new a() {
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
        }, photoPickerActivity$special$$inlined$viewModels$default$10, new a(this) {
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

            public final c invoke() {
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
        com.kakao.kphotopicker.PhotoPickerActivity.pickerViewModel.2 photoPickerActivity$pickerViewModel$20 = new a() {
            {
                PhotoPickerActivity.this = photoPickerActivity0;
                super(0);
            }

            public final J0 invoke() {
                Bundle bundle0 = PhotoPickerActivity.this.getIntent().getExtras();
                return PickerViewModel.Companion.provideFactory(PhotoPickerActivity.this, bundle0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.pickerViewModel$delegate = new ViewModelLazy(G.getOrCreateKotlinClass(PickerViewModel.class), new a() {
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
        }, photoPickerActivity$pickerViewModel$20, new a(this) {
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

            public final c invoke() {
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
        this.editorTracker$delegate = n.lazy(new a() {
            {
                PhotoPickerActivity.this = photoPickerActivity0;
                super(0);
            }

            public final KeditorTracker invoke() {
                boolean z = PhotoPickerActivity.access$getPickerViewModel(PhotoPickerActivity.this).getConfig().isDebugMode();
                String s = PhotoPickerActivity.access$getPickerViewModel(PhotoPickerActivity.this).getConfig().getServiceKey$kphotopicker_release();
                String s1 = PhotoPickerActivity.access$getPickerViewModel(PhotoPickerActivity.this).getConfig().getServiceDomain$kphotopicker_release();
                String s2 = PhotoPickerActivity.access$getPickerViewModel(PhotoPickerActivity.this).getConfig().getServiceReferrer$kphotopicker_release();
                String s3 = PhotoPickerActivity.access$getPickerViewModel(PhotoPickerActivity.this).getConfig().getServiceVersionName$kphotopicker_release();
                com.kakao.kphotopicker.PhotoPickerActivity.editorTracker.2.1 photoPickerActivity$editorTracker$2$10 = new U7.l(PhotoPickerActivity.this) {
                    final boolean $isDebugMode;

                    {
                        this.$isDebugMode = z;
                        PhotoPickerActivity.this = photoPickerActivity0;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Builder)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(Builder editorTrackerConfig$Builder0) {
                        A.checkNotNullParameter(editorTrackerConfig$Builder0, "$this$$receiver");
                        editorTrackerConfig$Builder0.setDebugMode(this.$isDebugMode);
                        editorTrackerConfig$Builder0.setTrackDomain(EditorTrackDomain.Companion.from(this.$isDebugMode));
                        editorTrackerConfig$Builder0.setEditorVersion("picker-android-0.20.4");
                        editorTrackerConfig$Builder0.setTrackEnabled(PhotoPickerActivity.access$getPickerViewModel(PhotoPickerActivity.this).getConfig().isEditorTrackerEnabled$kphotopicker_release());
                    }
                };
                return new KeditorTracker(PhotoPickerActivity.this, s, s1, s2, s3, photoPickerActivity$editorTracker$2$10);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        f f0 = this.registerForActivityResult(new p(), new com.kakao.kphotopicker.a(this, 0));
        A.checkNotNullExpressionValue(f0, "registerForActivityResult(...)");
        this.takePictureResultLauncher = f0;
        f f1 = this.registerForActivityResult(new p(), new com.kakao.kphotopicker.a(this, 1));
        A.checkNotNullExpressionValue(f1, "registerForActivityResult(...)");
        this.takeVideoResultLauncher = f1;
        f f2 = this.registerForActivityResult(new p(), new com.kakao.kphotopicker.a(this, 2));
        A.checkNotNullExpressionValue(f2, "registerForActivityResult(...)");
        this.editPhotoResultLauncher = f2;

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001A\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/D0;", "VM", "Landroidx/lifecycle/J0;", "invoke", "()Landroidx/lifecycle/J0;", "androidx/activity/ActivityViewModelLazyKt$viewModels$factoryPromise$2", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public final class com.kakao.kphotopicker.PhotoPickerActivity.special..inlined.viewModels.default.4 extends Lambda implements a {
            final ComponentActivity $this_viewModels;

            public com.kakao.kphotopicker.PhotoPickerActivity.special..inlined.viewModels.default.4(ComponentActivity componentActivity0) {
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
        }

    }

    private final MediaPermissionState checkPermissionForGallery() {
        return PermissionUtil.INSTANCE.checkMediaPermissionState(this);
    }

    private final Uri createImageFile() {
        String s = androidx.compose.ui.contentcapture.a.p(new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date()), ".jpg");
        File file0 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), s);
        this.captureRequestFile = file0;
        Uri uri0 = FileProvider.getUriForFile(this, this.getPackageName() + ".fileprovider", file0);
        A.checkNotNullExpressionValue(uri0, "getUriForFile(...)");
        return uri0;
    }

    private final Uri createMediaContent(Uri uri0) {
        String s = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US).format(new Date());
        ContentValues contentValues0 = new ContentValues();
        contentValues0.put("title", s);
        contentValues0.put("relative_path", Environment.DIRECTORY_DCIM);
        Uri uri1 = this.getContentResolver().insert(uri0, contentValues0);
        this.captureRequestUri = uri1;
        return uri1;
    }

    private static final void editPhotoResultLauncher$lambda$4(PhotoPickerActivity photoPickerActivity0, ActivityResult activityResult0) {
        A.checkNotNullParameter(photoPickerActivity0, "this$0");
        PhotoEditor photoEditor0 = GalleryPicker.INSTANCE.getPhotoEditor$kphotopicker_release();
        Map map0 = photoEditor0 == null ? null : photoEditor0.onActivityResult(activityResult0.getResultCode(), activityResult0.getData());
        if(map0 != null) {
            List list0 = photoPickerActivity0.requestOriginalPhotoList;
            if(list0 != null) {
                photoPickerActivity0.getPickerViewModel().updatePhoto(list0, map0);
            }
        }
        photoPickerActivity0.requestOriginalPhotoList = null;
    }

    private final CameraBottomSheetViewModel getCameraBottomSheetViewModel() {
        return (CameraBottomSheetViewModel)this.cameraBottomSheetViewModel$delegate.getValue();
    }

    private final Uri getCaptureImageFileUri() {
        if(Build.VERSION.SDK_INT >= 29) {
            Uri uri0 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            A.checkNotNullExpressionValue(uri0, "EXTERNAL_CONTENT_URI");
            return this.createMediaContent(uri0);
        }
        return this.createImageFile();
    }

    private final EditorTracker getEditorTracker() {
        return (EditorTracker)this.editorTracker$delegate.getValue();
    }

    private final Pair getImageBounds(String s) {
        BitmapFactory.Options bitmapFactory$Options0 = new BitmapFactory.Options();
        bitmapFactory$Options0.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(s, bitmapFactory$Options0);
        return new Pair(bitmapFactory$Options0.outWidth, bitmapFactory$Options0.outHeight);
    }

    private final PickerViewModel getPickerViewModel() {
        return (PickerViewModel)this.pickerViewModel$delegate.getValue();
    }

    private final void initObserve() {
        PickerViewModel pickerViewModel0 = this.getPickerViewModel();
        pickerViewModel0.getRequestPhotoEditEvent().observe(this, new PhotoPickerActivity.sam.androidx_lifecycle_Observer.0(new U7.l() {
            {
                PhotoPickerActivity.this = photoPickerActivity0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((List)object0));
                return L.INSTANCE;
            }

            public final void invoke(List list0) {
                A.checkNotNullParameter(list0, "photoList");
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                for(Object object0: list0) {
                    Photo mediaItem$Photo0 = (Photo)object0;
                    String s = mediaItem$Photo0.getEditedPath();
                    if(s == null) {
                        s = mediaItem$Photo0.getData();
                    }
                    arrayList0.add(s);
                }
                PhotoPickerActivity.this.requestOriginalPhotoList = list0;
                PhotoEditor photoEditor0 = GalleryPicker.INSTANCE.getPhotoEditor$kphotopicker_release();
                if(photoEditor0 != null) {
                    PhotoPickerActivity photoPickerActivity0 = PhotoPickerActivity.this;
                    File file0 = photoPickerActivity0.getCacheDir();
                    String s1 = file0 == null ? null : file0.getAbsolutePath();
                    if(s1 == null) {
                        s1 = "";
                    }
                    Intent intent0 = photoEditor0.newIntent(photoPickerActivity0, arrayList0, s1);
                    if(intent0 != null) {
                        PhotoPickerActivity.this.editPhotoResultLauncher.launch(intent0);
                    }
                }
            }
        }));
        pickerViewModel0.getRequestAttacheSelectedListEvent().observe(this, new PhotoPickerActivity.sam.androidx_lifecycle_Observer.0(new U7.l() {
            {
                PhotoPickerActivity.this = photoPickerActivity0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((List)object0));
                return L.INSTANCE;
            }

            public final void invoke(List list0) {
                String s1;
                A.checkNotNullParameter(list0, "it");
                if(!list0.isEmpty()) {
                    PhotoPickerActivity photoPickerActivity0 = PhotoPickerActivity.this;
                    Iterator iterator0 = list0.iterator();
                    while(true) {
                        boolean z = false;
                        if(!iterator0.hasNext()) {
                            break;
                        }
                        Object object0 = iterator0.next();
                        MediaItem mediaItem0 = (MediaItem)object0;
                        if(mediaItem0 instanceof Photo) {
                            boolean z1 = ((Photo)mediaItem0).getWidth() <= 0 || ((Photo)mediaItem0).getHeight() <= 0;
                            String s = ((Photo)mediaItem0).getEditedPath();
                            if(s == null || s.length() == 0) {
                                z = true;
                            }
                            if(z1 || !z) {
                                if(z) {
                                    s1 = ((Photo)mediaItem0).getData();
                                }
                                else {
                                    s1 = ((Photo)mediaItem0).getEditedPath();
                                    A.checkNotNull(s1);
                                }
                                Pair pair0 = photoPickerActivity0.getImageBounds(s1);
                                ((Photo)mediaItem0).setWidth(((Number)pair0.getFirst()).intValue());
                                ((Photo)mediaItem0).setHeight(((Number)pair0.getSecond()).intValue());
                            }
                        }
                    }
                    Intent intent0 = new Intent();
                    intent0.putParcelableArrayListExtra("RESULT_MEDIA_LIST", new ArrayList(list0));
                    intent0.setData(Uri.parse(((MediaItem)s0.first(list0)).src()));
                    for(Object object1: list0) {
                        MediaItem mediaItem1 = (MediaItem)object1;
                        if(intent0.getClipData() == null) {
                            ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
                            for(Object object2: list0) {
                                arrayList0.add(((MediaItem)object2).mimeType());
                            }
                            intent0.setClipData(new ClipData(new ClipDescription("", ((String[])arrayList0.toArray(new String[0]))), new ClipData.Item(Uri.parse(mediaItem1.src()))));
                        }
                        else {
                            ClipData clipData0 = intent0.getClipData();
                            if(clipData0 != null) {
                                clipData0.addItem(new ClipData.Item(Uri.parse(mediaItem1.src())));
                            }
                        }
                    }
                    intent0.putExtra("ke_image_grid", PhotoPickerActivity.this.getPickerViewModel().getHasGroupImage());
                    PhotoPickerActivity.this.setResult(-1, intent0);
                    PhotoPickerActivity.this.finish();
                }
            }
        }));
        pickerViewModel0.getLoadEventWithVersion().observe(this, new PhotoPickerActivity.sam.androidx_lifecycle_Observer.0(new U7.l() {
            {
                PhotoPickerActivity.this = photoPickerActivity0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((String)object0));
                return L.INSTANCE;
            }

            public final void invoke(String s) {
                A.checkNotNullParameter(s, "editorVersion");
                PhotoPickerActivity.this.getEditorTracker().load(s);
            }
        }));
        pickerViewModel0.getClickEvent().observe(this, new PhotoPickerActivity.sam.androidx_lifecycle_Observer.0(new U7.l() {
            {
                PhotoPickerActivity.this = photoPickerActivity0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Pair)object0));
                return L.INSTANCE;
            }

            public final void invoke(Pair pair0) {
                A.checkNotNullParameter(pair0, "<name for destructuring parameter 0>");
                PhotoPickerActivity.this.getEditorTracker().click(new U7.l(((String)pair0.component2())) {
                    final String $layer2;
                    final String $layer3;

                    {
                        this.$layer2 = s;
                        this.$layer3 = s1;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        this.invoke(((Action)object0));
                        return L.INSTANCE;
                    }

                    public final void invoke(Action action0) {
                        A.checkNotNullParameter(action0, "$this$click");
                        action0.setLayer1("photopicker");
                        action0.setLayer2(this.$layer2);
                        action0.setLayer3(this.$layer3);
                    }
                });
            }
        }));
        CameraBottomSheetViewModel cameraBottomSheetViewModel0 = this.getCameraBottomSheetViewModel();
        cameraBottomSheetViewModel0.getOnClickPhoto().observe(this, new PhotoPickerActivity.sam.androidx_lifecycle_Observer.0(new U7.l() {
            {
                PhotoPickerActivity.this = photoPickerActivity0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Void)object0));
                return L.INSTANCE;
            }

            public final void invoke(Void void0) {
                PhotoPickerActivity.this.permissionRequestAndTakePicture();
                PickerViewModel.clickEvent$default(PhotoPickerActivity.this.getPickerViewModel(), "camera-image", null, 2, null);
            }
        }));
        cameraBottomSheetViewModel0.getOnClickVideo().observe(this, new PhotoPickerActivity.sam.androidx_lifecycle_Observer.0(new U7.l() {
            {
                PhotoPickerActivity.this = photoPickerActivity0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Void)object0));
                return L.INSTANCE;
            }

            public final void invoke(Void void0) {
                PhotoPickerActivity.this.permissionRequestAndTakeVideo();
                PickerViewModel.clickEvent$default(PhotoPickerActivity.this.getPickerViewModel(), "camera-video", null, 2, null);
            }
        }));
    }

    public final void onClickCameraIcon() {
        switch(WhenMappings.$EnumSwitchMapping$0[this.getPickerViewModel().getConfig().getPickerType().ordinal()]) {
            case 1: {
                new CameraBottomSheetDialogFragment().show(this.getSupportFragmentManager(), "CAMERA");
                return;
            }
            case 2: {
                this.permissionRequestAndTakeVideo();
                PickerViewModel.clickEvent$default(this.getPickerViewModel(), "camera-video", null, 2, null);
                return;
            }
            case 3: {
                this.permissionRequestAndTakePicture();
                PickerViewModel.clickEvent$default(this.getPickerViewModel(), "camera-image", null, 2, null);
            }
        }
    }

    @Override  // androidx.fragment.app.O
    public void onCreate(Bundle bundle0) {
        this.supportRequestWindowFeature(1);
        super.onCreate(bundle0);
        this.getWindow().setFlags(0x400, 0x400);
        this.setContentView(layout.kphotopicker_activity_photo_picker);
        this.initObserve();
        this.requestPermissionForGallery();
    }

    private final void onFailTakePicture() {
        if(Build.VERSION.SDK_INT >= 29) {
            Uri uri0 = this.captureRequestUri;
            if(uri0 != null) {
                this.getContentResolver().delete(uri0, null, null);
            }
        }
    }

    private final void onFailTakeVideo() {
        if(Build.VERSION.SDK_INT >= 29) {
            Uri uri0 = this.captureRequestUri;
            if(uri0 != null) {
                this.getContentResolver().delete(uri0, null, null);
            }
        }
    }

    @Override  // androidx.fragment.app.O
    public void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
        A.checkNotNullParameter(arr_s, "permissions");
        A.checkNotNullParameter(arr_v, "grantResults");
        super.onRequestPermissionsResult(v, arr_s, arr_v);
        int v1 = 0;
        switch(v) {
            case 0x83F: {
                PermissionUtil permissionUtil0 = PermissionUtil.INSTANCE;
                MediaPermissionState mediaPermissionState0 = permissionUtil0.checkMediaPermissionState(arr_s, arr_v);
                if(mediaPermissionState0.isDenied()) {
                    this.showPermissionDialogForGallery();
                    return;
                }
                this.scanFolders();
                this.getPickerViewModel().setMediaPermissionState(mediaPermissionState0);
                permissionUtil0.reRequestMediaPermissionWhenGranted$kphotopicker_release(this, mediaPermissionState0);
                return;
            }
            case 0x840: {
                while(v1 < arr_v.length) {
                    if(arr_v[v1] == -1) {
                        this.showTakePicturePermissionDialog();
                        return;
                    }
                    ++v1;
                }
                this.permissionRequestAndTakePicture();
                return;
            }
            case 0x841: {
                break;
            }
            default: {
                return;
            }
        }
        while(v1 < arr_v.length) {
            if(arr_v[v1] == -1) {
                this.showTakeVideoPermissionDialog();
                return;
            }
            ++v1;
        }
        this.permissionRequestAndTakeVideo();
    }

    @Override  // androidx.fragment.app.O
    public void onResume() {
        super.onResume();
        MediaPermissionState mediaPermissionState0 = this.checkPermissionForGallery();
        if(mediaPermissionState0.isGranted()) {
            this.scanFolders();
            this.getPickerViewModel().setMediaPermissionState(mediaPermissionState0);
        }
    }

    private final void onSuccessTakePicture() {
        if(this.captureRequestUri != null) {
            this.getPickerViewModel().addPhotoImage(this.captureRequestUri);
            return;
        }
        File file0 = this.captureRequestFile;
        if(file0 != null) {
            A.checkNotNull(file0);
            MediaScannerConnection.scanFile(this, new String[]{file0.getPath()}, null, new b(this));
        }
    }

    private static final void onSuccessTakePicture$lambda$11(PhotoPickerActivity photoPickerActivity0, String s, Uri uri0) {
        A.checkNotNullParameter(photoPickerActivity0, "this$0");
        photoPickerActivity0.getPickerViewModel().addPhotoImage(uri0);
    }

    private final void onSuccessTakeVideo(Uri uri0) {
        Logger.INSTANCE.log("camera video url " + uri0 + " ");
        this.getPickerViewModel().addVideoMediaItemFromCamera(uri0, new U7.p() {
            {
                PhotoPickerActivity.this = photoPickerActivity0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Number)object0).intValue(), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(int v, int v1) {
                String s = PhotoPickerActivity.this.getResources().getString(v, new Object[]{v1});
                A.checkNotNullExpressionValue(s, "getString(...)");
                String s1 = PhotoPickerActivity.this.getResources().getString(string.toast_video_size_reach_limited, new Object[]{s});
                A.checkNotNullExpressionValue(s1, "getString(...)");
                Toast.makeText(PhotoPickerActivity.this, s1, 0).show();
            }
        }, new U7.p() {
            {
                PhotoPickerActivity.this = photoPickerActivity0;
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((Number)object0).intValue(), ((Number)object1).intValue());
                return L.INSTANCE;
            }

            public final void invoke(int v, int v1) {
                String s = PhotoPickerActivity.this.getResources().getString(v, new Object[]{v1});
                A.checkNotNullExpressionValue(s, "getString(...)");
                Toast.makeText(PhotoPickerActivity.this, s, 0).show();
            }
        });
    }

    private final void permissionRequestAndTakePicture() {
        if(this.requestPermissionsToTakePicture()) {
            this.takePicture();
        }
    }

    private final void permissionRequestAndTakeVideo() {
        if(this.requestPermissionsToTakeVideo()) {
            this.takeVideo();
        }
    }

    public final void replaceFragment(J j0, boolean z) {
        A.checkNotNullParameter(j0, "fragment");
        Q0 q00 = this.getSupportFragmentManager().beginTransaction();
        A.checkNotNullExpressionValue(q00, "beginTransaction(...)");
        q00.replace(id.content_view, j0, "");
        if(z) {
            q00.addToBackStack("");
        }
        q00.commit();
    }

    public static void replaceFragment$default(PhotoPickerActivity photoPickerActivity0, J j0, boolean z, int v, Object object0) {
        if((v & 2) != 0) {
            z = false;
        }
        photoPickerActivity0.replaceFragment(j0, z);
    }

    private final boolean requestPermissionForGallery() {
        GalleryType galleryType0 = this.getPickerViewModel().getGalleryType();
        com.kakao.kphotopicker.PhotoPickerActivity.requestPermissionForGallery.1 photoPickerActivity$requestPermissionForGallery$10 = new a() {
            {
                PhotoPickerActivity.this = photoPickerActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                PhotoPickerActivity.this.showPermissionDialogForGallery();
            }
        };
        return PermissionUtil.INSTANCE.requestMediaPermission(this, galleryType0, 0x83F, photoPickerActivity$requestPermissionForGallery$10);
    }

    private final boolean requestPermissionsToTakePicture() {
        com.kakao.kphotopicker.PhotoPickerActivity.requestPermissionsToTakePicture.1 photoPickerActivity$requestPermissionsToTakePicture$10 = new a() {
            {
                PhotoPickerActivity.this = photoPickerActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                PhotoPickerActivity.this.showTakePicturePermissionDialog();
            }
        };
        return PermissionUtil.INSTANCE.requestPermission(this, new String[]{"android.permission.CAMERA"}, 0x840, photoPickerActivity$requestPermissionsToTakePicture$10);
    }

    private final boolean requestPermissionsToTakeVideo() {
        com.kakao.kphotopicker.PhotoPickerActivity.requestPermissionsToTakeVideo.1 photoPickerActivity$requestPermissionsToTakeVideo$10 = new a() {
            {
                PhotoPickerActivity.this = photoPickerActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                PhotoPickerActivity.this.showTakeVideoPermissionDialog();
            }
        };
        return PermissionUtil.INSTANCE.requestPermission(this, new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"}, 0x841, photoPickerActivity$requestPermissionsToTakeVideo$10);
    }

    private final void scanFolders() {
        this.getPickerViewModel().loadFolders();
    }

    private final void showPermissionDialogForGallery() {
        int v = string.kphotopicker_permission_message_to_use_gallery;
        com.kakao.kphotopicker.PhotoPickerActivity.showPermissionDialogForGallery.1 photoPickerActivity$showPermissionDialogForGallery$10 = new a() {
            {
                PhotoPickerActivity.this = photoPickerActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                PhotoPickerActivity.this.finish();
            }
        };
        com.kakao.kphotopicker.PhotoPickerActivity.showPermissionDialogForGallery.2 photoPickerActivity$showPermissionDialogForGallery$20 = new a() {
            {
                PhotoPickerActivity.this = photoPickerActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                PhotoPickerActivity.this.finish();
            }
        };
        PermissionUtil.INSTANCE.showPermissionDialog(this, v, photoPickerActivity$showPermissionDialogForGallery$10, photoPickerActivity$showPermissionDialogForGallery$20);
    }

    private final void showTakePicturePermissionDialog() {
        PermissionUtil.showPermissionDialog$default(PermissionUtil.INSTANCE, this, string.kphotopicker_permission_message_to_take_picture, null, null, 12, null);
    }

    private final void showTakeVideoPermissionDialog() {
        PermissionUtil.showPermissionDialog$default(PermissionUtil.INSTANCE, this, string.kphotopicker_permission_message_to_take_video, null, null, 12, null);
    }

    private final void takePicture() {
        Intent intent0 = new Intent("android.media.action.IMAGE_CAPTURE");
        if(intent0.resolveActivity(this.getPackageManager()) != null) {
            intent0.putExtra("output", this.getCaptureImageFileUri());
            this.takePictureResultLauncher.launch(intent0);
        }
    }

    private static final void takePictureResultLauncher$lambda$0(PhotoPickerActivity photoPickerActivity0, ActivityResult activityResult0) {
        A.checkNotNullParameter(photoPickerActivity0, "this$0");
        if(activityResult0.getResultCode() == -1) {
            photoPickerActivity0.onSuccessTakePicture();
        }
        else {
            photoPickerActivity0.onFailTakePicture();
        }
        photoPickerActivity0.captureRequestUri = null;
        photoPickerActivity0.captureRequestFile = null;
    }

    private final void takeVideo() {
        Intent intent0 = new Intent("android.media.action.VIDEO_CAPTURE");
        if(Build.VERSION.SDK_INT >= 29) {
            Uri uri0 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
            A.checkNotNullExpressionValue(uri0, "EXTERNAL_CONTENT_URI");
            intent0.putExtra("output", this.createMediaContent(uri0));
        }
        if(intent0.resolveActivity(this.getPackageManager()) != null) {
            this.takeVideoResultLauncher.launch(intent0);
        }
    }

    private static final void takeVideoResultLauncher$lambda$1(PhotoPickerActivity photoPickerActivity0, ActivityResult activityResult0) {
        A.checkNotNullParameter(photoPickerActivity0, "this$0");
        if(activityResult0.getResultCode() == -1) {
            Uri uri0 = photoPickerActivity0.captureRequestUri;
            if(uri0 == null) {
                Intent intent0 = activityResult0.getData();
                uri0 = intent0 == null ? null : intent0.getData();
            }
            photoPickerActivity0.onSuccessTakeVideo(uri0);
        }
        else {
            photoPickerActivity0.onFailTakeVideo();
        }
        photoPickerActivity0.captureRequestUri = null;
    }
}

