package com.google.firebase.sessions;

import A5.i;
import F5.a;
import F5.b;
import G5.c;
import G5.d;
import G5.p;
import G5.x;
import android.content.Context;
import androidx.annotation.Keep;
import c3.h;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.sessions.settings.SessionsSettings;
import d6.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.L;

@Keep
@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0001\u0018\u0000 \n2\u00020\u0001:\u0001\u000BB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\b\u001A0\u0012,\u0012*\u0012\u000E\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000E\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "<init>", "()V", "", "LG5/c;", "", "kotlin.jvm.PlatformType", "getComponents", "()Ljava/util/List;", "Companion", "com/google/firebase/sessions/r", "com.google.firebase-firebase-sessions"}, k = 1, mv = {1, 7, 1}, xi = 0x30)
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {
    private static final r Companion = null;
    @Deprecated
    private static final String LIBRARY_NAME = "fire-sessions";
    @Deprecated
    private static final x backgroundDispatcher;
    @Deprecated
    private static final x blockingDispatcher;
    @Deprecated
    private static final x firebaseApp;
    @Deprecated
    private static final x firebaseInstallationsApi;
    @Deprecated
    private static final x sessionsSettings;
    @Deprecated
    private static final x transportFactory;

    static {
        FirebaseSessionsRegistrar.Companion = new r(null);
        FirebaseSessionsRegistrar.firebaseApp = x.unqualified(i.class);
        FirebaseSessionsRegistrar.firebaseInstallationsApi = x.unqualified(f.class);
        FirebaseSessionsRegistrar.backgroundDispatcher = x.qualified(a.class, L.class);
        FirebaseSessionsRegistrar.blockingDispatcher = x.qualified(b.class, L.class);
        FirebaseSessionsRegistrar.transportFactory = x.unqualified(h.class);
        FirebaseSessionsRegistrar.sessionsSettings = x.unqualified(SessionsSettings.class);
    }

    public FirebaseSessionsRegistrar() {
        super();
    }

    @Override  // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return h0.listOf(new c[]{c.builder(FirebaseSessions.class).name("fire-sessions").add(p.required(FirebaseSessionsRegistrar.firebaseApp)).add(p.required(FirebaseSessionsRegistrar.sessionsSettings)).add(p.required(FirebaseSessionsRegistrar.backgroundDispatcher)).factory(new q(0)).eagerInDefaultApp().build(), c.builder(SessionGenerator.class).name("session-generator").factory(new q(1)).build(), c.builder(F.class).name("session-publisher").add(p.required(FirebaseSessionsRegistrar.firebaseApp)).add(p.required(FirebaseSessionsRegistrar.firebaseInstallationsApi)).add(p.required(FirebaseSessionsRegistrar.sessionsSettings)).add(p.requiredProvider(FirebaseSessionsRegistrar.transportFactory)).add(p.required(FirebaseSessionsRegistrar.backgroundDispatcher)).factory(new q(2)).build(), c.builder(SessionsSettings.class).name("sessions-settings").add(p.required(FirebaseSessionsRegistrar.firebaseApp)).add(p.required(FirebaseSessionsRegistrar.blockingDispatcher)).add(p.required(FirebaseSessionsRegistrar.backgroundDispatcher)).add(p.required(FirebaseSessionsRegistrar.firebaseInstallationsApi)).factory(new q(3)).build(), c.builder(w.class).name("sessions-datastore").add(p.required(FirebaseSessionsRegistrar.firebaseApp)).add(p.required(FirebaseSessionsRegistrar.backgroundDispatcher)).factory(new q(4)).build(), c.builder(S.class).name("sessions-service-binder").add(p.required(FirebaseSessionsRegistrar.firebaseApp)).factory(new q(5)).build(), n6.h.create("fire-sessions", "1.2.1")});
    }

    private static final FirebaseSessions getComponents$lambda-0(d d0) {
        Object object0 = d0.get(FirebaseSessionsRegistrar.firebaseApp);
        A.checkNotNullExpressionValue(object0, "container[firebaseApp]");
        Object object1 = d0.get(FirebaseSessionsRegistrar.sessionsSettings);
        A.checkNotNullExpressionValue(object1, "container[sessionsSettings]");
        Object object2 = d0.get(FirebaseSessionsRegistrar.backgroundDispatcher);
        A.checkNotNullExpressionValue(object2, "container[backgroundDispatcher]");
        return new FirebaseSessions(((i)object0), ((SessionsSettings)object1), ((m)object2));
    }

    private static final SessionGenerator getComponents$lambda-1(d d0) {
        return new SessionGenerator(X.INSTANCE, null, 2, null);
    }

    private static final F getComponents$lambda-2(d d0) {
        Object object0 = d0.get(FirebaseSessionsRegistrar.firebaseApp);
        A.checkNotNullExpressionValue(object0, "container[firebaseApp]");
        Object object1 = d0.get(FirebaseSessionsRegistrar.firebaseInstallationsApi);
        A.checkNotNullExpressionValue(object1, "container[firebaseInstallationsApi]");
        Object object2 = d0.get(FirebaseSessionsRegistrar.sessionsSettings);
        A.checkNotNullExpressionValue(object2, "container[sessionsSettings]");
        c6.c c0 = d0.getProvider(FirebaseSessionsRegistrar.transportFactory);
        A.checkNotNullExpressionValue(c0, "container.getProvider(transportFactory)");
        l l0 = new l(c0);
        Object object3 = d0.get(FirebaseSessionsRegistrar.backgroundDispatcher);
        A.checkNotNullExpressionValue(object3, "container[backgroundDispatcher]");
        return new SessionFirelogPublisherImpl(((i)object0), ((f)object1), ((SessionsSettings)object2), l0, ((m)object3));
    }

    private static final SessionsSettings getComponents$lambda-3(d d0) {
        Object object0 = d0.get(FirebaseSessionsRegistrar.firebaseApp);
        A.checkNotNullExpressionValue(object0, "container[firebaseApp]");
        Object object1 = d0.get(FirebaseSessionsRegistrar.blockingDispatcher);
        A.checkNotNullExpressionValue(object1, "container[blockingDispatcher]");
        Object object2 = d0.get(FirebaseSessionsRegistrar.backgroundDispatcher);
        A.checkNotNullExpressionValue(object2, "container[backgroundDispatcher]");
        Object object3 = d0.get(FirebaseSessionsRegistrar.firebaseInstallationsApi);
        A.checkNotNullExpressionValue(object3, "container[firebaseInstallationsApi]");
        return new SessionsSettings(((i)object0), ((m)object1), ((m)object2), ((f)object3));
    }

    private static final w getComponents$lambda-4(d d0) {
        Context context0 = ((i)d0.get(FirebaseSessionsRegistrar.firebaseApp)).getApplicationContext();
        A.checkNotNullExpressionValue(context0, "container[firebaseApp].applicationContext");
        Object object0 = d0.get(FirebaseSessionsRegistrar.backgroundDispatcher);
        A.checkNotNullExpressionValue(object0, "container[backgroundDispatcher]");
        return new SessionDatastoreImpl(context0, ((m)object0));
    }

    private static final S getComponents$lambda-5(d d0) {
        Object object0 = d0.get(FirebaseSessionsRegistrar.firebaseApp);
        A.checkNotNullExpressionValue(object0, "container[firebaseApp]");
        return new U(((i)object0));
    }
}

