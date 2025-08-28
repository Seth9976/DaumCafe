package net.daum.mf.login.ui;

import U7.a;
import U7.l;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import androidx.activity.result.f;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.mf.login.model.DaumLoginMailCreationResult;

public final class DaumLoginBridgeActivity.Companion {
    public DaumLoginBridgeActivity.Companion(s s0) {
        super();
    }

    public final void createMail(Context context0, l l0, a a0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(l0, "success");
        A.checkNotNullParameter(a0, "cancel");
        Intent intent0 = new Intent(context0, DaumLoginBridgeActivity.class);
        intent0.addFlags(0x24010000);
        MailCreation.INSTANCE.put(intent0);
        intent0.putExtra("result_receiver", new ResultReceiver(a0, new Handler(Looper.getMainLooper())) {
            public final l b;
            public final a c;

            {
                this.b = l0;
                this.c = a0;
                super(handler0);
            }

            @Override  // android.os.ResultReceiver
            public final void onReceiveResult(int v, Bundle bundle0) {
                L l0;
                DaumLoginMailCreationResult daumLoginMailCreationResult0 = DaumLoginMailCreationResult.Companion.parse(bundle0);
                if(daumLoginMailCreationResult0 == null) {
                    l0 = null;
                }
                else {
                    this.b.invoke(daumLoginMailCreationResult0);
                    l0 = L.INSTANCE;
                }
                if(l0 == null) {
                    this.c.invoke();
                }
            }
        });
        context0.startActivity(intent0);
    }

    public final void createMail(Context context0, f f0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(f0, "launcher");
        Intent intent0 = new Intent(context0, DaumLoginBridgeActivity.class);
        intent0.addFlags(0x24010000);
        MailCreation.INSTANCE.put(intent0);
        f0.launch(intent0);
    }

    public final void integrateAccount(Context context0, a a0, a a1) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(a0, "success");
        A.checkNotNullParameter(a1, "cancel");
        Intent intent0 = new Intent(context0, DaumLoginBridgeActivity.class);
        intent0.addFlags(0x24010000);
        Integration.INSTANCE.put(intent0);
        intent0.putExtra("result_receiver", new ResultReceiver(a1, new Handler(Looper.getMainLooper())) {
            public final a b;
            public final a c;

            {
                this.b = a0;
                this.c = a1;
                super(handler0);
            }

            @Override  // android.os.ResultReceiver
            public final void onReceiveResult(int v, Bundle bundle0) {
                (v == -1 ? this.b : this.c).invoke();
            }
        });
        context0.startActivity(intent0);
    }

    public final void integrateAccount(Context context0, f f0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(f0, "launcher");
        Intent intent0 = new Intent(context0, DaumLoginBridgeActivity.class);
        intent0.addFlags(0x24010000);
        Integration.INSTANCE.put(intent0);
        f0.launch(intent0);
    }

    public final void login(Context context0, a a0, a a1) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(a0, "success");
        A.checkNotNullParameter(a1, "cancel");
        Intent intent0 = new Intent(context0, DaumLoginBridgeActivity.class);
        intent0.addFlags(0x24010000);
        Login.INSTANCE.put(intent0);
        intent0.putExtra("result_receiver", new ResultReceiver(a1, new Handler(Looper.getMainLooper())) {
            public final a b;
            public final a c;

            {
                this.b = a0;
                this.c = a1;
                super(handler0);
            }

            @Override  // android.os.ResultReceiver
            public final void onReceiveResult(int v, Bundle bundle0) {
                (v == -1 ? this.b : this.c).invoke();
            }
        });
        context0.startActivity(intent0);
    }

    public final void login(Context context0, f f0) {
        A.checkNotNullParameter(context0, "context");
        A.checkNotNullParameter(f0, "launcher");
        Intent intent0 = new Intent(context0, DaumLoginBridgeActivity.class);
        intent0.addFlags(0x24010000);
        Login.INSTANCE.put(intent0);
        f0.launch(intent0);
    }
}

