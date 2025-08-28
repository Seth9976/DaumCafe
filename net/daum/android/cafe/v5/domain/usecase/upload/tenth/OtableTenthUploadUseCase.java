package net.daum.android.cafe.v5.domain.usecase.upload.tenth;

import Dc.k;
import U7.p;
import java.io.File;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.daum.android.cafe.extension.t;
import net.daum.android.cafe.v5.data.repository.N;
import net.daum.android.cafe.v5.domain.base.BaseUseCase;
import net.daum.android.cafe.v5.domain.model.OcafeUploadUrlInfoModel;
import net.daum.android.cafe.v5.domain.model.OcafeUploadUrlTypeModel.TableAttach;
import net.daum.android.cafe.v5.domain.model.OcafeUploadUrlTypeModel.TableProfile;
import net.daum.android.cafe.v5.domain.model.OcafeUploadUrlTypeModel.UserProfile;
import net.daum.android.cafe.v5.domain.model.OcafeUploadUrlTypeModel;
import net.daum.android.cafe.v5.domain.model.UploadInfoModel;
import okhttp3.B0;
import okhttp3.o0;

public final class OtableTenthUploadUseCase extends BaseUseCase {
    public static final int $stable = 8;
    public final k a;

    public OtableTenthUploadUseCase(k k0) {
        A.checkNotNullParameter(k0, "repository");
        super();
        this.a = k0;
    }

    public final k getRepository() {
        return this.a;
    }

    public final h invoke(UploadInfoModel uploadInfoModel0, OcafeUploadUrlTypeModel ocafeUploadUrlTypeModel0) {
        A.checkNotNullParameter(uploadInfoModel0, "uploadFile");
        A.checkNotNullParameter(ocafeUploadUrlTypeModel0, "uploadUrlType");
        k k0 = this.a;
        if(ocafeUploadUrlTypeModel0 instanceof TableAttach) {
            return BaseUseCase.toAsyncState$default(this, j.flatMapConcat(((N)k0).getUploadUrlForTableAttach(((TableAttach)ocafeUploadUrlTypeModel0).getTableId()), new p(uploadInfoModel0, null) {
                final UploadInfoModel $uploadFile;
                Object L$0;
                int label;

                {
                    OtableTenthUploadUseCase.this = otableTenthUploadUseCase0;
                    this.$uploadFile = uploadInfoModel0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new net.daum.android.cafe.v5.domain.usecase.upload.tenth.OtableTenthUploadUseCase.invoke.1(OtableTenthUploadUseCase.this, this.$uploadFile, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((OcafeUploadUrlInfoModel)object0), ((d)object1));
                }

                public final Object invoke(OcafeUploadUrlInfoModel ocafeUploadUrlInfoModel0, d d0) {
                    return ((net.daum.android.cafe.v5.domain.usecase.upload.tenth.OtableTenthUploadUseCase.invoke.1)this.create(ocafeUploadUrlInfoModel0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    OcafeUploadUrlInfoModel ocafeUploadUrlInfoModel0 = (OcafeUploadUrlInfoModel)this.L$0;
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    k k0 = OtableTenthUploadUseCase.this.getRepository();
                    String s = ocafeUploadUrlInfoModel0.getUrl();
                    String s1 = this.$uploadFile.getUploadTypeString();
                    return ((N)k0).uploadFile(s, B0.Companion.create(s1, o0.FORM), null, t.createMultipartBody$default(new File(this.$uploadFile.getFilePath()), null, 1, null));
                }
            }), false, 1, null);
        }
        if(A.areEqual(ocafeUploadUrlTypeModel0, TableProfile.INSTANCE)) {
            return BaseUseCase.toAsyncState$default(this, j.flatMapConcat(((N)k0).getUploadUrlForTableProfile(), new p(uploadInfoModel0, null) {
                final UploadInfoModel $uploadFile;
                Object L$0;
                int label;

                {
                    OtableTenthUploadUseCase.this = otableTenthUploadUseCase0;
                    this.$uploadFile = uploadInfoModel0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    d d1 = new net.daum.android.cafe.v5.domain.usecase.upload.tenth.OtableTenthUploadUseCase.invoke.1(OtableTenthUploadUseCase.this, this.$uploadFile, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((OcafeUploadUrlInfoModel)object0), ((d)object1));
                }

                public final Object invoke(OcafeUploadUrlInfoModel ocafeUploadUrlInfoModel0, d d0) {
                    return ((net.daum.android.cafe.v5.domain.usecase.upload.tenth.OtableTenthUploadUseCase.invoke.1)this.create(ocafeUploadUrlInfoModel0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    OcafeUploadUrlInfoModel ocafeUploadUrlInfoModel0 = (OcafeUploadUrlInfoModel)this.L$0;
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    k k0 = OtableTenthUploadUseCase.this.getRepository();
                    String s = ocafeUploadUrlInfoModel0.getUrl();
                    String s1 = this.$uploadFile.getUploadTypeString();
                    return ((N)k0).uploadFile(s, B0.Companion.create(s1, o0.FORM), null, t.createMultipartBody$default(new File(this.$uploadFile.getFilePath()), null, 1, null));
                }
            }), false, 1, null);
        }
        if(!A.areEqual(ocafeUploadUrlTypeModel0, UserProfile.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        return BaseUseCase.toAsyncState$default(this, j.flatMapConcat(((N)k0).getUploadUrlForUserProfile(), new p(uploadInfoModel0, null) {
            final UploadInfoModel $uploadFile;
            Object L$0;
            int label;

            {
                OtableTenthUploadUseCase.this = otableTenthUploadUseCase0;
                this.$uploadFile = uploadInfoModel0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.domain.usecase.upload.tenth.OtableTenthUploadUseCase.invoke.1(OtableTenthUploadUseCase.this, this.$uploadFile, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((OcafeUploadUrlInfoModel)object0), ((d)object1));
            }

            public final Object invoke(OcafeUploadUrlInfoModel ocafeUploadUrlInfoModel0, d d0) {
                return ((net.daum.android.cafe.v5.domain.usecase.upload.tenth.OtableTenthUploadUseCase.invoke.1)this.create(ocafeUploadUrlInfoModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                OcafeUploadUrlInfoModel ocafeUploadUrlInfoModel0 = (OcafeUploadUrlInfoModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                k k0 = OtableTenthUploadUseCase.this.getRepository();
                String s = ocafeUploadUrlInfoModel0.getUrl();
                String s1 = this.$uploadFile.getUploadTypeString();
                return ((N)k0).uploadFile(s, B0.Companion.create(s1, o0.FORM), null, t.createMultipartBody$default(new File(this.$uploadFile.getFilePath()), null, 1, null));
            }
        }), false, 1, null);
    }
}

