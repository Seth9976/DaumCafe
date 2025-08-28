package net.daum.android.cafe.activity.setting.keyword;

import U7.l;
import ac.d;
import androidx.lifecycle.D0;
import androidx.lifecycle.X;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.setting.keyword.state.LoadingState;
import net.daum.android.cafe.activity.setting.keyword.state.NotificationState;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.model.Keyword;
import net.daum.android.cafe.model.Keywords;
import net.daum.android.cafe.repository.e;

public final class KeywordNotiSettingViewModel extends D0 {
    public static final int $stable = 8;
    public final e e;
    public final d f;
    public final X g;
    public final d h;
    public final d i;
    public final d j;

    public KeywordNotiSettingViewModel() {
        super();
        this.e = new e();
        this.f = new d();
        this.g = new X();
        this.h = new d();
        this.i = new d();
        this.j = new d();
    }

    public final void a(ExceptionCode exceptionCode0) {
        this.i.setValue(exceptionCode0);
        this.f.setValue(LoadingState.IDLE);
    }

    public static final void access$handleErrorEvent(KeywordNotiSettingViewModel keywordNotiSettingViewModel0, Throwable throwable0) {
        keywordNotiSettingViewModel0.getClass();
        ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(throwable0);
        A.checkNotNullExpressionValue(exceptionCode0, "getExceptionCode(...)");
        keywordNotiSettingViewModel0.a(exceptionCode0);
    }

    public static final void access$handleKeywordList(KeywordNotiSettingViewModel keywordNotiSettingViewModel0, Keywords keywords0) {
        keywordNotiSettingViewModel0.g.setValue(keywords0);
        keywordNotiSettingViewModel0.f.setValue(LoadingState.IDLE);
    }

    public final void deleteKeyword(String s, String s1, String s2) {
        A.checkNotNullParameter(s, "grpId");
        A.checkNotNullParameter(s1, "fldId");
        A.checkNotNullParameter(s2, "keyword");
        this.f.setValue(LoadingState.LOAD);
        i i0 = new i(this, 0);
        i i1 = new i(this, 1);
        this.e.delete(s, s1, s2, i0, i1);
    }

    public final d getErrorEvent() {
        return this.i;
    }

    public final d getKeywordDeletedEvent() {
        return this.h;
    }

    public final void getKeywordList() {
        d d0 = this.f;
        LoadingState loadingState0 = (LoadingState)d0.getValue();
        if(loadingState0 == null) {
            loadingState0 = LoadingState.IDLE;
        }
        if(loadingState0 == LoadingState.IDLE) {
            d0.setValue(LoadingState.LOAD);
        }
        net.daum.android.cafe.activity.setting.keyword.KeywordNotiSettingViewModel.getKeywordList.1 keywordNotiSettingViewModel$getKeywordList$10 = new l() {
            {
                super(1, object0, KeywordNotiSettingViewModel.class, "handleKeywordList", "handleKeywordList(Lnet/daum/android/cafe/model/Keywords;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Keywords)object0));
                return L.INSTANCE;
            }

            public final void invoke(Keywords keywords0) {
                A.checkNotNullParameter(keywords0, "p0");
                KeywordNotiSettingViewModel.access$handleKeywordList(((KeywordNotiSettingViewModel)this.receiver), keywords0);
            }
        };
        i i0 = new i(this, 4);
        this.e.getList(keywordNotiSettingViewModel$getKeywordList$10, i0);
    }

    public final X getKeywordsLiveData() {
        return this.g;
    }

    public final d getLoadingEvent() {
        return this.f;
    }

    public final d getToastEvent() {
        return this.j;
    }

    public final void insertKeyword(Keyword keyword0) {
        A.checkNotNullParameter(keyword0, "keyword");
        this.f.setValue(LoadingState.LOAD);
        String s = keyword0.getGrpid();
        A.checkNotNullExpressionValue(s, "getGrpid(...)");
        String s1 = keyword0.getFldid();
        A.checkNotNullExpressionValue(s1, "getFldid(...)");
        String s2 = keyword0.getKeyword();
        A.checkNotNullExpressionValue(s2, "getKeyword(...)");
        i i0 = new i(this, 2);
        i i1 = new i(this, 3);
        this.e.insert(s, s1, s2, i0, i1);
    }

    public final void updatePushSetting(int v, NotificationState notificationState0) {
        A.checkNotNullParameter(notificationState0, "state");
        this.f.setValue(LoadingState.LOAD);
        String s = notificationState0.toPushyn();
        j j0 = new j(0, this, notificationState0);
        net.daum.android.cafe.activity.setting.keyword.KeywordNotiSettingViewModel.updatePushSetting.2 keywordNotiSettingViewModel$updatePushSetting$20 = new l() {
            {
                super(1, object0, KeywordNotiSettingViewModel.class, "handleErrorEvent", "handleErrorEvent(Ljava/lang/Throwable;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                A.checkNotNullParameter(throwable0, "p0");
                KeywordNotiSettingViewModel.access$handleErrorEvent(((KeywordNotiSettingViewModel)this.receiver), throwable0);
            }
        };
        this.e.updatePushSetting(v, s, j0, keywordNotiSettingViewModel$updatePushSetting$20);
    }
}

