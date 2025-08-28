package com.kakao.keditor.plugin.attrs.item;

import com.kakao.keditor.plugin.attrs.LoadingStatus.Completed;
import com.kakao.keditor.plugin.attrs.LoadingStatus.Failed;
import com.kakao.keditor.plugin.attrs.LoadingStatus.OnLoading;
import com.kakao.keditor.plugin.attrs.LoadingStatus.Succeed;
import com.kakao.keditor.plugin.attrs.LoadingStatus;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000F\u0010\u0003\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000F\u0010\u0006\u001A\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000F\u0010\b\u001A\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u000F\u0010\t\u001A\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\u0007J\u000F\u0010\n\u001A\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u0007R\u001C\u0010\u0010\u001A\u00020\u000B8&@&X¦\u000E¢\u0006\f\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000F¨\u0006\u0011"}, d2 = {"Lcom/kakao/keditor/plugin/attrs/item/Loadable;", "", "", "isNowLoading", "()Z", "Lkotlin/L;", "startedLoading", "()V", "failedLoading", "succeedLoading", "completedLoading", "Lcom/kakao/keditor/plugin/attrs/LoadingStatus;", "getLoadingStatus", "()Lcom/kakao/keditor/plugin/attrs/LoadingStatus;", "setLoadingStatus", "(Lcom/kakao/keditor/plugin/attrs/LoadingStatus;)V", "loadingStatus", "keditor_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public interface Loadable {
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
    public static final class DefaultImpls {
        public static void completedLoading(Loadable loadable0) {
            loadable0.setLoadingStatus(new Completed());
        }

        public static void failedLoading(Loadable loadable0) {
            loadable0.setLoadingStatus(Failed.INSTANCE);
        }

        public static boolean isNowLoading(Loadable loadable0) {
            return !(loadable0.getLoadingStatus() instanceof Completed);
        }

        public static void startedLoading(Loadable loadable0) {
            loadable0.setLoadingStatus(OnLoading.INSTANCE);
        }

        public static void succeedLoading(Loadable loadable0) {
            loadable0.setLoadingStatus(Succeed.INSTANCE);
        }
    }

    void completedLoading();

    void failedLoading();

    LoadingStatus getLoadingStatus();

    boolean isNowLoading();

    void setLoadingStatus(LoadingStatus arg1);

    void startedLoading();

    void succeedLoading();
}

