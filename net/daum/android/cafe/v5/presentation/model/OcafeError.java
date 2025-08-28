package net.daum.android.cafe.v5.presentation.model;

import android.content.Context;
import bc.a;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.G0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.Regex;
import kotlin.text.T;
import kotlin.text.x;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;
import net.daum.android.cafe.v5.domain.base.B;
import net.daum.android.cafe.v5.presentation.model.error.ErrorLayoutTypeCompat;
import net.daum.android.cafe.v5.presentation.model.error.HasDefaultMessage;
import net.daum.android.cafe.v5.presentation.model.error.OcafeErrorCode;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000F\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000E\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 .2\u00020\u0001:\u0004+,-.B+\b\u0004\u0012\n\b\u0002\u0010\u0002\u001A\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001A\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\"H\u0016J\'\u0010\u001A\u001A\u00020\u00002\u0006\u0010#\u001A\u00020\u00052\u0012\u0010$\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00010%\"\u00020\u0001¢\u0006\u0002\u0010&J\'\u0010\u001E\u001A\u00020\u00002\u0006\u0010#\u001A\u00020\u00052\u0012\u0010$\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00010%\"\u00020\u0001¢\u0006\u0002\u0010&J\u0010\u0010\u0002\u001A\u00020\u00002\b\u0010\'\u001A\u0004\u0018\u00010\u0003J\u0006\u0010(\u001A\u00020)J\b\u0010*\u001A\u00020 H\u0016R\u001C\u0010\u0002\u001A\u0004\u0018\u00010\u0003X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\n\u0010\u000B\"\u0004\b\f\u0010\rR\u001A\u0010\u0004\u001A\u00020\u0005X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\u000F\"\u0004\b\u0010\u0010\u0011R\u001C\u0010\u0006\u001A\u0004\u0018\u00010\u0007X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001C\u0010\u0016\u001A\u0004\u0018\u00010\u0017X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u0018\u0010\u0019\"\u0004\b\u001A\u0010\u001BR\u001C\u0010\u001C\u001A\u0004\u0018\u00010\u0017X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u001D\u0010\u0019\"\u0004\b\u001E\u0010\u001B\u0082\u0001\u0003/01¨\u00062"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeError;", "", "cause", "", "httpStatus", "", "errorLayoutTypeCompat", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "<init>", "(Ljava/lang/Throwable;ILnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;)V", "getCause", "()Ljava/lang/Throwable;", "setCause", "(Ljava/lang/Throwable;)V", "getHttpStatus", "()I", "setHttpStatus", "(I)V", "getErrorLayoutTypeCompat", "()Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "setErrorLayoutTypeCompat", "(Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;)V", "message", "Lnet/daum/android/cafe/v5/presentation/model/MessageResData;", "getMessage", "()Lnet/daum/android/cafe/v5/presentation/model/MessageResData;", "setMessage", "(Lnet/daum/android/cafe/v5/presentation/model/MessageResData;)V", "title", "getTitle", "setTitle", "displayMessage", "", "context", "Landroid/content/Context;", "id", "params", "", "(I[Ljava/lang/Object;)Lnet/daum/android/cafe/v5/presentation/model/OcafeError;", "throwable", "hasCause", "", "toString", "Api", "Normal", "NoSpaceLeftError", "Companion", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError$NoSpaceLeftError;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Normal;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class OcafeError {
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010$\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B1\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001A\u0004\u0018\u00010\u0005\u0012\u0014\b\u0002\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001A\u00020\u00052\u0006\u0010\u0011\u001A\u00020\u0012H\u0016J$\u0010\u0013\u001A\u00020\u00052\u0006\u0010\u0014\u001A\u00020\u00052\u0012\u0010\u0015\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007H\u0002R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0013\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR\u001D\u0010\u0006\u001A\u000E\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001A\u0004\b\u000E\u0010\u000F¨\u0006\u0017"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError;", "errorCode", "Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "serverMessage", "", "serverMessageParam", "", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;Ljava/lang/String;Ljava/util/Map;)V", "getErrorCode", "()Lnet/daum/android/cafe/v5/presentation/model/error/OcafeErrorCode;", "getServerMessage", "()Ljava/lang/String;", "getServerMessageParam", "()Ljava/util/Map;", "displayMessage", "context", "Landroid/content/Context;", "convertWithMessageParam", "rawMessage", "messageParam", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Api extends OcafeError {
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api$Companion;", "", "<init>", "()V", "PATTERN", "Lkotlin/text/Regex;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
        public static final class Companion {
            private Companion() {
                super();
            }

            public Companion(s s0) {
                this();
            }
        }

        public static final int $stable;
        public static final Companion Companion;
        private static final Regex PATTERN;
        private final OcafeErrorCode errorCode;
        private final String serverMessage;
        private final Map serverMessageParam;

        static {
            Api.Companion = new Companion(null);
            Api.$stable = 8;
            Api.PATTERN = new Regex("#\\{(?<key>[ a-zA-Z0-9_+-.,]+)\\}");
        }

        public Api(OcafeErrorCode ocafeErrorCode0, String s, Map map0) {
            A.checkNotNullParameter(ocafeErrorCode0, "errorCode");
            A.checkNotNullParameter(map0, "serverMessageParam");
            super(null, 0, null, 7, null);
            this.errorCode = ocafeErrorCode0;
            this.serverMessage = s;
            this.serverMessageParam = map0;
        }

        public Api(OcafeErrorCode ocafeErrorCode0, String s, Map map0, int v, s s1) {
            if((v & 2) != 0) {
                s = null;
            }
            if((v & 4) != 0) {
                map0 = G0.emptyMap();
            }
            this(ocafeErrorCode0, s, map0);
        }

        public static CharSequence a(Map map0, x x0) {
            return Api.convertWithMessageParam$lambda$4(map0, x0);
        }

        private final String convertWithMessageParam(String s, Map map0) {
            o o0 = new o(map0, 28);
            String s1 = Api.PATTERN.replace(s, o0);
            a.i(("Converted Message. Raw=>" + s + ", Param=>" + map0 + ", Converted=>" + s1), new Object[0]);
            return s1;
        }

        private static final CharSequence convertWithMessageParam$lambda$4(Map map0, x x0) {
            A.checkNotNullParameter(x0, "it");
            kotlin.text.s s0 = A8.a.get(((kotlin.text.A)x0).getGroups(), "key");
            CharSequence charSequence0 = (String)map0.get((s0 == null ? null : s0.getValue()));
            return charSequence0 == null ? "" : charSequence0;
        }

        @Override  // net.daum.android.cafe.v5.presentation.model.OcafeError
        public String displayMessage(Context context0) {
            A.checkNotNullParameter(context0, "context");
            MessageResData messageResData0 = this.getMessage();
            if(messageResData0 != null) {
                Object[] arr_object = messageResData0.getParams();
                String s = context0.getString(messageResData0.getMessageId(), Arrays.copyOf(arr_object, arr_object.length));
                if(!this.serverMessageParam.isEmpty()) {
                    A.checkNotNull(s);
                    s = this.convertWithMessageParam(s, this.serverMessageParam);
                }
                A.checkNotNullExpressionValue(s, "run(...)");
                return s;
            }
            OcafeErrorCode ocafeErrorCode0 = this.errorCode;
            if(ocafeErrorCode0 instanceof HasDefaultMessage) {
                String s1 = (String)((HasDefaultMessage)ocafeErrorCode0).defaultMessage().invoke(context0, this.serverMessageParam);
                if(s1 != null) {
                    return this.convertWithMessageParam(s1, this.serverMessageParam);
                }
            }
            return this.serverMessage == null || T.isBlank(this.serverMessage) ? super.displayMessage(context0) : this.serverMessage;
        }

        public final OcafeErrorCode getErrorCode() {
            return this.errorCode;
        }

        public final String getServerMessage() {
            return this.serverMessage;
        }

        public final Map getServerMessageParam() {
            return this.serverMessageParam;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000E\u0010\u0004\u001A\u00020\u00052\u0006\u0010\u0004\u001A\u00020\u0006J\u001A\u0010\u0004\u001A\u00020\u00072\u0006\u0010\b\u001A\u00020\t2\n\b\u0002\u0010\n\u001A\u0004\u0018\u00010\u000BJ\'\u0010\f\u001A\u00020\u00072\u0006\u0010\r\u001A\u00020\u000E2\u0012\u0010\u000F\u001A\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0010\"\u00020\u0001¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Companion;", "", "<init>", "()V", "error", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Api;", "Lnet/daum/android/cafe/v5/domain/base/CafeError;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Normal;", "layoutType", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "throwable", "", "message", "id", "", "params", "", "(I[Ljava/lang/Object;)Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Normal;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class net.daum.android.cafe.v5.presentation.model.OcafeError.Companion {
        private net.daum.android.cafe.v5.presentation.model.OcafeError.Companion() {
            super();
        }

        public net.daum.android.cafe.v5.presentation.model.OcafeError.Companion(s s0) {
            this();
        }

        public final Api error(B b0) {
            A.checkNotNullParameter(b0, "error");
            OcafeErrorCode ocafeErrorCode0 = OcafeErrorCode.Companion.from(b0);
            String s = b0.getApiError().getMessage();
            Map map0 = b0.getApiError().getMessageParam();
            if(map0 == null) {
                map0 = G0.emptyMap();
            }
            Api ocafeError$Api0 = new Api(ocafeErrorCode0, s, map0);
            ocafeError$Api0.setCause(b0.getThrowable());
            ocafeError$Api0.setHttpStatus(b0.getHttpErrorCode());
            OcafeErrorCode ocafeErrorCode1 = ocafeError$Api0.getErrorCode();
            ErrorLayoutType errorLayoutType0 = null;
            ErrorLayoutTypeCompat errorLayoutTypeCompat0 = ocafeErrorCode1 instanceof ErrorLayoutTypeCompat ? ((ErrorLayoutTypeCompat)ocafeErrorCode1) : null;
            if(errorLayoutTypeCompat0 != null) {
                errorLayoutType0 = errorLayoutTypeCompat0.getLayoutType();
            }
            ocafeError$Api0.setErrorLayoutTypeCompat(errorLayoutType0);
            return ocafeError$Api0;
        }

        public final Normal error(ErrorLayoutType errorLayoutType0, Throwable throwable0) {
            A.checkNotNullParameter(errorLayoutType0, "layoutType");
            Normal ocafeError$Normal0 = new Normal();
            ocafeError$Normal0.setErrorLayoutTypeCompat(errorLayoutType0);
            ocafeError$Normal0.setCause(throwable0);
            return ocafeError$Normal0;
        }

        public static Normal error$default(net.daum.android.cafe.v5.presentation.model.OcafeError.Companion ocafeError$Companion0, ErrorLayoutType errorLayoutType0, Throwable throwable0, int v, Object object0) {
            if((v & 2) != 0) {
                throwable0 = null;
            }
            return ocafeError$Companion0.error(errorLayoutType0, throwable0);
        }

        public final Normal message(int v, Object[] arr_object) {
            A.checkNotNullParameter(arr_object, "params");
            OcafeError ocafeError0 = new Normal().setMessage(v, Arrays.copyOf(arr_object, arr_object.length));
            A.checkNotNull(ocafeError0, "null cannot be cast to non-null type net.daum.android.cafe.v5.presentation.model.OcafeError.Normal");
            return (Normal)ocafeError0;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeError$NoSpaceLeftError;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError;", "<init>", "()V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class NoSpaceLeftError extends OcafeError {
        public static final int $stable = 8;

        public NoSpaceLeftError() {
            super(null, 0, null, 7, null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/model/OcafeError$Normal;", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError;", "<init>", "()V", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Normal extends OcafeError {
        public static final int $stable = 8;

        public Normal() {
            super(null, 0, null, 7, null);
        }
    }

    public static final int $stable;
    public static final net.daum.android.cafe.v5.presentation.model.OcafeError.Companion Companion;
    private Throwable cause;
    private ErrorLayoutType errorLayoutTypeCompat;
    private int httpStatus;
    private MessageResData message;
    private MessageResData title;

    static {
        OcafeError.Companion = new net.daum.android.cafe.v5.presentation.model.OcafeError.Companion(null);
        OcafeError.$stable = 8;
    }

    private OcafeError(Throwable throwable0, int v, ErrorLayoutType errorLayoutType0) {
        super();
        this.cause = throwable0;
        this.httpStatus = v;
        this.errorLayoutTypeCompat = errorLayoutType0;
    }

    public OcafeError(Throwable throwable0, int v, ErrorLayoutType errorLayoutType0, int v1, s s0) {
        if((v1 & 1) != 0) {
            throwable0 = null;
        }
        if((v1 & 2) != 0) {
            v = -1;
        }
        if((v1 & 4) != 0) {
            errorLayoutType0 = null;
        }
        this(throwable0, v, errorLayoutType0, null);
    }

    public OcafeError(Throwable throwable0, int v, ErrorLayoutType errorLayoutType0, s s0) {
        this(throwable0, v, errorLayoutType0);
    }

    public final OcafeError cause(Throwable throwable0) {
        this.cause = throwable0;
        return this;
    }

    public String displayMessage(Context context0) {
        String s;
        A.checkNotNullParameter(context0, "context");
        MessageResData messageResData0 = this.message;
        if(messageResData0 == null) {
            s = null;
        }
        else {
            Object[] arr_object = messageResData0.getParams();
            s = context0.getString(messageResData0.getMessageId(), Arrays.copyOf(arr_object, arr_object.length));
        }
        if(s == null) {
            s = context0.getString(Z0.ErrorLayout_description_common_exception_dao);
            A.checkNotNullExpressionValue(s, "getString(...)");
        }
        return s;
    }

    public final Throwable getCause() {
        return this.cause;
    }

    public final ErrorLayoutType getErrorLayoutTypeCompat() {
        return this.errorLayoutTypeCompat;
    }

    public final int getHttpStatus() {
        return this.httpStatus;
    }

    public final MessageResData getMessage() {
        return this.message;
    }

    public final MessageResData getTitle() {
        return this.title;
    }

    public final boolean hasCause() {
        return this.cause != null || this.httpStatus != -1;
    }

    public final void setCause(Throwable throwable0) {
        this.cause = throwable0;
    }

    public final void setErrorLayoutTypeCompat(ErrorLayoutType errorLayoutType0) {
        this.errorLayoutTypeCompat = errorLayoutType0;
    }

    public final void setHttpStatus(int v) {
        this.httpStatus = v;
    }

    public final OcafeError setMessage(int v, Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "params");
        this.message = new MessageResData(v, Arrays.copyOf(arr_object, arr_object.length));
        return this;
    }

    public final void setMessage(MessageResData messageResData0) {
        this.message = messageResData0;
    }

    public final OcafeError setTitle(int v, Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "params");
        this.title = new MessageResData(v, Arrays.copyOf(arr_object, arr_object.length));
        return this;
    }

    public final void setTitle(MessageResData messageResData0) {
        this.title = messageResData0;
    }

    @Override
    public String toString() {
        return "OcafeError(cause=" + this.cause + ", httpStatus=" + this.httpStatus + ", errorLayoutTypeCompat=" + this.errorLayoutTypeCompat + ")";
    }
}

