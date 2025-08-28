package x1;

import android.adservices.measurement.DeletionRequest;
import android.adservices.measurement.MeasurementManager;
import android.adservices.measurement.WebSourceParams;
import android.adservices.measurement.WebSourceRegistrationRequest;
import android.adservices.measurement.WebTriggerParams;
import android.adservices.measurement.WebTriggerRegistrationRequest;
import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import java.util.ArrayList;
import kotlin.L;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.s;

public final class d extends f {
    public final MeasurementManager a;

    public d(MeasurementManager measurementManager0) {
        A.checkNotNullParameter(measurementManager0, "mMeasurementManager");
        super();
        this.a = measurementManager0;
    }

    public d(Context context0) {
        A.checkNotNullParameter(context0, "context");
        Object object0 = context0.getSystemService(MeasurementManager.class);
        A.checkNotNullExpressionValue(object0, "context.getSystemService…:class.java\n            )");
        this(((MeasurementManager)object0));
    }

    public static final DeletionRequest access$convertDeletionRequest(d d0, b b0) {
        d0.getClass();
        DeletionRequest deletionRequest0 = c.a().setDeletionMode(b0.getDeletionMode()).setMatchBehavior(b0.getMatchBehavior()).setStart(b0.getStart()).setEnd(b0.getEnd()).setDomainUris(b0.getDomainUris()).setOriginUris(b0.getOriginUris()).build();
        A.checkNotNullExpressionValue(deletionRequest0, "Builder()\n              …\n                .build()");
        return deletionRequest0;
    }

    public static final WebSourceRegistrationRequest access$convertWebSourceRequest(d d0, h h0) {
        d0.getClass();
        c.n();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: h0.getWebSourceParams()) {
            c.i();
            WebSourceParams webSourceParams0 = c.f(((g)object0).getRegistrationUri()).setDebugKeyAllowed(((g)object0).getDebugKeyAllowed()).build();
            A.checkNotNullExpressionValue(webSourceParams0, "Builder(param.registrati…                 .build()");
            arrayList0.add(webSourceParams0);
        }
        WebSourceRegistrationRequest webSourceRegistrationRequest0 = c.g(arrayList0, h0.getTopOriginUri()).setWebDestination(h0.getWebDestination()).setAppDestination(h0.getAppDestination()).setInputEvent(h0.getInputEvent()).setVerifiedDestination(h0.getVerifiedDestination()).build();
        A.checkNotNullExpressionValue(webSourceRegistrationRequest0, "Builder(\n               …\n                .build()");
        return webSourceRegistrationRequest0;
    }

    public static final WebTriggerRegistrationRequest access$convertWebTriggerRequest(d d0, j j0) {
        d0.getClass();
        c.o();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: j0.getWebTriggerParams()) {
            v1.b.v();
            WebTriggerParams webTriggerParams0 = v1.b.r(((i)object0).getRegistrationUri()).setDebugKeyAllowed(((i)object0).getDebugKeyAllowed()).build();
            A.checkNotNullExpressionValue(webTriggerParams0, "Builder(param.registrati…                 .build()");
            arrayList0.add(webTriggerParams0);
        }
        WebTriggerRegistrationRequest webTriggerRegistrationRequest0 = c.h(arrayList0, j0.getDestination()).build();
        A.checkNotNullExpressionValue(webTriggerRegistrationRequest0, "Builder(\n               …\n                .build()");
        return webTriggerRegistrationRequest0;
    }

    @Override  // x1.f
    public Object deleteRegistrations(b b0, kotlin.coroutines.d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        this.a.deleteRegistrations(d.access$convertDeletionRequest(this, b0), new androidx.privacysandbox.ads.adservices.adid.b(0), androidx.core.os.s.asOutcomeReceiver(s0));
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // x1.f
    public Object getMeasurementApiStatus(kotlin.coroutines.d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        this.a.getMeasurementApiStatus(new androidx.privacysandbox.ads.adservices.adid.b(0), androidx.core.os.s.asOutcomeReceiver(s0));
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    @Override  // x1.f
    public Object registerSource(Uri uri0, InputEvent inputEvent0, kotlin.coroutines.d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        this.a.registerSource(uri0, inputEvent0, new androidx.privacysandbox.ads.adservices.adid.b(0), androidx.core.os.s.asOutcomeReceiver(s0));
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // x1.f
    public Object registerTrigger(Uri uri0, kotlin.coroutines.d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        this.a.registerTrigger(uri0, new androidx.privacysandbox.ads.adservices.adid.b(0), androidx.core.os.s.asOutcomeReceiver(s0));
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // x1.f
    public Object registerWebSource(h h0, kotlin.coroutines.d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        this.a.registerWebSource(d.access$convertWebSourceRequest(this, h0), new androidx.privacysandbox.ads.adservices.adid.b(0), androidx.core.os.s.asOutcomeReceiver(s0));
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // x1.f
    public Object registerWebTrigger(j j0, kotlin.coroutines.d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        this.a.registerWebTrigger(d.access$convertWebTriggerRequest(this, j0), new androidx.privacysandbox.ads.adservices.adid.b(0), androidx.core.os.s.asOutcomeReceiver(s0));
        Object object0 = s0.getResult();
        if(object0 == a.getCOROUTINE_SUSPENDED()) {
            O7.f.probeCoroutineSuspended(d0);
        }
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

