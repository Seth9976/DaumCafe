package net.daum.android.cafe.v5.domain.usecase.upload.keditor;

import U7.p;
import U7.q;
import android.net.Uri;
import com.kakao.keditor.plugin.attrs.item.FileUploadable;
import com.kakao.keditor.plugin.attrs.item.ImageUploadable;
import com.kakao.keditor.plugin.itemspec.poll.PollSubItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.i0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.util.U;
import net.daum.android.cafe.util.Z;
import net.daum.android.cafe.util.setting.PhotoSize;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Error;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Progress;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Success;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel.File;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel.Image;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel.Video;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel;
import vb.b;

public final class KeFilesUploadUseCase extends BaseUseCase {
    public static final int $stable = 8;
    public final b a;
    public final U b;
    public final a c;
    public final e d;

    public KeFilesUploadUseCase(b b0, U u0, a a0, e e0) {
        A.checkNotNullParameter(b0, "bitmapUtil");
        A.checkNotNullParameter(u0, "fileUtil");
        A.checkNotNullParameter(a0, "getCafeAttachUploadFlowUseCase");
        A.checkNotNullParameter(e0, "getOtableAttachUploadFlowUseCase");
        super();
        this.a = b0;
        this.b = u0;
        this.c = a0;
        this.d = e0;
    }

    public static final String access$getPathForUpload(KeFilesUploadUseCase keFilesUploadUseCase0, FileUploadable fileUploadable0) {
        keFilesUploadUseCase0.getClass();
        Uri uri0 = Uri.parse(fileUploadable0.getSrc());
        A.checkNotNullExpressionValue(uri0, "parse(...)");
        String s = keFilesUploadUseCase0.b.getPathFromUri(uri0);
        return s == null ? "" : s;
    }

    public static final String access$getPathForUpload(KeFilesUploadUseCase keFilesUploadUseCase0, ImageUploadable imageUploadable0, PhotoSize photoSize0) {
        keFilesUploadUseCase0.getClass();
        String s = imageUploadable0.getPath();
        A.checkNotNull(s);
        if(!Z.isGifOrWebpFile(s)) {
            if(imageUploadable0 instanceof PollSubItem) {
                photoSize0 = PhotoSize.STANDARD;
            }
            return keFilesUploadUseCase0.a.getScaledBitmapPath(s, photoSize0.getSize());
        }
        return s;
    }

    public static final Object access$prepareUploadInfos(KeFilesUploadUseCase keFilesUploadUseCase0, List list0, PhotoSize photoSize0, d d0) {
        keFilesUploadUseCase0.getClass();
        return j.withContext(j0.getIO(), new KeFilesUploadUseCase.prepareUploadInfos.2(list0, keFilesUploadUseCase0, photoSize0, null), d0);
    }

    public static final int access$uploadErrorMessageId(KeFilesUploadUseCase keFilesUploadUseCase0, UploadInfoModel uploadInfoModel0) {
        keFilesUploadUseCase0.getClass();
        if(uploadInfoModel0 instanceof Image) {
            return Z0.Common_message_upload_image;
        }
        if(uploadInfoModel0 instanceof Video) {
            return Z0.Common_message_upload_video;
        }
        if(!(uploadInfoModel0 instanceof File)) {
            throw new NoWhenBranchMatchedException();
        }
        return Z0.Common_message_upload_attachfile;
    }

    public final Object uploadFiles(List list0, PhotoSize photoSize0, o o0, d d0) {
        return kotlinx.coroutines.flow.j.onStart(kotlinx.coroutines.flow.j.flow(new p(list0, photoSize0, o0, null) {
            final List $items;
            final PhotoSize $resizePhotoSize;
            final o $uploadTarget;
            private Object L$0;
            Object L$1;
            int label;

            {
                KeFilesUploadUseCase.this = keFilesUploadUseCase0;
                this.$items = list0;
                this.$resizePhotoSize = photoSize0;
                this.$uploadTarget = o0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.usecase.upload.keditor.KeFilesUploadUseCase.uploadFiles.2(KeFilesUploadUseCase.this, this.$items, this.$resizePhotoSize, this.$uploadTarget, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((net.daum.android.cafe.v5.domain.usecase.upload.keditor.KeFilesUploadUseCase.uploadFiles.2)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                h h0;
                i i0 = (i)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.L$0 = i0;
                        this.label = 1;
                        object0 = KeFilesUploadUseCase.access$prepareUploadInfos(KeFilesUploadUseCase.this, this.$items, this.$resizePhotoSize, this);
                        if(object0 == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 2: {
                        List list0 = (List)this.L$1;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                o o0 = this.$uploadTarget;
                KeFilesUploadUseCase keFilesUploadUseCase0 = KeFilesUploadUseCase.this;
                ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(((List)object0), 10));
                for(Object object2: ((List)object0)) {
                    UploadInfoModel uploadInfoModel0 = (UploadInfoModel)object2;
                    if(o0 instanceof m) {
                        h0 = keFilesUploadUseCase0.c.invoke(((m)o0).getGrpCode(), uploadInfoModel0);
                    }
                    else {
                        if(!(o0 instanceof n)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        h0 = keFilesUploadUseCase0.d.invoke(((n)o0).getTableId(), uploadInfoModel0);
                    }
                    arrayList0.add(h0);
                }
                h h1 = kotlinx.coroutines.flow.j.scan(kotlinx.coroutines.flow.j.merge(arrayList0), new MultiUploadProgressInfo(this.$items, ((List)object0), i0), new q(KeFilesUploadUseCase.this, null) {
                    final i $$this$flow;
                    Object L$0;
                    Object L$1;
                    int label;

                    {
                        this.$$this$flow = i0;
                        KeFilesUploadUseCase.this = keFilesUploadUseCase0;
                        super(3, d0);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke(((MultiUploadProgressInfo)object0), ((FileUploadStatusModel)object1), ((d)object2));
                    }

                    public final Object invoke(MultiUploadProgressInfo multiUploadProgressInfo0, FileUploadStatusModel fileUploadStatusModel0, d d0) {
                        net.daum.android.cafe.v5.domain.usecase.upload.keditor.KeFilesUploadUseCase.uploadFiles.2.2 keFilesUploadUseCase$uploadFiles$2$20 = new net.daum.android.cafe.v5.domain.usecase.upload.keditor.KeFilesUploadUseCase.uploadFiles.2.2(this.$$this$flow, KeFilesUploadUseCase.this, d0);
                        keFilesUploadUseCase$uploadFiles$2$20.L$0 = multiUploadProgressInfo0;
                        keFilesUploadUseCase$uploadFiles$2$20.L$1 = fileUploadStatusModel0;
                        return keFilesUploadUseCase$uploadFiles$2$20.invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = (MultiUploadProgressInfo)this.L$0;
                        FileUploadStatusModel fileUploadStatusModel0 = (FileUploadStatusModel)this.L$1;
                        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                if(fileUploadStatusModel0 instanceof Progress) {
                                    this.L$0 = object1;
                                    this.L$1 = null;
                                    this.label = 1;
                                    return ((MultiUploadProgressInfo)object1).updateProgress(((Progress)fileUploadStatusModel0), this) == object2 ? object2 : object1;
                                }
                                if(fileUploadStatusModel0 instanceof Success) {
                                    this.L$0 = object1;
                                    this.L$1 = null;
                                    this.label = 2;
                                    return ((MultiUploadProgressInfo)object1).updateComplete(((Success)fileUploadStatusModel0), this) == object2 ? object2 : object1;
                                }
                                if(!(fileUploadStatusModel0 instanceof Error)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                UploadInfoModel uploadInfoModel0 = ((Error)fileUploadStatusModel0).getUploadModel();
                                net.daum.android.cafe.v5.domain.usecase.upload.keditor.h h0 = new net.daum.android.cafe.v5.domain.usecase.upload.keditor.h(KeFilesUploadUseCase.access$uploadErrorMessageId(KeFilesUploadUseCase.this, uploadInfoModel0));
                                this.L$0 = object1;
                                this.L$1 = null;
                                this.label = 3;
                                return this.$$this$flow.emit(h0, this) == object2 ? object2 : object1;
                            }
                            case 1: 
                            case 2: 
                            case 3: {
                                r.throwOnFailure(object0);
                                return object1;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                });
                this.L$0 = null;
                this.L$1 = O7.i.nullOutSpilledVariable(((List)object0));
                this.label = 2;
                return kotlinx.coroutines.flow.j.collect(h1, this) == object1 ? object1 : L.INSTANCE;
            }
        }), new p(null) {
            final List $items;
            private Object L$0;
            int label;

            {
                this.$items = list0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.usecase.upload.keditor.KeFilesUploadUseCase.uploadFiles.3(this.$items, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((i)object0), ((d)object1));
            }

            public final Object invoke(i i0, d d0) {
                return ((net.daum.android.cafe.v5.domain.usecase.upload.keditor.KeFilesUploadUseCase.uploadFiles.3)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i0 = (i)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        net.daum.android.cafe.v5.domain.usecase.upload.keditor.i i1 = new net.daum.android.cafe.v5.domain.usecase.upload.keditor.i(0, this.$items.size(), 0);
                        this.L$0 = null;
                        this.label = 1;
                        return i0.emit(i1, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }
}

