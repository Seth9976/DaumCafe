package net.daum.android.cafe.activity.setting.keyword;

import U7.l;
import kotlin.L;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.setting.keyword.state.LoadingState;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.model.RequestResult;

public final class i implements l {
    public final int b;
    public final KeywordNotiSettingViewModel c;

    public i(KeywordNotiSettingViewModel keywordNotiSettingViewModel0, int v) {
        this.b = v;
        this.c = keywordNotiSettingViewModel0;
        super();
    }

    @Override  // U7.l
    public final Object invoke(Object object0) {
        switch(this.b) {
            case 0: {
                A.checkNotNullParameter(((RequestResult)object0), "it");
                this.c.h.call();
                this.c.f.setValue(LoadingState.IDLE);
                return L.INSTANCE;
            }
            case 1: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                this.c.a(ExceptionCode.KEYWORD_LOAD_ERROR);
                return L.INSTANCE;
            }
            case 2: {
                A.checkNotNullParameter(((RequestResult)object0), "it");
                this.c.getKeywordList();
                return L.INSTANCE;
            }
            case 3: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                KeywordNotiSettingViewModel keywordNotiSettingViewModel0 = this.c;
                if(((Throwable)object0) instanceof NestedCafeException) {
                    ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Exception)(((Throwable)object0))));
                    A.checkNotNullExpressionValue(exceptionCode0, "getExceptionCode(...)");
                    keywordNotiSettingViewModel0.a(exceptionCode0);
                    return L.INSTANCE;
                }
                keywordNotiSettingViewModel0.a(ExceptionCode.KEYWORD_ADD_ERROR);
                return L.INSTANCE;
            }
            default: {
                A.checkNotNullParameter(((Throwable)object0), "it");
                this.c.a(ExceptionCode.KEYWORD_LOAD_ERROR);
                return L.INSTANCE;
            }
        }
    }
}

