package com.kakao.tv.player.adid;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.compose.animation.j0;
import com.kakao.keditor.widget.extention.a;
import com.kakao.tv.player.network.concurrent.KTVExecutors;
import com.kakao.tv.player.utils.PlayerLog;
import java.util.concurrent.LinkedBlockingQueue;

public class AdvertisingIdClient {
    public class AdInfo {
        private final String advertisingId;
        private final boolean limitAdTrackingEnabled;

        public AdInfo(AdvertisingIdClient advertisingIdClient0, String s, boolean z) {
            AdvertisingIdClient.this = advertisingIdClient0;
            super();
            this.advertisingId = s;
            this.limitAdTrackingEnabled = z;
        }

        public String getId() {
            return this.advertisingId;
        }

        public boolean isLimitAdTrackingEnabled() {
            return this.limitAdTrackingEnabled;
        }
    }

    public class AdvertisingConnection implements ServiceConnection {
        private final LinkedBlockingQueue queue;
        boolean retrieved;

        public AdvertisingConnection(AdvertisingIdClient advertisingIdClient0) {
            AdvertisingIdClient.this = advertisingIdClient0;
            super();
            this.retrieved = false;
            this.queue = new LinkedBlockingQueue(1);
        }

        public IBinder getBinder() {
            if(this.retrieved) {
                throw new IllegalStateException();
            }
            this.retrieved = true;
            return (IBinder)this.queue.take();
        }

        @Override  // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
            try {
                this.queue.put(iBinder0);
            }
            catch(InterruptedException unused_ex) {
            }
        }

        @Override  // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName0) {
        }
    }

    public class AdvertisingInterface implements IInterface {
        private IBinder binder;

        public AdvertisingInterface(AdvertisingIdClient advertisingIdClient0, IBinder iBinder0) {
            AdvertisingIdClient.this = advertisingIdClient0;
            super();
            this.binder = iBinder0;
        }

        @Override  // android.os.IInterface
        public IBinder asBinder() {
            return this.binder;
        }

        public String getId() {
            String s;
            Parcel parcel0 = Parcel.obtain();
            Parcel parcel1 = Parcel.obtain();
            try {
                parcel0.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.binder.transact(1, parcel0, parcel1, 0);
                parcel1.readException();
                s = parcel1.readString();
            }
            catch(Throwable throwable0) {
                parcel1.recycle();
                parcel0.recycle();
                throw throwable0;
            }
            parcel1.recycle();
            parcel0.recycle();
            return s;
        }

        public boolean isLimitAdTrackingEnabled(boolean z) {
            boolean z1;
            Parcel parcel0 = Parcel.obtain();
            Parcel parcel1 = Parcel.obtain();
            try {
                parcel0.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                z1 = true;
                parcel0.writeInt(((int)z));
                this.binder.transact(2, parcel0, parcel1, 0);
                parcel1.readException();
                if(parcel1.readInt() == 0) {
                    z1 = false;
                }
            }
            catch(Throwable throwable0) {
                parcel1.recycle();
                parcel0.recycle();
                throw throwable0;
            }
            parcel1.recycle();
            parcel0.recycle();
            return z1;
        }
    }

    public interface Listener {
        void onAdvertisingIdClientFail(Exception arg1);

        void onAdvertisingIdClientFinish(AdInfo arg1);
    }

    private static final String ADS_IDENTIFIER_INTERNAL_IADVERTISING_ID_SERVICE = "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService";
    private static final String ADS_IDENTIFIER_SERVICE_START = "com.google.android.gms.ads.identifier.service.START";
    private static final String COM_ANDROID_VENDING = "com.android.vending";
    private static final String TAG = "AdvertisingIdClient";
    protected Handler handler;
    protected Listener listener;

    public AdvertisingIdClient() {
        super();
    }

    public static void a(AdvertisingIdClient advertisingIdClient0, Context context0) {
        advertisingIdClient0.lambda$start$0(context0);
    }

    public static void getAdvertisingId(Context context0, Listener advertisingIdClient$Listener0) {
        Class class0 = AdvertisingIdClient.class;
        __monitor_enter(class0);
        try {
            new AdvertisingIdClient().start(context0, advertisingIdClient$Listener0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
    }

    private void getAdvertisingIdInfo(Context context0) {
        AdvertisingConnection advertisingIdClient$AdvertisingConnection0;
        PlayerLog.v("getAdvertisingIdInfo", new Object[0]);
        try {
            context0.getPackageManager().getPackageInfo("com.android.vending", 0);
            Intent intent0 = new Intent("com.google.android.gms.ads.identifier.service.START");
            intent0.setPackage("com.google.android.gms");
            advertisingIdClient$AdvertisingConnection0 = new AdvertisingConnection(this);
        }
        catch(Exception exception0) {
            PlayerLog.w(("getAdvertisingIdInfo - Error: " + exception0), new Object[0]);
            this.invokeFail(exception0);
            return;
        }
        try {
            try {
                if(context0.bindService(intent0, advertisingIdClient$AdvertisingConnection0, 1)) {
                    AdvertisingInterface advertisingIdClient$AdvertisingInterface0 = new AdvertisingInterface(this, advertisingIdClient$AdvertisingConnection0.getBinder());
                    String s = advertisingIdClient$AdvertisingInterface0.getId();
                    if(TextUtils.isEmpty(s)) {
                        PlayerLog.w("getAdvertisingIdInfo - Error: ID Not available", new Object[0]);
                        this.invokeFail(new Exception("Advertising ID extraction Error: ID Not available"));
                    }
                    else {
                        this.invokeFinish(new AdInfo(this, s, advertisingIdClient$AdvertisingInterface0.isLimitAdTrackingEnabled(true)));
                    }
                }
                goto label_22;
            }
            catch(Exception exception1) {
            }
            PlayerLog.w(("getAdvertisingIdInfo - Error: " + exception1), new Object[0]);
            this.invokeFail(exception1);
            goto label_22;
        }
        catch(Throwable throwable0) {
        }
        try {
            context0.unbindService(advertisingIdClient$AdvertisingConnection0);
            throw throwable0;
        label_22:
            context0.unbindService(advertisingIdClient$AdvertisingConnection0);
        }
        catch(Exception exception0) {
            PlayerLog.w(("getAdvertisingIdInfo - Error: " + exception0), new Object[0]);
            this.invokeFail(exception0);
        }
    }

    private void invokeFail(Exception exception0) {
        PlayerLog.v(("invokeFail: " + exception0), new Object[0]);
        this.handler.post(new Runnable(exception0) {
            final Exception val$exception;

            {
                AdvertisingIdClient.this = advertisingIdClient0;
                this.val$exception = exception0;
                super();
            }

            @Override
            public void run() {
                Listener advertisingIdClient$Listener0 = AdvertisingIdClient.this.listener;
                if(advertisingIdClient$Listener0 != null) {
                    advertisingIdClient$Listener0.onAdvertisingIdClientFail(this.val$exception);
                }
            }
        });
    }

    private void invokeFinish(AdInfo advertisingIdClient$AdInfo0) {
        PlayerLog.v("invokeFinish", new Object[0]);
        this.handler.post(new Runnable(advertisingIdClient$AdInfo0) {
            final AdInfo val$adInfo;

            {
                AdvertisingIdClient.this = advertisingIdClient0;
                this.val$adInfo = advertisingIdClient$AdInfo0;
                super();
            }

            @Override
            public void run() {
                Listener advertisingIdClient$Listener0 = AdvertisingIdClient.this.listener;
                if(advertisingIdClient$Listener0 != null) {
                    advertisingIdClient$Listener0.onAdvertisingIdClientFinish(this.val$adInfo);
                }
            }
        });
    }

    private void lambda$start$0(Context context0) {
        this.getAdvertisingIdInfo(context0);
    }

    public void start(Context context0, Listener advertisingIdClient$Listener0) {
        if(advertisingIdClient$Listener0 == null) {
            PlayerLog.e("getAdvertisingId - Error: null listener, dropping call");
            return;
        }
        this.handler = new Handler(Looper.getMainLooper());
        this.listener = advertisingIdClient$Listener0;
        if(context0 == null) {
            this.invokeFail(new Exception(j0.r(new StringBuilder(), AdvertisingIdClient.TAG, " - Error: context null")));
            return;
        }
        KTVExecutors.getIo().execute(new a(1, this, context0));
    }
}

