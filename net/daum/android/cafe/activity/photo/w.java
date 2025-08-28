package net.daum.android.cafe.activity.photo;

import Bc.c;
import android.content.Intent;
import androidx.activity.result.f;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.lifecycle.G;
import com.kakao.kphotopicker.picker.MediaItem.Photo;
import com.kakao.kphotopicker.picker.MediaItem;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;
import net.daum.android.cafe.activity.photo.di.a;
import net.daum.android.cafe.activity.photo.di.d;
import net.daum.android.cafe.activity.photo.di.e;
import net.daum.android.cafe.external.editor.KeditorServiceDomain;
import net.daum.android.cafe.external.editor.i;
import net.daum.android.cafe.model.DevicePhoto;
import net.daum.android.cafe.util.V;
import vb.b;

public final class w {
    public static final int $stable;
    public static final s Companion;
    public final O a;
    public final H b;
    public b bitmapUtil;
    public final l c;
    public a cafePickPhotoUploaderFactory;
    public z d;
    public final r e;
    public final l f;
    public final f g;
    public final f h;
    public i photoPicker;
    public d photoUploaderFactory;

    static {
        w.Companion = new s(null);
        w.$stable = 8;
    }

    public w(O o0, H h0) {
        A.checkNotNullParameter(o0, "activity");
        A.checkNotNullParameter(h0, "uploaderTarget");
        super();
        this.a = o0;
        this.b = h0;
        this.c = n.lazy(new p(this, 0));
        this.f = n.lazy(new p(this, 1));
        this.e = new r(this);
        J j0 = h0.getFromFragment();
        f f0 = null;
        f f1 = j0 == null ? null : j0.registerForActivityResult(new j.p(), new q(this, 0));
        if(f1 == null) {
            f1 = o0.registerForActivityResult(new j.p(), new q(this, 1));
        }
        this.g = f1;
        J j1 = h0.getFromFragment();
        if(j1 != null) {
            f0 = j1.registerForActivityResult(new j.p(), new q(this, 2));
        }
        if(f0 == null) {
            f0 = o0.registerForActivityResult(new j.p(), new q(this, 3));
        }
        this.h = f0;
    }

    public final void a(int v) {
        if(!this.a.isFinishing()) {
            l l0 = this.c;
            if(((Kd.d)l0.getValue()).isShowing()) {
                ((Kd.d)l0.getValue()).dismiss();
            }
        }
        z z0 = this.d;
        if(z0 != null) {
            z0.onFailed(v);
        }
    }

    public static final void access$failPickPhoto(w w0, int v) {
        w0.a(v);
    }

    public static final O access$getActivity$p(w w0) {
        return w0.a;
    }

    public static final f access$getCropImageLauncher$p(w w0) {
        return w0.h;
    }

    public static final Object access$processResize(w w0, PickPhotoExtra pickPhotoExtra0, kotlin.coroutines.d d0) {
        w0.getClass();
        kotlinx.coroutines.s s0 = new kotlinx.coroutines.s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        w0.b().resizeImage(w0.getBitmapUtil(), pickPhotoExtra0.getUrl(), new u(s0), new v(s0));
        Object object0 = s0.getResult();
        if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public static final Object access$processResizeIfNeeded(w w0, List list0, kotlin.coroutines.d d0) {
        w0.getClass();
        return j.withContext(j0.getDefault(), new PickPhotoProcessor.processResizeIfNeeded.2(list0, w0, null), d0);
    }

    public static final Object access$processUploadIfNeeded(w w0, List list0, kotlin.coroutines.d d0) {
        w0.getClass();
        return j.withContext(j0.getIO(), new PickPhotoProcessor.processUploadIfNeeded.2(list0, w0, null), d0);
    }

    public static final void access$showProgress(w w0) {
        if(!w0.a.isFinishing()) {
            l l0 = w0.c;
            if(!((Kd.d)l0.getValue()).isShowing()) {
                ((Kd.d)l0.getValue()).show();
            }
        }
    }

    public static final void access$successResultList(w w0, List list0) {
        if(!w0.a.isFinishing()) {
            l l0 = w0.c;
            if(((Kd.d)l0.getValue()).isShowing()) {
                ((Kd.d)l0.getValue()).dismiss();
            }
        }
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            arrayList0.add(((PickPhotoExtra)object0).getUrl());
        }
        ArrayList arrayList1 = new ArrayList(arrayList0);
        z z0 = w0.d;
        if(z0 != null) {
            z0.onSucceed(arrayList1, list0);
        }
    }

    public final e b() {
        return (e)this.f.getValue();
    }

    public final void c(Intent intent0) {
        if(intent0 != null) {
            ArrayList arrayList0 = intent0.getStringArrayListExtra("RESULT");
            if(arrayList0 != null && !arrayList0.isEmpty()) {
                List list0 = f0.listOf(((String)arrayList0.get(0)));
                kotlinx.coroutines.l.launch$default(G.getLifecycleScope(this.a), null, null, new PickPhotoProcessor.successPickPhotoList.1(this, list0, null), 3, null);
                return;
            }
        }
        this.a(PickerError.PICKER_ATTACH_ERROR.getCode());
    }

    public final void d(Intent intent0) {
        List list0 = ((net.daum.android.cafe.external.editor.f)this.getPhotoPicker()).getMediaList(intent0);
        if(list0 == null) {
            list0 = h0.emptyList();
        }
        O o0 = this.a;
        DevicePhoto devicePhoto0 = null;
        if(list0.size() == 1) {
            MediaItem mediaItem0 = (MediaItem)list0.get(0);
            if(mediaItem0 instanceof Photo) {
                String s = ((Photo)mediaItem0).getEditedPath();
                if(s == null) {
                    s = ((Photo)mediaItem0).getData();
                }
                if(this.b().getCropRatio() == -1.0f || ((Photo)mediaItem0).isGif()) {
                    goto label_23;
                }
                if(new File(s).exists()) {
                    devicePhoto0 = new DevicePhoto();
                    devicePhoto0.setPath(s);
                    devicePhoto0.setFileSize(V.getFileSize(s));
                }
                if(devicePhoto0 == null) {
                    this.a(PickerError.PICKER_ATTACH_NOT_EXIST.getCode());
                    return;
                }
                r r0 = this.e;
                if(r0 != null) {
                    r0.onCropImage(devicePhoto0, this.b().getCropRatio());
                    return;
                label_23:
                    List list1 = f0.listOf(s);
                    kotlinx.coroutines.l.launch$default(G.getLifecycleScope(o0), null, null, new PickPhotoProcessor.successPickPhotoList.1(this, list1, null), 3, null);
                }
            }
        }
        else {
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: list0) {
                if(object0 instanceof Photo) {
                    arrayList0.add(object0);
                }
            }
            ArrayList arrayList1 = new ArrayList();
            for(Object object1: arrayList0) {
                if(this.b().getCropRatio() == -1.0f || ((Photo)object1).isGif()) {
                    arrayList1.add(object1);
                }
            }
            ArrayList arrayList2 = new ArrayList(i0.collectionSizeOrDefault(arrayList1, 10));
            for(Object object2: arrayList1) {
                Photo mediaItem$Photo0 = (Photo)object2;
                String s1 = mediaItem$Photo0.getEditedPath();
                if(s1 == null) {
                    s1 = mediaItem$Photo0.getData();
                }
                arrayList2.add(s1);
            }
            kotlinx.coroutines.l.launch$default(G.getLifecycleScope(o0), null, null, new PickPhotoProcessor.successPickPhotoList.1(this, arrayList2, null), 3, null);
        }
    }

    public final b getBitmapUtil() {
        b b0 = this.bitmapUtil;
        if(b0 != null) {
            return b0;
        }
        A.throwUninitializedPropertyAccessException("bitmapUtil");
        return null;
    }

    public final a getCafePickPhotoUploaderFactory() {
        a a0 = this.cafePickPhotoUploaderFactory;
        if(a0 != null) {
            return a0;
        }
        A.throwUninitializedPropertyAccessException("cafePickPhotoUploaderFactory");
        return null;
    }

    public final i getPhotoPicker() {
        i i0 = this.photoPicker;
        if(i0 != null) {
            return i0;
        }
        A.throwUninitializedPropertyAccessException("photoPicker");
        return null;
    }

    public final d getPhotoUploaderFactory() {
        d d0 = this.photoUploaderFactory;
        if(d0 != null) {
            return d0;
        }
        A.throwUninitializedPropertyAccessException("photoUploaderFactory");
        return null;
    }

    public final z getPickPhotoResultListener() {
        return this.d;
    }

    public final H getUploaderTarget() {
        return this.b;
    }

    public final void setBitmapUtil(b b0) {
        A.checkNotNullParameter(b0, "<set-?>");
        this.bitmapUtil = b0;
    }

    public final void setCafePickPhotoUploaderFactory(a a0) {
        A.checkNotNullParameter(a0, "<set-?>");
        this.cafePickPhotoUploaderFactory = a0;
    }

    public final void setPhotoPicker(i i0) {
        A.checkNotNullParameter(i0, "<set-?>");
        this.photoPicker = i0;
    }

    public final void setPhotoUploaderFactory(d d0) {
        A.checkNotNullParameter(d0, "<set-?>");
        this.photoUploaderFactory = d0;
    }

    public final void setPickPhotoResultListener(z z0) {
        this.d = z0;
    }

    public final void startPickPhoto(int v, int v1, KeditorServiceDomain keditorServiceDomain0, boolean z, float f, U7.l l0) {
        A.checkNotNullParameter(l0, "configBuilder");
        this.b().setNeedResize(z);
        this.b().setCropRatio(f);
        i i0 = this.getPhotoPicker();
        c c0 = new c(17, keditorServiceDomain0, l0);
        Intent intent0 = ((net.daum.android.cafe.external.editor.f)i0).newIntent(this.a, v, v1, c0);
        this.g.launch(intent0);
    }

    public static void startPickPhoto$default(w w0, int v, int v1, KeditorServiceDomain keditorServiceDomain0, boolean z, float f, U7.l l0, int v2, Object object0) {
        U7.l l1 = (v2 & 0x20) == 0 ? l0 : new bd.a(24);
        w0.startPickPhoto(((v2 & 1) == 0 ? v : 0), ((v2 & 2) == 0 ? v1 : 0), keditorServiceDomain0, z, ((v2 & 16) == 0 ? f : -1.0f), l1);
    }
}

