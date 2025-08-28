package net.daum.android.cafe.util;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "net.daum.android.cafe.util.AppStateSender", f = "AppStateSender.kt", i = {}, l = {42}, m = "checkSentSettingLogToday", n = {}, s = {})
@Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
final class AppStateSender.checkSentSettingLogToday.1 extends ContinuationImpl {
    int label;
    Object result;

    public AppStateSender.checkSentSettingLogToday.1(AppStateSender appStateSender0, kotlin.coroutines.d d0) {
        AppStateSender.this = appStateSender0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return AppStateSender.access$checkSentSettingLogToday(AppStateSender.this, this);
    }
}

