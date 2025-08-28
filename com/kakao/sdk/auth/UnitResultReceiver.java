package com.kakao.sdk.auth;

import U7.l;
import android.net.Uri;
import com.kakao.sdk.common.util.BaseResultReceiver;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000E\n\u0002\b\u000B\b&\u0018\u0000 \u000F2\u001C\u0012\u0004\u0012\u00020\u0002\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00020\u00030\u0001:\u0001\u000FB\u0011\b\u0002\u0012\u0006\u0010\u0006\u001A\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001A\u00020\u00022\u0006\u0010\t\u001A\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000BJ\u0017\u0010\r\u001A\u00020\u00022\u0006\u0010\f\u001A\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000E¨\u0006\u0010"}, d2 = {"Lcom/kakao/sdk/auth/UnitResultReceiver;", "Lcom/kakao/sdk/common/util/BaseResultReceiver;", "Lkotlin/L;", "Lkotlin/Function1;", "", "", "identifier", "<init>", "(Ljava/lang/String;)V", "response", "onSuccess", "(Lkotlin/L;)V", "error", "onError", "(Ljava/lang/Throwable;)V", "Companion", "auth_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public abstract class UnitResultReceiver extends BaseResultReceiver {
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JS\u0010\u000F\u001A\u00020\u000E2\u0014\u0010\u0007\u001A\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\t\u001A\u00020\b2\u0012\u0010\u000B\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\r\u001A\u000E\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\f0\u0004¢\u0006\u0004\b\u000F\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/sdk/auth/UnitResultReceiver$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "", "Lkotlin/L;", "emitter", "", "identifier", "Landroid/net/Uri;", "parseError", "", "isError", "Lcom/kakao/sdk/auth/UnitResultReceiver;", "create", "(LU7/l;Ljava/lang/String;LU7/l;LU7/l;)Lcom/kakao/sdk/auth/UnitResultReceiver;", "auth_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final UnitResultReceiver create(l l0, String s, l l1, l l2) {
            A.checkNotNullParameter(l0, "emitter");
            A.checkNotNullParameter(s, "identifier");
            A.checkNotNullParameter(l1, "parseError");
            A.checkNotNullParameter(l2, "isError");
            UnitResultReceiver unitResultReceiver0 = new UnitResultReceiver(l1, l2) {
                final String $identifier;
                final l $isError;
                final l $parseError;

                {
                    this.$identifier = s;
                    this.$parseError = l0;
                    this.$isError = l1;
                    super(s, null);
                }

                public static final void access$setEmitter(com.kakao.sdk.auth.UnitResultReceiver.Companion.create.1 unitResultReceiver$Companion$create$10, l l0) {
                    unitResultReceiver$Companion$create$10.setEmitter(l0);
                }

                @Override  // com.kakao.sdk.common.util.BaseResultReceiver
                public boolean isError(Uri uri0) {
                    A.checkNotNullParameter(uri0, "url");
                    return ((Boolean)this.$isError.invoke(uri0)).booleanValue();
                }

                @Override  // com.kakao.sdk.common.util.BaseResultReceiver
                public Throwable parseError(Uri uri0) {
                    A.checkNotNullParameter(uri0, "url");
                    return (Throwable)this.$parseError.invoke(uri0);
                }

                @Override  // com.kakao.sdk.common.util.BaseResultReceiver
                public Object parseResponse(Uri uri0) {
                    this.parseResponse(uri0);
                    return L.INSTANCE;
                }

                public void parseResponse(Uri uri0) {
                    A.checkNotNullParameter(uri0, "url");
                }
            };
            com.kakao.sdk.auth.UnitResultReceiver.Companion.create.1.access$setEmitter(((com.kakao.sdk.auth.UnitResultReceiver.Companion.create.1)unitResultReceiver0), l0);
            return unitResultReceiver0;
        }
    }

    public static final Companion Companion;

    static {
        UnitResultReceiver.Companion = new Companion(null);
    }

    private UnitResultReceiver(String s) {
        super(s);
    }

    public UnitResultReceiver(String s, s s1) {
        this(s);
    }

    @Override  // com.kakao.sdk.common.util.BaseResultReceiver
    public void onError(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "error");
        l l0 = (l)this.getEmitter();
        if(l0 != null) {
            l0.invoke(throwable0);
        }
    }

    @Override  // com.kakao.sdk.common.util.BaseResultReceiver
    public void onSuccess(Object object0) {
        this.onSuccess(((L)object0));
    }

    public void onSuccess(L l0) {
        A.checkNotNullParameter(l0, "response");
        l l1 = (l)this.getEmitter();
        if(l1 != null) {
            l1.invoke(null);
        }
    }
}

