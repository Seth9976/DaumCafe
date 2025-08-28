package net.daum.android.cafe.v5.domain.usecase.upload;

import Dc.m;
import U7.l;
import U7.p;
import U7.q;
import java.io.File;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.channels.B;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.extension.t;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel.Error;
import net.daum.android.cafe.v5.domain.model.FileUploadStatusModel;
import net.daum.android.cafe.v5.domain.model.OcafeVideoUploadUrlInfoModel;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel.Video;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel;
import okhttp3.B0;
import okhttp3.H0;
import okhttp3.n0;
import okhttp3.o0;

public interface UploadFileFlows {
    public static final a Companion = null;
    public static final int ENCODE_CHECK_COUNT = 60;
    public static final long ENCODE_CHECK_INTERVAL_MILLI = 1000L;

    static {
        UploadFileFlows.Companion = a.a;
    }

    static h access$asFileTenth2UploadResult$jd(UploadFileFlows uploadFileFlows0, h h0, UploadInfoModel uploadInfoModel0) {
        return uploadFileFlows0.super.asFileTenth2UploadResult(h0, uploadInfoModel0);
    }

    static h access$asFileUploadResult$jd(UploadFileFlows uploadFileFlows0, h h0, Video uploadInfoModel$Video0) {
        return uploadFileFlows0.super.asFileUploadResult(h0, uploadInfoModel$Video0);
    }

    static h access$onErrorReturn$jd(UploadFileFlows uploadFileFlows0, h h0, UploadInfoModel uploadInfoModel0) {
        return uploadFileFlows0.super.onErrorReturn(h0, uploadInfoModel0);
    }

    static Object access$sendResult$jd(UploadFileFlows uploadFileFlows0, h h0, y y0, d d0) {
        return uploadFileFlows0.super.sendResult(h0, y0, d0);
    }

    static h access$uploadAndRequestEncoding$jd(UploadFileFlows uploadFileFlows0, h h0, m m0, Video uploadInfoModel$Video0, l l0) {
        return uploadFileFlows0.super.uploadAndRequestEncoding(h0, m0, uploadInfoModel$Video0, l0);
    }

    static h access$uploadImage$jd(UploadFileFlows uploadFileFlows0, h h0, Dc.l l0, UploadInfoModel uploadInfoModel0, l l1) {
        return uploadFileFlows0.super.uploadImage(h0, l0, uploadInfoModel0, l1);
    }

    default h asFileTenth2UploadResult(h h0, UploadInfoModel uploadInfoModel0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(uploadInfoModel0, "uploadFile");
        return new b(h0, uploadInfoModel0);
    }

    default h asFileUploadResult(h h0, Video uploadInfoModel$Video0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(uploadInfoModel$Video0, "uploadVideo");
        return new c(h0, uploadInfoModel$Video0);
    }

    default h onErrorReturn(h h0, UploadInfoModel uploadInfoModel0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(uploadInfoModel0, "uploadVideo");
        return j.catch(h0, new q(null) {
            final UploadInfoModel $uploadVideo;
            private Object L$0;
            int label;

            {
                this.$uploadVideo = uploadInfoModel0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((i)object0), ((Throwable)object1), ((d)object2));
            }

            public final Object invoke(i i0, Throwable throwable0, d d0) {
                net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.onErrorReturn.1 uploadFileFlows$onErrorReturn$10 = new net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.onErrorReturn.1(this.$uploadVideo, d0);
                uploadFileFlows$onErrorReturn$10.L$0 = i0;
                return uploadFileFlows$onErrorReturn$10.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                i i0 = (i)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        Error fileUploadStatusModel$Error0 = new Error(this.$uploadVideo.getItemIndex(), this.$uploadVideo, null, 4, null);
                        this.L$0 = null;
                        this.label = 1;
                        return i0.emit(fileUploadStatusModel$Error0, this) == object1 ? object1 : L.INSTANCE;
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

    default Object sendResult(h h0, y y0, d d0) {
        return UploadFileFlows.sendResult$suspendImpl(this, h0, y0, d0);
    }

    static Object sendResult$suspendImpl(UploadFileFlows uploadFileFlows0, h h0, y y0, d d0) {
        net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.sendResult.1 uploadFileFlows$sendResult$10;
        if(d0 instanceof net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.sendResult.1) {
            uploadFileFlows$sendResult$10 = (net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.sendResult.1)d0;
            int v = uploadFileFlows$sendResult$10.label;
            if((v & 0x80000000) == 0) {
                uploadFileFlows$sendResult$10 = new ContinuationImpl(uploadFileFlows0, d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        UploadFileFlows.this = uploadFileFlows0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return UploadFileFlows.sendResult$suspendImpl(UploadFileFlows.this, null, null, this);
                    }
                };
            }
            else {
                uploadFileFlows$sendResult$10.label = v ^ 0x80000000;
            }
        }
        else {
            uploadFileFlows$sendResult$10 = new ContinuationImpl(uploadFileFlows0, d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    UploadFileFlows.this = uploadFileFlows0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return UploadFileFlows.sendResult$suspendImpl(UploadFileFlows.this, null, null, this);
                }
            };
        }
        Object object0 = uploadFileFlows$sendResult$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(uploadFileFlows$sendResult$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                uploadFileFlows$sendResult$10.L$0 = null;
                uploadFileFlows$sendResult$10.L$1 = null;
                uploadFileFlows$sendResult$10.L$2 = y0;
                uploadFileFlows$sendResult$10.label = 1;
                object0 = j.firstOrNull(h0, uploadFileFlows$sendResult$10);
                if(object0 == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                y0 = (y)uploadFileFlows$sendResult$10.L$2;
                h h1 = (h)uploadFileFlows$sendResult$10.L$1;
                UploadFileFlows uploadFileFlows1 = (UploadFileFlows)uploadFileFlows$sendResult$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        if(((FileUploadStatusModel)object0) != null) {
            y0.trySend-JP2dKIU(((FileUploadStatusModel)object0));
            return O7.a.boxBoolean(B.close$default(y0, null, 1, null));
        }
        return null;
    }

    default h uploadAndRequestEncoding(h h0, m m0, Video uploadInfoModel$Video0, l l0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(m0, "repository");
        A.checkNotNullParameter(uploadInfoModel$Video0, "uploadVideo");
        return j.flatMapConcat(h0, new p(uploadInfoModel$Video0, l0, null) {
            final l $onProgressChanged;
            final m $repository;
            final Video $uploadVideo;
            Object L$0;
            int label;

            {
                this.$repository = m0;
                this.$uploadVideo = uploadInfoModel$Video0;
                this.$onProgressChanged = l0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.uploadAndRequestEncoding.1(this.$repository, this.$uploadVideo, this.$onProgressChanged, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OcafeVideoUploadUrlInfoModel)object0), ((d)object1));
            }

            public final Object invoke(OcafeVideoUploadUrlInfoModel ocafeVideoUploadUrlInfoModel0, d d0) {
                return ((net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.uploadAndRequestEncoding.1)this.create(ocafeVideoUploadUrlInfoModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OcafeVideoUploadUrlInfoModel ocafeVideoUploadUrlInfoModel0 = (OcafeVideoUploadUrlInfoModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                String s = ocafeVideoUploadUrlInfoModel0.getSrcUrl();
                String s1 = this.$uploadVideo.getUploadTypeString();
                B0 b00 = B0.Companion.create(s1, o0.FORM);
                n0 n00 = t.createMultipartBody(new File(this.$uploadVideo.getFilePath()), this.$onProgressChanged);
                return j.flatMapConcat(this.$repository.uploadVideo(s, b00, n00), new p(ocafeVideoUploadUrlInfoModel0, null) {
                    final m $repository;
                    final OcafeVideoUploadUrlInfoModel $uploadInfo;
                    int label;

                    {
                        this.$repository = m0;
                        this.$uploadInfo = ocafeVideoUploadUrlInfoModel0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.uploadAndRequestEncoding.1.1(this.$repository, this.$uploadInfo, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((H0)object0), ((d)object1));
                    }

                    public final Object invoke(H0 h00, d d0) {
                        return ((net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.uploadAndRequestEncoding.1.1)this.create(h00, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        String s = this.$uploadInfo.getVid();
                        return new net.daum.android.cafe.v5.domain.usecase.upload.d(this.$repository.requestVideoEncode(s), this.$uploadInfo);
                    }
                });
            }
        });
    }

    static h uploadAndRequestEncoding$default(UploadFileFlows uploadFileFlows0, h h0, m m0, Video uploadInfoModel$Video0, l l0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: uploadAndRequestEncoding");
        }
        if((v & 4) != 0) {
            l0 = null;
        }
        return uploadFileFlows0.uploadAndRequestEncoding(h0, m0, uploadInfoModel$Video0, l0);
    }

    default h uploadImage(h h0, Dc.l l0, UploadInfoModel uploadInfoModel0, l l1) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(l0, "repository");
        A.checkNotNullParameter(uploadInfoModel0, "uploadFile");
        A.checkNotNullParameter(l1, "onProgressChanged");
        return j.flatMapConcat(h0, new p(uploadInfoModel0, l1, null) {
            final l $onProgressChanged;
            final Dc.l $repository;
            final UploadInfoModel $uploadFile;
            Object L$0;
            int label;

            {
                this.$repository = l0;
                this.$uploadFile = uploadInfoModel0;
                this.$onProgressChanged = l1;
                super(2, d0);
            }

            public static L a(int v, l l0) {
                return net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.uploadImage.1.invokeSuspend$lambda$0(l0, v);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.uploadImage.1(this.$repository, this.$uploadFile, this.$onProgressChanged, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((String)object0), ((d)object1));
            }

            public final Object invoke(String s, d d0) {
                return ((net.daum.android.cafe.v5.domain.usecase.upload.UploadFileFlows.uploadImage.1)this.create(s, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                String s = (String)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                String s1 = this.$uploadFile.getUploadTypeString();
                B0 b00 = B0.Companion.create(s1, o0.FORM);
                n0 n00 = t.createMultipartBody(new File(this.$uploadFile.getFilePath()), new e(this.$onProgressChanged));
                return this.$repository.uploadFile(s, b00, null, n00);
            }

            private static final L invokeSuspend$lambda$0(l l0, int v) {
                l0.invoke(v);
                return L.INSTANCE;
            }
        });
    }
}

