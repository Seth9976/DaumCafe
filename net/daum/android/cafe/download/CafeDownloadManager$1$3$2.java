package net.daum.android.cafe.download;

import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.i;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.profile.view.G;
import net.daum.android.cafe.push.DownloadState;

public final class CafeDownloadManager.1.3.2 implements i {
    public final CafeDownloadManager b;

    public CafeDownloadManager.1.3.2(CafeDownloadManager cafeDownloadManager0) {
        super();
        this.b = cafeDownloadManager0;
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        return this.emit(((DownloadState)object0), d0);
    }

    public final Object emit(DownloadState downloadState0, d d0) {
        net.daum.android.cafe.download.CafeDownloadManager.1.3.2.emit.1 cafeDownloadManager$1$3$2$emit$10;
        if(d0 instanceof net.daum.android.cafe.download.CafeDownloadManager.1.3.2.emit.1) {
            cafeDownloadManager$1$3$2$emit$10 = (net.daum.android.cafe.download.CafeDownloadManager.1.3.2.emit.1)d0;
            int v = cafeDownloadManager$1$3$2$emit$10.label;
            if((v & 0x80000000) == 0) {
                cafeDownloadManager$1$3$2$emit$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        CafeDownloadManager.1.3.2.this = cafeDownloadManager$1$3$20;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return CafeDownloadManager.1.3.2.this.emit(null, this);
                    }
                };
            }
            else {
                cafeDownloadManager$1$3$2$emit$10.label = v ^ 0x80000000;
            }
        }
        else {
            cafeDownloadManager$1$3$2$emit$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    CafeDownloadManager.1.3.2.this = cafeDownloadManager$1$3$20;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return CafeDownloadManager.1.3.2.this.emit(null, this);
                }
            };
        }
        Object object0 = cafeDownloadManager$1$3$2$emit$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        CafeDownloadManager cafeDownloadManager0 = this.b;
        switch(cafeDownloadManager$1$3$2$emit$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                switch(b.$EnumSwitchMapping$0[downloadState0.ordinal()]) {
                    case 1: {
                        m m3 = CafeDownloadManager.access$getFileDownloadListener$p(cafeDownloadManager0);
                        if(m3 != null) {
                            m3.onAddedQueue();
                            return L.INSTANCE;
                        }
                        return L.INSTANCE;
                    }
                    case 2: {
                        m m4 = CafeDownloadManager.access$getFileDownloadListener$p(cafeDownloadManager0);
                        if(m4 != null) {
                            m4.onStartProgress();
                            return L.INSTANCE;
                        }
                        return L.INSTANCE;
                    }
                    case 3: {
                        m m0 = CafeDownloadManager.access$getFileDownloadListener$p(cafeDownloadManager0);
                        if(m0 != null) {
                            m0.onSuccess();
                        }
                        cafeDownloadManager$1$3$2$emit$10.L$0 = null;
                        cafeDownloadManager$1$3$2$emit$10.label = 1;
                        return ((StateFlowImpl)CafeDownloadManager.access$getDownloadStateFlow$p(cafeDownloadManager0)).emit(DownloadState.Clear, cafeDownloadManager$1$3$2$emit$10) == object1 ? object1 : L.INSTANCE;
                    }
                    case 4: {
                        m m1 = CafeDownloadManager.access$getFileDownloadListener$p(cafeDownloadManager0);
                        if(m1 != null) {
                            m1.onFailure();
                        }
                        new xd.m(CafeDownloadManager.access$getActivity$p(cafeDownloadManager0), 0, 2, null).setTitle(Z0.ImageViewerActivity_multi_download_fail_title).setMessage(Z0.ImageViewerActivity_multi_download_fail_message).setPositiveButton(Z0.confirmation, new G(15)).setCancelable(true).show();
                        cafeDownloadManager$1$3$2$emit$10.L$0 = null;
                        cafeDownloadManager$1$3$2$emit$10.label = 2;
                        return ((StateFlowImpl)CafeDownloadManager.access$getDownloadStateFlow$p(cafeDownloadManager0)).emit(DownloadState.Clear, cafeDownloadManager$1$3$2$emit$10) == object1 ? object1 : L.INSTANCE;
                    }
                    case 5: {
                        m m2 = CafeDownloadManager.access$getFileDownloadListener$p(cafeDownloadManager0);
                        if(m2 != null) {
                            m2.onFailure();
                        }
                        new xd.m(CafeDownloadManager.access$getActivity$p(cafeDownloadManager0), 0, 2, null).setTitle(Z0.ImageViewerActivity_multi_download_fail_no_space_error_title).setPositiveButton(Z0.confirmation, new G(16)).setCancelable(true).show();
                        cafeDownloadManager$1$3$2$emit$10.L$0 = null;
                        cafeDownloadManager$1$3$2$emit$10.label = 3;
                        return ((StateFlowImpl)CafeDownloadManager.access$getDownloadStateFlow$p(cafeDownloadManager0)).emit(DownloadState.Clear, cafeDownloadManager$1$3$2$emit$10) == object1 ? object1 : L.INSTANCE;
                    }
                    case 6: {
                        break;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                cafeDownloadManager$1$3$2$emit$10.L$0 = null;
                cafeDownloadManager$1$3$2$emit$10.label = 4;
                if(((StateFlowImpl)CafeDownloadManager.access$getProgressFlow$p(cafeDownloadManager0)).emit(O7.a.boxInt(0), cafeDownloadManager$1$3$2$emit$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                DownloadState downloadState4 = (DownloadState)cafeDownloadManager$1$3$2$emit$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            case 2: {
                DownloadState downloadState3 = (DownloadState)cafeDownloadManager$1$3$2$emit$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            case 3: {
                DownloadState downloadState2 = (DownloadState)cafeDownloadManager$1$3$2$emit$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            case 4: {
                downloadState0 = (DownloadState)cafeDownloadManager$1$3$2$emit$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 5: {
                DownloadState downloadState1 = (DownloadState)cafeDownloadManager$1$3$2$emit$10.L$0;
                r.throwOnFailure(object0);
                return L.INSTANCE;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        cafeDownloadManager$1$3$2$emit$10.L$0 = null;
        cafeDownloadManager$1$3$2$emit$10.label = 5;
        return ((StateFlowImpl)CafeDownloadManager.access$getProgressIndexFlow$p(cafeDownloadManager0)).emit(O7.a.boxInt(0), cafeDownloadManager$1$3$2$emit$10) == object1 ? object1 : L.INSTANCE;
    }
}

