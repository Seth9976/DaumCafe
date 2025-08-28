package com.kakao.kandinsky.launcher;

import U7.l;
import android.content.Context;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import com.kakao.kandinsky.delegate.BitmapLoader;
import com.kakao.kandinsky.delegate.ImageLibrary;
import com.kakao.kdtracker.KDTracker;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001B\u0010\b\u001A\u00020\u00072\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tJ\u001B\u0010\u000B\u001A\u00020\u00072\f\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\u0004\b\u000B\u0010\tJ!\u0010\u000E\u001A\u00020\u00072\u0012\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\f¢\u0006\u0004\b\u000E\u0010\u000FJ\u0015\u0010\u0012\u001A\u00020\u00072\u0006\u0010\u0011\u001A\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001E\u0010\b\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u001E\u0010\u000B\u001A\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00048\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u000B\u0010\u0014R\"\u0010\u0015\u001A\u000E\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\f8\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/kakao/kandinsky/launcher/KandinskyBuilder;", "", "<init>", "()V", "Lkotlin/Function0;", "Lcom/kakao/kandinsky/delegate/ImageLibrary;", "block", "Lkotlin/L;", "imageLibrary", "(LU7/a;)V", "Lcom/kakao/kandinsky/delegate/BitmapLoader;", "bitmapLoader", "Lkotlin/Function1;", "Lcom/kakao/kandinsky/launcher/KandinskyBuilder$ServiceInfo;", "serviceInfo", "(LU7/l;)V", "Landroid/content/Context;", "context", "build", "(Landroid/content/Context;)V", "LU7/a;", "trackerServiceInfo", "LU7/l;", "ServiceInfo", "kandinsky_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class KandinskyBuilder {
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001A\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0005¢\u0006\u0002\u0010\bJ\t\u0010\u0014\u001A\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001A\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001A\u00020\u0005HÆ\u0003J1\u0010\u0018\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\b\b\u0002\u0010\u0004\u001A\u00020\u00052\b\b\u0002\u0010\u0006\u001A\u00020\u00052\b\b\u0002\u0010\u0007\u001A\u00020\u0005HÆ\u0001J\u0013\u0010\u0019\u001A\u00020\u00032\b\u0010\u001A\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001B\u001A\u00020\u001CHÖ\u0001J\t\u0010\u001D\u001A\u00020\u0005HÖ\u0001R\u001A\u0010\u0002\u001A\u00020\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0002\u0010\t\"\u0004\b\n\u0010\u000BR\u001A\u0010\u0006\u001A\u00020\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\f\u0010\r\"\u0004\b\u000E\u0010\u000FR\u001A\u0010\u0004\u001A\u00020\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000FR\u001A\u0010\u0007\u001A\u00020\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000F¨\u0006\u001E"}, d2 = {"Lcom/kakao/kandinsky/launcher/KandinskyBuilder$ServiceInfo;", "", "isDebug", "", "serviceKey", "", "serviceDomain", "serviceVersionName", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Z", "setDebug", "(Z)V", "getServiceDomain", "()Ljava/lang/String;", "setServiceDomain", "(Ljava/lang/String;)V", "getServiceKey", "setServiceKey", "getServiceVersionName", "setServiceVersionName", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "kandinsky_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class ServiceInfo {
        public static final int $stable = 8;
        private boolean isDebug;
        private String serviceDomain;
        private String serviceKey;
        private String serviceVersionName;

        public ServiceInfo() {
            this(false, null, null, null, 15, null);
        }

        public ServiceInfo(boolean z, String s, String s1, String s2) {
            A.checkNotNullParameter(s, "serviceKey");
            A.checkNotNullParameter(s1, "serviceDomain");
            A.checkNotNullParameter(s2, "serviceVersionName");
            super();
            this.isDebug = z;
            this.serviceKey = s;
            this.serviceDomain = s1;
            this.serviceVersionName = s2;
        }

        public ServiceInfo(boolean z, String s, String s1, String s2, int v, s s3) {
            if((v & 1) != 0) {
                z = false;
            }
            if((v & 2) != 0) {
                s = "";
            }
            if((v & 4) != 0) {
                s1 = "";
            }
            if((v & 8) != 0) {
                s2 = "";
            }
            this(z, s, s1, s2);
        }

        public final boolean component1() {
            return this.isDebug;
        }

        public final String component2() {
            return this.serviceKey;
        }

        public final String component3() {
            return this.serviceDomain;
        }

        public final String component4() {
            return this.serviceVersionName;
        }

        public final ServiceInfo copy(boolean z, String s, String s1, String s2) {
            A.checkNotNullParameter(s, "serviceKey");
            A.checkNotNullParameter(s1, "serviceDomain");
            A.checkNotNullParameter(s2, "serviceVersionName");
            return new ServiceInfo(z, s, s1, s2);
        }

        public static ServiceInfo copy$default(ServiceInfo kandinskyBuilder$ServiceInfo0, boolean z, String s, String s1, String s2, int v, Object object0) {
            if((v & 1) != 0) {
                z = kandinskyBuilder$ServiceInfo0.isDebug;
            }
            if((v & 2) != 0) {
                s = kandinskyBuilder$ServiceInfo0.serviceKey;
            }
            if((v & 4) != 0) {
                s1 = kandinskyBuilder$ServiceInfo0.serviceDomain;
            }
            if((v & 8) != 0) {
                s2 = kandinskyBuilder$ServiceInfo0.serviceVersionName;
            }
            return kandinskyBuilder$ServiceInfo0.copy(z, s, s1, s2);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof ServiceInfo)) {
                return false;
            }
            if(this.isDebug != ((ServiceInfo)object0).isDebug) {
                return false;
            }
            if(!A.areEqual(this.serviceKey, ((ServiceInfo)object0).serviceKey)) {
                return false;
            }
            return A.areEqual(this.serviceDomain, ((ServiceInfo)object0).serviceDomain) ? A.areEqual(this.serviceVersionName, ((ServiceInfo)object0).serviceVersionName) : false;
        }

        public final String getServiceDomain() {
            return this.serviceDomain;
        }

        public final String getServiceKey() {
            return this.serviceKey;
        }

        public final String getServiceVersionName() {
            return this.serviceVersionName;
        }

        @Override
        public int hashCode() {
            return this.serviceVersionName.hashCode() + j0.e(j0.e(Boolean.hashCode(this.isDebug) * 0x1F, 0x1F, this.serviceKey), 0x1F, this.serviceDomain);
        }

        public final boolean isDebug() {
            return this.isDebug;
        }

        public final void setDebug(boolean z) {
            this.isDebug = z;
        }

        public final void setServiceDomain(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.serviceDomain = s;
        }

        public final void setServiceKey(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.serviceKey = s;
        }

        public final void setServiceVersionName(String s) {
            A.checkNotNullParameter(s, "<set-?>");
            this.serviceVersionName = s;
        }

        @Override
        public String toString() {
            boolean z = this.isDebug;
            String s = this.serviceKey;
            String s1 = this.serviceDomain;
            String s2 = this.serviceVersionName;
            StringBuilder stringBuilder0 = new StringBuilder("ServiceInfo(isDebug=");
            stringBuilder0.append(z);
            stringBuilder0.append(", serviceKey=");
            stringBuilder0.append(s);
            stringBuilder0.append(", serviceDomain=");
            return a.t(stringBuilder0, s1, ", serviceVersionName=", s2, ")");
        }
    }

    public static final int $stable = 8;
    private U7.a bitmapLoader;
    private U7.a imageLibrary;
    private l trackerServiceInfo;

    public KandinskyBuilder() {
        super();
        this.imageLibrary = com.kakao.kandinsky.launcher.KandinskyBuilder.imageLibrary.1.INSTANCE;
        this.bitmapLoader = com.kakao.kandinsky.launcher.KandinskyBuilder.bitmapLoader.1.INSTANCE;
        this.trackerServiceInfo = com.kakao.kandinsky.launcher.KandinskyBuilder.trackerServiceInfo.1.INSTANCE;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0001\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.launcher.KandinskyBuilder.bitmapLoader.1 extends Lambda implements U7.a {
            public static final com.kakao.kandinsky.launcher.KandinskyBuilder.bitmapLoader.1 INSTANCE;

            static {
                com.kakao.kandinsky.launcher.KandinskyBuilder.bitmapLoader.1.INSTANCE = new com.kakao.kandinsky.launcher.KandinskyBuilder.bitmapLoader.1();
            }

            public com.kakao.kandinsky.launcher.KandinskyBuilder.bitmapLoader.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return null;
            }

            public final Void invoke() [...] // Inlined contents
        }


        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0001\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class com.kakao.kandinsky.launcher.KandinskyBuilder.imageLibrary.1 extends Lambda implements U7.a {
            public static final com.kakao.kandinsky.launcher.KandinskyBuilder.imageLibrary.1 INSTANCE;

            static {
                com.kakao.kandinsky.launcher.KandinskyBuilder.imageLibrary.1.INSTANCE = new com.kakao.kandinsky.launcher.KandinskyBuilder.imageLibrary.1();
            }

            public com.kakao.kandinsky.launcher.KandinskyBuilder.imageLibrary.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return null;
            }

            public final Void invoke() [...] // Inlined contents
        }


        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/kakao/kandinsky/launcher/KandinskyBuilder$ServiceInfo;", "Lkotlin/L;", "invoke", "(Lcom/kakao/kandinsky/launcher/KandinskyBuilder$ServiceInfo;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        final class com.kakao.kandinsky.launcher.KandinskyBuilder.trackerServiceInfo.1 extends Lambda implements l {
            public static final com.kakao.kandinsky.launcher.KandinskyBuilder.trackerServiceInfo.1 INSTANCE;

            static {
                com.kakao.kandinsky.launcher.KandinskyBuilder.trackerServiceInfo.1.INSTANCE = new com.kakao.kandinsky.launcher.KandinskyBuilder.trackerServiceInfo.1();
            }

            public com.kakao.kandinsky.launcher.KandinskyBuilder.trackerServiceInfo.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((ServiceInfo)object0));
                return L.INSTANCE;
            }

            public final void invoke(ServiceInfo kandinskyBuilder$ServiceInfo0) {
                A.checkNotNullParameter(kandinskyBuilder$ServiceInfo0, "$this$null");
            }
        }

    }

    public final void bitmapLoader(U7.a a0) {
        A.checkNotNullParameter(a0, "block");
        this.bitmapLoader = a0;
    }

    public final void build(Context context0) {
        A.checkNotNullParameter(context0, "context");
        ImageLibrary imageLibrary0 = (ImageLibrary)this.imageLibrary.invoke();
        BitmapLoader bitmapLoader0 = (BitmapLoader)this.bitmapLoader.invoke();
        Kandinsky.INSTANCE.initialize(context0, imageLibrary0, bitmapLoader0);
        ServiceInfo kandinskyBuilder$ServiceInfo0 = new ServiceInfo(false, null, null, null, 15, null);
        this.trackerServiceInfo.invoke(kandinskyBuilder$ServiceInfo0);
        KDTracker.INSTANCE.registerApplicationInfo(kandinskyBuilder$ServiceInfo0.isDebug(), kandinskyBuilder$ServiceInfo0.getServiceKey(), kandinskyBuilder$ServiceInfo0.getServiceDomain(), kandinskyBuilder$ServiceInfo0.getServiceVersionName(), "1.0.6");
    }

    public final void imageLibrary(U7.a a0) {
        A.checkNotNullParameter(a0, "block");
        this.imageLibrary = a0;
    }

    public final void serviceInfo(l l0) {
        A.checkNotNullParameter(l0, "block");
        this.trackerServiceInfo = l0;
    }
}

