package com.kakao.sdk.auth;

import U7.l;
import U7.p;
import android.net.Uri;
import com.kakao.sdk.common.util.BaseResultReceiver;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0002\b\u000B\b&\u0018\u0000 \u0011*\b\b\u0000\u0010\u0002*\u00020\u00012$\u0012\u0004\u0012\u00028\u0000\u0012\u001A\u0012\u0018\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\b\u001A\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001A\u00020\u00062\u0006\u0010\u000B\u001A\u00028\u0000H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000F\u001A\u00020\u00062\u0006\u0010\u000E\u001A\u00020\u0005H\u0016¢\u0006\u0004\b\u000F\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/kakao/sdk/auth/SingleResultReceiver;", "", "T", "Lcom/kakao/sdk/common/util/BaseResultReceiver;", "Lkotlin/Function2;", "", "Lkotlin/L;", "", "identifier", "<init>", "(Ljava/lang/String;)V", "response", "onSuccess", "(Ljava/lang/Object;)V", "error", "onError", "(Ljava/lang/Throwable;)V", "Companion", "auth_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public abstract class SingleResultReceiver extends BaseResultReceiver {
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0081\u0001\u0010\u0012\u001A\b\u0012\u0004\u0012\u00028\u00010\u0011\"\b\b\u0001\u0010\u0004*\u00020\u00012\u001C\u0010\b\u001A\u0018\u0012\u0006\u0012\u0004\u0018\u00018\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\n\u001A\u00020\t2\u0014\u0010\r\u001A\u0010\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u000B2\u0012\u0010\u000E\u001A\u000E\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u000B2\u0012\u0010\u0010\u001A\u000E\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000F0\u000B¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/kakao/sdk/auth/SingleResultReceiver$Companion;", "", "<init>", "()V", "T", "Lkotlin/Function2;", "", "Lkotlin/L;", "emitter", "", "identifier", "Lkotlin/Function1;", "Landroid/net/Uri;", "parseResponse", "parseError", "", "isError", "Lcom/kakao/sdk/auth/SingleResultReceiver;", "create", "(LU7/p;Ljava/lang/String;LU7/l;LU7/l;LU7/l;)Lcom/kakao/sdk/auth/SingleResultReceiver;", "auth_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final SingleResultReceiver create(p p0, String s, l l0, l l1, l l2) {
            A.checkNotNullParameter(p0, "emitter");
            A.checkNotNullParameter(s, "identifier");
            A.checkNotNullParameter(l0, "parseResponse");
            A.checkNotNullParameter(l1, "parseError");
            A.checkNotNullParameter(l2, "isError");
            SingleResultReceiver singleResultReceiver0 = new SingleResultReceiver(l0, l1, l2) {
                final String $identifier;
                final l $isError;
                final l $parseError;
                final l $parseResponse;

                {
                    this.$identifier = s;
                    this.$parseResponse = l0;
                    this.$parseError = l1;
                    this.$isError = l2;
                    super(s, null);
                }

                public static final void access$setEmitter(com.kakao.sdk.auth.SingleResultReceiver.Companion.create.1 singleResultReceiver$Companion$create$10, p p0) {
                    singleResultReceiver$Companion$create$10.setEmitter(p0);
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
                    A.checkNotNullParameter(uri0, "url");
                    return this.$parseResponse.invoke(uri0);
                }
            };
            com.kakao.sdk.auth.SingleResultReceiver.Companion.create.1.access$setEmitter(((com.kakao.sdk.auth.SingleResultReceiver.Companion.create.1)singleResultReceiver0), p0);
            return singleResultReceiver0;
        }
    }

    public static final Companion Companion;

    static {
        SingleResultReceiver.Companion = new Companion(null);
    }

    private SingleResultReceiver(String s) {
        super(s);
    }

    public SingleResultReceiver(String s, s s1) {
        this(s);
    }

    @Override  // com.kakao.sdk.common.util.BaseResultReceiver
    public void onError(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "error");
        p p0 = (p)this.getEmitter();
        if(p0 != null) {
            p0.invoke(null, throwable0);
        }
    }

    @Override  // com.kakao.sdk.common.util.BaseResultReceiver
    public void onSuccess(Object object0) {
        A.checkNotNullParameter(object0, "response");
        p p0 = (p)this.getEmitter();
        if(p0 != null) {
            p0.invoke(object0, null);
        }
    }
}

