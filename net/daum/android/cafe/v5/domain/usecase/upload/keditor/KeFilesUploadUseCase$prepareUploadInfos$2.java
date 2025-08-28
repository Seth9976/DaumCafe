package net.daum.android.cafe.v5.domain.usecase.upload.keditor;

import O7.d;
import U7.p;
import com.kakao.keditor.plugin.attrs.item.FileUploadable;
import com.kakao.keditor.plugin.attrs.item.ImageUploadable;
import com.kakao.keditor.plugin.attrs.item.Uploadable;
import com.kakao.keditor.plugin.attrs.item.VideoUploadable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlinx.coroutines.V;
import net.daum.android.cafe.util.setting.PhotoSize;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel.File;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel.Image;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel.Video;

@d(c = "net.daum.android.cafe.v5.domain.usecase.upload.keditor.KeFilesUploadUseCase$prepareUploadInfos$2", f = "KeFilesUploadUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u000E\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001A\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lnet/daum/android/cafe/v5/domain/model/UploadInfoModel;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
final class KeFilesUploadUseCase.prepareUploadInfos.2 extends SuspendLambda implements p {
    final List $items;
    final PhotoSize $resizePhotoSize;
    int label;

    public KeFilesUploadUseCase.prepareUploadInfos.2(List list0, KeFilesUploadUseCase keFilesUploadUseCase0, PhotoSize photoSize0, kotlin.coroutines.d d0) {
        this.$items = list0;
        KeFilesUploadUseCase.this = keFilesUploadUseCase0;
        this.$resizePhotoSize = photoSize0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        return new KeFilesUploadUseCase.prepareUploadInfos.2(this.$items, KeFilesUploadUseCase.this, this.$resizePhotoSize, d0);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
    }

    public final Object invoke(V v0, kotlin.coroutines.d d0) {
        return ((KeFilesUploadUseCase.prepareUploadInfos.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        Image uploadInfoModel$Image0;
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        KeFilesUploadUseCase keFilesUploadUseCase0 = KeFilesUploadUseCase.this;
        PhotoSize photoSize0 = this.$resizePhotoSize;
        Object object1 = new ArrayList(i0.collectionSizeOrDefault(this.$items, 10));
        int v = 0;
        for(Object object2: this.$items) {
            if(v < 0) {
                h0.throwIndexOverflow();
            }
            if(((Uploadable)object2) instanceof ImageUploadable) {
                uploadInfoModel$Image0 = new Image(KeFilesUploadUseCase.access$getPathForUpload(keFilesUploadUseCase0, ((ImageUploadable)(((Uploadable)object2))), photoSize0), v);
            }
            else if(((Uploadable)object2) instanceof FileUploadable) {
                uploadInfoModel$Image0 = new File(KeFilesUploadUseCase.access$getPathForUpload(keFilesUploadUseCase0, ((FileUploadable)(((Uploadable)object2)))), v);
            }
            else if(((Uploadable)object2) instanceof VideoUploadable) {
                uploadInfoModel$Image0 = new Video(((Uploadable)object2).getPath(), v);
            }
            else {
                uploadInfoModel$Image0 = new File(((Uploadable)object2).getPath(), v);
            }
            ((Collection)object1).add(uploadInfoModel$Image0);
            ++v;
        }
        return object1;
    }
}

