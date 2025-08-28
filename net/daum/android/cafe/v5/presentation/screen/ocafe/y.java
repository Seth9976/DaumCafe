package net.daum.android.cafe.v5.presentation.screen.ocafe;

import android.content.Intent;
import androidx.activity.result.f;
import androidx.lifecycle.Lifecycle.State;
import j.p;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.v5.data.repository.OcafeUserStatusController;
import net.daum.android.cafe.v5.data.repository.x;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity;
import net.daum.android.cafe.v5.presentation.model.ProfileType;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.OcafeProfileCreateOrEditActivity;

public final class y {
    public static final int $stable = 8;
    public final CafeNewBaseAppCompatActivity a;
    public final OcafeUserStatusController b;
    public u c;
    public final f d;

    public y(CafeNewBaseAppCompatActivity cafeNewBaseAppCompatActivity0, OcafeUserStatusController ocafeUserStatusController0) {
        A.checkNotNullParameter(cafeNewBaseAppCompatActivity0, "activity");
        A.checkNotNullParameter(ocafeUserStatusController0, "ocafeUserStatusController");
        super();
        this.a = cafeNewBaseAppCompatActivity0;
        this.b = ocafeUserStatusController0;
        new AtomicBoolean(false);
        OcafeUserStatusEventCollector.connectUserStatusEvent.1 ocafeUserStatusEventCollector$connectUserStatusEvent$10 = new OcafeUserStatusEventCollector.connectUserStatusEvent.1(this, null);
        FlowKt.launchWithLifecycle(ocafeUserStatusController0.getGoToCreateProfileEvent(), cafeNewBaseAppCompatActivity0.getLifecycle(), Lifecycle.State.RESUMED, ocafeUserStatusEventCollector$connectUserStatusEvent$10);
        OcafeUserStatusEventCollector.connectUserStatusEvent.2 ocafeUserStatusEventCollector$connectUserStatusEvent$20 = new OcafeUserStatusEventCollector.connectUserStatusEvent.2(this, null);
        FlowKt.launchWithLifecycle(ocafeUserStatusController0.getGoToLoginEvent(), cafeNewBaseAppCompatActivity0.getLifecycle(), Lifecycle.State.RESUMED, ocafeUserStatusEventCollector$connectUserStatusEvent$20);
        OcafeUserStatusEventCollector.connectUserStatusEvent.3 ocafeUserStatusEventCollector$connectUserStatusEvent$30 = new OcafeUserStatusEventCollector.connectUserStatusEvent.3(this, null);
        FlowKt.launchWithLifecycle(ocafeUserStatusController0.getGoToLoginCancelEvent(), cafeNewBaseAppCompatActivity0.getLifecycle(), Lifecycle.State.RESUMED, ocafeUserStatusEventCollector$connectUserStatusEvent$30);
        OcafeUserStatusEventCollector.connectUserStatusEvent.4 ocafeUserStatusEventCollector$connectUserStatusEvent$40 = new OcafeUserStatusEventCollector.connectUserStatusEvent.4(this, null);
        FlowKt.launchWithLifecycle(ocafeUserStatusController0.getGoToCreateProfileCancelEvent(), cafeNewBaseAppCompatActivity0.getLifecycle(), Lifecycle.State.RESUMED, ocafeUserStatusEventCollector$connectUserStatusEvent$40);
        OcafeUserStatusEventCollector.connectUserStatusEvent.5 ocafeUserStatusEventCollector$connectUserStatusEvent$50 = new OcafeUserStatusEventCollector.connectUserStatusEvent.5(this, null);
        FlowKt.launchWithLifecycle(ocafeUserStatusController0.getShowProfileAlertMessageEvent(), cafeNewBaseAppCompatActivity0.getLifecycle(), Lifecycle.State.RESUMED, ocafeUserStatusEventCollector$connectUserStatusEvent$50);
        this.d = cafeNewBaseAppCompatActivity0.registerForActivityResult(new p(), new b(this, 1));
    }

    public static final CafeNewBaseAppCompatActivity access$getActivity$p(y y0) {
        return y0.a;
    }

    public static final void access$startCreateProfile(y y0, x x0) {
        y0.getClass();
        Intent intent0 = OcafeProfileCreateOrEditActivity.Companion.newIntentForCreate(y0.a, ProfileType.PUBLIC);
        y0.d.launch(intent0);
    }

    public final u getListener() {
        return this.c;
    }

    public final void setListener(u u0) {
        this.c = u0;
    }
}

