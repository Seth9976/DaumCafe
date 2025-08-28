package net.daum.android.cafe.activity.write.memo;

import Ab.w;
import Bb.g;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.f;
import androidx.fragment.app.Q0;
import com.kakao.kphotopicker.PhotoEditor;
import j.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import m3.k;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.image.ImageViewerActivity;
import net.daum.android.cafe.activity.photo.PickerError;
import net.daum.android.cafe.activity.write.article.data.WriteType;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.model.Article;
import net.daum.android.cafe.model.image.ImageItem;
import net.daum.android.cafe.model.write.AttachableImage;
import net.daum.android.cafe.model.write.WriteArticleEntity;
import net.daum.android.cafe.model.write.WriteArticleSettingInfo;
import net.daum.android.cafe.util.V;
import net.daum.android.cafe.util.Z;
import net.daum.android.cafe.util.k0;
import net.daum.android.cafe.util.x0;
import zb.e;

@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00A2\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0019\u001A\u00020\u001A2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001CH\u0014J\b\u0010\u001D\u001A\u00020\u001AH\u0002J\u0006\u0010\u001E\u001A\u00020\u001AJ\b\u0010\u001F\u001A\u00020\u001AH\u0002J \u0010 \u001A\u00020\u001A2\u0006\u0010\f\u001A\u00020!2\u0006\u0010\"\u001A\u00020\u00062\u0006\u0010#\u001A\u00020$H\u0002J\"\u0010%\u001A\u00020\u001A2\u0006\u0010&\u001A\u00020\'2\u0006\u0010(\u001A\u00020\'2\b\u0010)\u001A\u0004\u0018\u00010\u0018H\u0014J\u0012\u0010*\u001A\u00020\u001A2\b\u0010)\u001A\u0004\u0018\u00010\u0018H\u0002J\u0012\u0010+\u001A\u00020\u001A2\b\u0010)\u001A\u0004\u0018\u00010\u0018H\u0002J\u0016\u0010,\u001A\u00020\u001A2\f\u0010-\u001A\b\u0012\u0004\u0012\u00020\u000F0.H\u0016J\"\u0010/\u001A\u00020\u001A2\u0006\u00100\u001A\u00020\u000F2\b\u0010\u0005\u001A\u0004\u0018\u00010\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\u0006J\u000E\u00101\u001A\u00020\u001A2\u0006\u00100\u001A\u00020\u000FJ\u0010\u00102\u001A\u00020\u001A2\u0006\u00100\u001A\u00020\u000FH\u0002J*\u00103\u001A\u00020\u001A2\u0016\u00104\u001A\u0012\u0012\u0004\u0012\u00020\u000605j\b\u0012\u0004\u0012\u00020\u0006`62\b\u00100\u001A\u0004\u0018\u00010\u000FH\u0002J\u0010\u00107\u001A\u00020\u001A2\b\u00108\u001A\u0004\u0018\u000109J\u0010\u0010:\u001A\u00020\u001A2\b\u00108\u001A\u0004\u0018\u000109J\u0010\u0010;\u001A\u00020\u001A2\u0006\u0010<\u001A\u00020\u001CH\u0014J\u0010\u0010=\u001A\u00020\u001A2\u0006\u0010\u001B\u001A\u00020\u001CH\u0014J+\u0010>\u001A\u00020\u001A2\u0006\u0010&\u001A\u00020\'2\f\u0010?\u001A\b\u0012\u0004\u0012\u00020\u00060@2\u0006\u0010A\u001A\u00020BH\u0016\u00A2\u0006\u0002\u0010CR\u0010\u0010\u0005\u001A\u0004\u0018\u00010\u0006X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001A\u0004\u0018\u00010\u0006X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\b\u001A\u0004\u0018\u00010\tX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\n\u001A\u0004\u0018\u00010\u000BX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\f\u001A\u0004\u0018\u00010\rX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u000E\u001A\u0004\u0018\u00010\u000FX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001E\u0010\u0010\u001A\u00020\u00118\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001A\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006D"}, d2 = {"Lnet/daum/android/cafe/activity/write/memo/WriteMemoActivity;", "Lnet/daum/android/cafe/activity/CafeBaseAppCompatActivity;", "Lnet/daum/android/cafe/activity/write/memo/listener/WriteMediaManagerListener;", "<init>", "()V", "grpCode", "", "fldId", "article", "Lnet/daum/android/cafe/model/Article;", "writeType", "Lnet/daum/android/cafe/activity/write/article/data/WriteType;", "fragment", "Lnet/daum/android/cafe/activity/write/memo/WriteFragment;", "editStartImage", "Lnet/daum/android/cafe/model/write/AttachableImage;", "photoEditor", "Lcom/kakao/kphotopicker/PhotoEditor;", "getPhotoEditor", "()Lcom/kakao/kphotopicker/PhotoEditor;", "setPhotoEditor", "(Lcom/kakao/kphotopicker/PhotoEditor;)V", "editPhotoResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initData", "finishAndReloadView", "initWriteFragment", "addFragment", "Landroidx/fragment/app/Fragment;", "TAG", "isAddStack", "", "onActivityResult", "requestCode", "", "resultCode", "data", "setTempWriteArticle", "setAttachPhotoData", "onSuccessResize", "attachableImageList", "", "previewPhoto", "attachableImage", "goToEditPhoto", "setEditImage", "applyEditedPhoto", "paths", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "goToWriteArticleSetting", "writeArticleSettingInfo", "Lnet/daum/android/cafe/model/write/WriteArticleSettingInfo;", "applyWriteArticleSetting", "onSaveInstanceState", "outState", "onRestoreInstanceState", "onRequestPermissionsResult", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class WriteMemoActivity extends c implements e {
    public static final int $stable = 8;
    public AttachableImage A;
    public final f B;
    public PhotoEditor photoEditor;
    public String v;
    public String w;
    public Article x;
    public WriteType y;
    public WriteFragment z;

    public WriteMemoActivity() {
        super();
        this.B = this.registerForActivityResult(new p(), new k(this, 28));
    }

    public final void applyWriteArticleSetting(WriteArticleSettingInfo writeArticleSettingInfo0) {
        WriteFragment writeFragment0 = this.z;
        if(writeFragment0 != null) {
            writeFragment0.applyWriteArticleSettingInfo(writeArticleSettingInfo0);
        }
    }

    public final void finishAndReloadView() {
        Intent intent0 = new Intent();
        intent0.putExtra("WRITE_ARTICLE_SPAM", true);
        this.setResult(0, intent0);
        this.finish();
    }

    public final PhotoEditor getPhotoEditor() {
        PhotoEditor photoEditor0 = this.photoEditor;
        if(photoEditor0 != null) {
            return photoEditor0;
        }
        A.throwUninitializedPropertyAccessException("photoEditor");
        return null;
    }

    public final void goToEditPhoto(AttachableImage attachableImage0) {
        A.checkNotNullParameter(attachableImage0, "attachableImage");
        ArrayList arrayList0 = new ArrayList();
        String s = attachableImage0.getOriginalUri();
        A.checkNotNullExpressionValue(s, "getOriginalUri(...)");
        arrayList0.add(s);
        PhotoEditor photoEditor0 = this.getPhotoEditor();
        String s1 = V.getCacheDataDir().getPath();
        A.checkNotNullExpressionValue(s1, "getPath(...)");
        Intent intent0 = photoEditor0.newIntent(this, arrayList0, s1);
        if(intent0 == null) {
            return;
        }
        this.B.launch(intent0);
        this.A = attachableImage0;
    }

    public final void goToWriteArticleSetting(WriteArticleSettingInfo writeArticleSettingInfo0) {
        g g0 = g.newInstance(writeArticleSettingInfo0);
        A.checkNotNullExpressionValue(g0, "newInstance(...)");
        A.checkNotNullExpressionValue(g.TAG, "TAG");
        this.h(g0, g.TAG, true);
    }

    public final void h(CafeBaseFragment cafeBaseFragment0, String s, boolean z) {
        if(this.isFinishing()) {
            return;
        }
        Q0 q00 = this.getSupportFragmentManager().beginTransaction();
        A.checkNotNullExpressionValue(q00, "beginTransaction(...)");
        q00.add(T0.activity_write_layout_for_fragments, cafeBaseFragment0, s);
        if(z) {
            q00.addToBackStack(null);
        }
        q00.commitAllowingStateLoss();
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onActivityResult(int v, int v1, Intent intent0) {
        super.onActivityResult(v, v1, intent0);
        int v2 = 0;
        switch(v1) {
            case -1: {
                if(v == RequestCode.PICK_PHOTO_MULTI.getCode()) {
                    ArrayList arrayList0 = intent0 == null ? null : intent0.getStringArrayListExtra("RESULT");
                    if(arrayList0 == null || arrayList0.size() < 1) {
                        x0.showToast(this, Z0.Common_message_upload_fail);
                        return;
                    }
                    Object object0 = arrayList0.get(0);
                    String s = Z.getMimeTypeOfImage(((String)object0));
                    long v3 = V.getFileSize(((String)object0));
                    WriteFragment writeFragment0 = this.z;
                    if(writeFragment0 != null) {
                        writeFragment0.addAttachableImage(f0.listOf(new AttachableImage(((String)object0), ((String)object0), v3, s)));
                        return;
                    }
                }
                else if(v == RequestCode.WRITE_ACTIVITY_MEMO_TEMP_WRITE_ARTICLE_LIST.getCode()) {
                    int v4 = w.getTempWriteArticleId(this, intent0);
                    WriteFragment writeFragment1 = this.z;
                    if(writeFragment1 != null) {
                        writeFragment1.setTempWriteArticle(v4);
                        return;
                    }
                }
                break;
            }
            case 0: {
                if(v == 9029) {
                    x0.showToast(this, Z0.AlertDialog_toast_not_login);
                    this.finish();
                    return;
                }
                if(v == RequestCode.PICK_PHOTO_MULTI.getCode()) {
                    if(intent0 != null) {
                        v2 = intent0.getIntExtra("pickerErrorCode", 0);
                    }
                    x0.showToast(this, PickerError.Companion.getMessage(v2));
                    return;
                }
                break;
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.write.memo.c
    public final void onCreate(Bundle bundle0) {
        this.v = this.getIntent().getStringExtra("GRPCODE");
        this.w = this.getIntent().getStringExtra("FLDID");
        Intent intent0 = this.getIntent();
        A.checkNotNullExpressionValue(intent0, "getIntent(...)");
        this.x = (Article)y.getSerializableExtraCompat(intent0, "ARTICLE", Article.class);
        Intent intent1 = this.getIntent();
        A.checkNotNullExpressionValue(intent1, "getIntent(...)");
        this.y = (WriteType)y.getSerializableExtraCompat(intent1, "WRITE_TYPE", WriteType.class);
        super.onCreate(bundle0);
        this.setContentView(V0.activity_write);
        WriteFragment writeFragment0 = WriteFragment.Companion.newInstance(this.v, this.w, this.x, this.y);
        this.z = writeFragment0;
        A.checkNotNull(writeFragment0);
        this.h(writeFragment0, WriteFragment.TAG, false);
    }

    @Override  // androidx.fragment.app.O
    public void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
        A.checkNotNullParameter(arr_s, "permissions");
        A.checkNotNullParameter(arr_v, "grantResults");
        super.onRequestPermissionsResult(v, arr_s, arr_v);
        if(arr_v[0] != 0) {
            if(!k0.shouldShowRequestPermissionRationale(this, arr_s[0])) {
                k0.showCustomPermissionRationaleDialog(this);
            }
            return;
        }
        if(v == RequestCode.REQUEST_WRITE_EXTERNAL_STORAGE_FOR_PHOTO.getCode() || v == RequestCode.REQUEST_WRITE_EXTERNAL_STORAGE_FOR_VIDEO.getCode() || v == RequestCode.REQUEST_WRITE_EXTERNAL_STORAGE_FOR_FILE.getCode()) {
            WriteFragment writeFragment0 = this.z;
            if(writeFragment0 != null) {
                writeFragment0.performIconClick(v);
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onRestoreInstanceState(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "savedInstanceState");
        super.onRestoreInstanceState(bundle0);
        WriteArticleEntity writeArticleEntity0 = (WriteArticleEntity)bundle0.getSerializable("WRITE_ARTICLE_ENTITY");
        WriteFragment writeFragment0 = this.z;
        if(writeFragment0 != null) {
            writeFragment0.setWriteArticleEntity(writeArticleEntity0);
        }
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onSaveInstanceState(Bundle bundle0) {
        A.checkNotNullParameter(bundle0, "outState");
        super.onSaveInstanceState(bundle0);
        bundle0.putSerializable("WRITE_ARTICLE_ENTITY", (this.z == null ? null : this.z.makeWriteArticleEntity()));
    }

    @Override  // zb.e
    public void onSuccessResize(List list0) {
        A.checkNotNullParameter(list0, "attachableImageList");
        WriteFragment writeFragment0 = this.z;
        if(writeFragment0 != null) {
            writeFragment0.addAttachableImage(list0);
        }
    }

    public final void previewPhoto(AttachableImage attachableImage0, String s, String s1) {
        A.checkNotNullParameter(attachableImage0, "attachableImage");
        ArrayList arrayList0 = new ArrayList();
        arrayList0.add(new ImageItem(attachableImage0.getOriginalUri()));
        net.daum.android.cafe.activity.image.g g0 = ImageViewerActivity.Companion.intent(this).imageItems(arrayList0).showDownloadButton(false);
        if(s != null && s.length() != 0) {
            g0.grpCode(s);
        }
        if(s1 != null && s1.length() != 0) {
            g0.fldId(s1);
        }
        g0.start();
    }

    public final void setPhotoEditor(PhotoEditor photoEditor0) {
        A.checkNotNullParameter(photoEditor0, "<set-?>");
        this.photoEditor = photoEditor0;
    }
}

