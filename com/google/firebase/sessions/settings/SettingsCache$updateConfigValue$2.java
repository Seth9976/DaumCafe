package com.google.firebase.sessions.settings;

import O7.d;
import U7.p;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.c;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;

@d(c = "com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$2", f = "SettingsCache.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001A\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\u008A@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Landroidx/datastore/preferences/core/MutablePreferences;", "preferences", "Lkotlin/L;", "<anonymous>", "(Landroidx/datastore/preferences/core/MutablePreferences;)V"}, k = 3, mv = {1, 7, 1})
final class SettingsCache.updateConfigValue.2 extends SuspendLambda implements p {
    final c $key;
    final Object $value;
    Object L$0;
    int label;

    public SettingsCache.updateConfigValue.2(Object object0, c c0, SettingsCache settingsCache0, kotlin.coroutines.d d0) {
        this.$value = object0;
        this.$key = c0;
        SettingsCache.this = settingsCache0;
        super(2, d0);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
        kotlin.coroutines.d d1 = new SettingsCache.updateConfigValue.2(this.$value, this.$key, SettingsCache.this, d0);
        d1.L$0 = object0;
        return d1;
    }

    public final Object invoke(MutablePreferences mutablePreferences0, kotlin.coroutines.d d0) {
        return ((SettingsCache.updateConfigValue.2)this.create(mutablePreferences0, d0)).invokeSuspend(L.INSTANCE);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        return this.invoke(((MutablePreferences)object0), ((kotlin.coroutines.d)object1));
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        if(this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        }
        r.throwOnFailure(object0);
        MutablePreferences mutablePreferences0 = (MutablePreferences)this.L$0;
        Object object1 = this.$value;
        if(object1 == null) {
            mutablePreferences0.remove(this.$key);
        }
        else {
            mutablePreferences0.set(this.$key, object1);
        }
        SettingsCache.access$updateSessionConfigs(SettingsCache.this, mutablePreferences0);
        return L.INSTANCE;
    }
}

