package net.daum.android.cafe.v5.domain.usecase.upload.keditor;

import com.kakao.keditor.plugin.attrs.item.Uploadable;
import com.kakao.keditor.plugin.itemspec.video.VideoItem;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Progress;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Success.File;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Success.Image;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Success.Video;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Success;
import net.daum.android.cafe.v5.domain.model.VideoInfoResultModel;

public final class MultiUploadProgressInfo {
    public final List a;
    public final List b;
    public final i c;
    public final AtomicInteger d;
    public final ArrayList e;

    public MultiUploadProgressInfo(List list0, List list1, i i0) {
        A.checkNotNullParameter(list0, "items");
        A.checkNotNullParameter(list1, "uploadInfos");
        A.checkNotNullParameter(i0, "flowCollector");
        super();
        this.a = list0;
        this.b = list1;
        this.c = i0;
        this.d = new AtomicInteger(0);
        int v = list1.size();
        ArrayList arrayList0 = new ArrayList(v);
        for(int v1 = 0; v1 < v; ++v1) {
            arrayList0.add(new Progress(v1, 0));
        }
        this.e = arrayList0;
    }

    public final Object a(d d0) {
        if(this.d.get() == this.b.size()) {
            Object object0 = this.c.emit(k.INSTANCE, d0);
            return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
        }
        return L.INSTANCE;
    }

    public static final Object access$emitSuccessIfCompletedAll(MultiUploadProgressInfo multiUploadProgressInfo0, d d0) {
        return multiUploadProgressInfo0.a(d0);
    }

    public final int calculateTotalPercentage() {
        ArrayList arrayList0 = this.e;
        int v = 0;
        for(Object object0: arrayList0) {
            v += ((Progress)object0).getPercentage();
        }
        return v / arrayList0.size();
    }

    public final Object emitSingleItemUploaded(Success fileUploadStatusModel$Success0, d d0) {
        String s;
        int v = fileUploadStatusModel$Success0.getUploadItemIndex();
        Uploadable uploadable0 = (Uploadable)this.a.get(v);
        if(fileUploadStatusModel$Success0 instanceof Image) {
            s = ((Image)fileUploadStatusModel$Success0).getResult().getProperty().getFilename();
        }
        else {
            s = fileUploadStatusModel$Success0 instanceof File ? ((File)fileUploadStatusModel$Success0).getResult().getProperty().getFilename() : "";
        }
        if(s.length() == 0) {
            String s1 = uploadable0.getPath();
            A.checkNotNull(s1);
            s = new java.io.File(s1).getName();
        }
        A.checkNotNull(s);
        j j0 = new j(fileUploadStatusModel$Success0, s);
        Object object0 = this.c.emit(j0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public final List getLatestProgressList() {
        return this.e;
    }

    public final AtomicInteger getSuccessCount() {
        return this.d;
    }

    public final net.daum.android.cafe.v5.domain.usecase.upload.keditor.i progressInfo() {
        int v = this.d.get();
        int v1 = this.calculateTotalPercentage();
        return new net.daum.android.cafe.v5.domain.usecase.upload.keditor.i(v, this.a.size(), v1);
    }

    public final Object updateComplete(Success fileUploadStatusModel$Success0, d d0) {
        Success fileUploadStatusModel$Success3;
        net.daum.android.cafe.v5.domain.usecase.upload.keditor.MultiUploadProgressInfo.updateComplete.1 multiUploadProgressInfo$updateComplete$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.usecase.upload.keditor.MultiUploadProgressInfo.updateComplete.1) {
            multiUploadProgressInfo$updateComplete$10 = (net.daum.android.cafe.v5.domain.usecase.upload.keditor.MultiUploadProgressInfo.updateComplete.1)d0;
            int v = multiUploadProgressInfo$updateComplete$10.label;
            if((v & 0x80000000) == 0) {
                multiUploadProgressInfo$updateComplete$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        MultiUploadProgressInfo.this = multiUploadProgressInfo0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return MultiUploadProgressInfo.this.updateComplete(null, this);
                    }
                };
            }
            else {
                multiUploadProgressInfo$updateComplete$10.label = v ^ 0x80000000;
            }
        }
        else {
            multiUploadProgressInfo$updateComplete$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    MultiUploadProgressInfo.this = multiUploadProgressInfo0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return MultiUploadProgressInfo.this.updateComplete(null, this);
                }
            };
        }
        Object object0 = multiUploadProgressInfo$updateComplete$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        List list0 = this.a;
        switch(multiUploadProgressInfo$updateComplete$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                ((Uploadable)list0.get(fileUploadStatusModel$Success0.getUploadItemIndex())).uploadSucceed(fileUploadStatusModel$Success0.getSrc());
                int v1 = fileUploadStatusModel$Success0.getUploadItemIndex();
                ((Progress)this.e.get(v1)).setCompleted();
                this.d.incrementAndGet();
                net.daum.android.cafe.v5.domain.usecase.upload.keditor.i i0 = this.progressInfo();
                multiUploadProgressInfo$updateComplete$10.L$0 = fileUploadStatusModel$Success0;
                multiUploadProgressInfo$updateComplete$10.L$1 = null;
                multiUploadProgressInfo$updateComplete$10.label = 1;
                if(this.c.emit(i0, multiUploadProgressInfo$updateComplete$10) == object1) {
                    return object1;
                }
                goto label_33;
            }
            case 1: {
                Uploadable uploadable1 = (Uploadable)multiUploadProgressInfo$updateComplete$10.L$1;
                Success fileUploadStatusModel$Success2 = (Success)multiUploadProgressInfo$updateComplete$10.L$0;
                r.throwOnFailure(object0);
                fileUploadStatusModel$Success0 = fileUploadStatusModel$Success2;
            label_33:
                multiUploadProgressInfo$updateComplete$10.L$0 = fileUploadStatusModel$Success0;
                multiUploadProgressInfo$updateComplete$10.L$1 = null;
                multiUploadProgressInfo$updateComplete$10.label = 2;
                if(this.emitSingleItemUploaded(fileUploadStatusModel$Success0, multiUploadProgressInfo$updateComplete$10) == object1) {
                    return object1;
                }
                fileUploadStatusModel$Success3 = fileUploadStatusModel$Success0;
                break;
            }
            case 2: {
                Uploadable uploadable2 = (Uploadable)multiUploadProgressInfo$updateComplete$10.L$1;
                fileUploadStatusModel$Success3 = (Success)multiUploadProgressInfo$updateComplete$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 3: {
                Uploadable uploadable0 = (Uploadable)multiUploadProgressInfo$updateComplete$10.L$1;
                Success fileUploadStatusModel$Success1 = (Success)multiUploadProgressInfo$updateComplete$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(fileUploadStatusModel$Success3 instanceof Video) {
            Uploadable uploadable3 = (Uploadable)list0.get(((Video)fileUploadStatusModel$Success3).getUploadItemIndex());
            VideoInfoResultModel videoInfoResultModel0 = (VideoInfoResultModel)((Video)fileUploadStatusModel$Success3).getUploadInfo().getData();
            VideoItem videoItem0 = uploadable3 instanceof VideoItem ? ((VideoItem)uploadable3) : null;
            if(videoItem0 != null) {
                videoItem0.setThumbnail(videoInfoResultModel0.getRepresentThumbnail());
                videoItem0.setWidth(videoInfoResultModel0.getWidth());
                videoItem0.setHeight(videoInfoResultModel0.getHeight());
                videoItem0.updateHostInfo("kakaotv");
            }
        }
        multiUploadProgressInfo$updateComplete$10.L$0 = null;
        multiUploadProgressInfo$updateComplete$10.L$1 = null;
        multiUploadProgressInfo$updateComplete$10.label = 3;
        return this.a(multiUploadProgressInfo$updateComplete$10) == object1 ? object1 : L.INSTANCE;
    }

    public final Object updateProgress(Progress fileUploadStatusModel$Progress0, d d0) {
        this.e.set(fileUploadStatusModel$Progress0.getUploadItemIndex(), fileUploadStatusModel$Progress0);
        net.daum.android.cafe.v5.domain.usecase.upload.keditor.i i0 = this.progressInfo();
        Object object0 = this.c.emit(i0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

