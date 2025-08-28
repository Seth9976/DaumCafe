package com.google.firebase.sessions.settings;

import O7.d;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

@d(c = "com.google.firebase.sessions.settings.SettingsCache", f = "SettingsCache.kt", i = {}, l = {0x70}, m = "updateConfigValue", n = {}, s = {})
@Metadata(k = 3, mv = {1, 7, 1}, xi = 0x30)
final class SettingsCache.updateConfigValue.1 extends ContinuationImpl {
    int label;
    Object result;

    public SettingsCache.updateConfigValue.1(SettingsCache settingsCache0, kotlin.coroutines.d d0) {
        SettingsCache.this = settingsCache0;
        super(d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        this.result = object0;
        this.label |= 0x80000000;
        return SettingsCache.access$updateConfigValue(SettingsCache.this, null, null, this);
    }
}

