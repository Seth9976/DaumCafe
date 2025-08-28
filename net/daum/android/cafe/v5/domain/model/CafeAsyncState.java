package net.daum.android.cafe.v5.domain.model;

import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import net.daum.android.cafe.v5.presentation.model.OcafeError.Companion;
import net.daum.android.cafe.v5.presentation.model.OcafeError;
import net.daum.android.cafe.v5.presentation.model.OcafeErrorKt;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0004\n\u000B\f\rB\u0013\b\u0004\u0012\b\u0010\u0003\u001A\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001A\u0004\u0018\u00018\u0000H\u0096\u0002¢\u0006\u0002\u0010\u0007R\u0018\u0010\u0003\u001A\u0004\u0018\u00018\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001A\u0004\b\u0006\u0010\u0007\u0082\u0001\u0004\u000E\u000F\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;", "T", "", "data", "<init>", "(Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "invoke", "Initial", "Loading", "Success", "Error", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Error;", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Initial;", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Loading;", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Success;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public abstract class CafeAsyncState {
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\'\u0012\b\b\u0002\u0010\u0003\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00018\u0001\u0012\b\b\u0002\u0010\u0006\u001A\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0013\u001A\u00020\u0007J\t\u0010\u0014\u001A\u00020\u0004HÆ\u0003J\u0010\u0010\u0015\u001A\u0004\u0018\u00018\u0001HÆ\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0016\u001A\u00020\u0007HÆ\u0003J4\u0010\u0017\u001A\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00042\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00018\u00012\b\b\u0002\u0010\u0006\u001A\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001A\u00020\u00072\b\u0010\u001A\u001A\u0004\u0018\u00010\u001BHÖ\u0003J\t\u0010\u001C\u001A\u00020\u001DHÖ\u0001J\t\u0010\u001E\u001A\u00020\u001FHÖ\u0001R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\n\u0010\u000BR\u0018\u0010\u0005\u001A\u0004\u0018\u00018\u0001X\u0096\u0004¢\u0006\n\n\u0002\u0010\u000E\u001A\u0004\b\f\u0010\rR\u001A\u0010\u0006\u001A\u00020\u0007X\u0086\u000E¢\u0006\u000E\n\u0000\u001A\u0004\b\u000F\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006 "}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Error;", "T", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;", "error", "Lnet/daum/android/cafe/v5/presentation/model/OcafeError;", "data", "consumed", "", "<init>", "(Lnet/daum/android/cafe/v5/presentation/model/OcafeError;Ljava/lang/Object;Z)V", "getError", "()Lnet/daum/android/cafe/v5/presentation/model/OcafeError;", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getConsumed", "()Z", "setConsumed", "(Z)V", "hasLayout", "component1", "component2", "component3", "copy", "(Lnet/daum/android/cafe/v5/presentation/model/OcafeError;Ljava/lang/Object;Z)Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Error;", "equals", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Error extends CafeAsyncState {
        public static final int $stable = 8;
        private boolean consumed;
        private final Object data;
        private final OcafeError error;

        public Error() {
            this(null, null, false, 7, null);
        }

        public Error(OcafeError ocafeError0, Object object0, boolean z) {
            A.checkNotNullParameter(ocafeError0, "error");
            super(object0, null);
            this.error = ocafeError0;
            this.data = object0;
            this.consumed = z;
        }

        public Error(OcafeError ocafeError0, Object object0, boolean z, int v, s s0) {
            if((v & 1) != 0) {
                ocafeError0 = Companion.error$default(OcafeError.Companion, ErrorLayoutType.NONE, null, 2, null);
            }
            if((v & 2) != 0) {
                object0 = null;
            }
            if((v & 4) != 0) {
                z = false;
            }
            this(ocafeError0, object0, z);
        }

        public final OcafeError component1() {
            return this.error;
        }

        public final Object component2() {
            return this.data;
        }

        public final boolean component3() {
            return this.consumed;
        }

        public final Error copy(OcafeError ocafeError0, Object object0, boolean z) {
            A.checkNotNullParameter(ocafeError0, "error");
            return new Error(ocafeError0, object0, z);
        }

        public static Error copy$default(Error cafeAsyncState$Error0, OcafeError ocafeError0, Object object0, boolean z, int v, Object object1) {
            if((v & 1) != 0) {
                ocafeError0 = cafeAsyncState$Error0.error;
            }
            if((v & 2) != 0) {
                object0 = cafeAsyncState$Error0.data;
            }
            if((v & 4) != 0) {
                z = cafeAsyncState$Error0.consumed;
            }
            return cafeAsyncState$Error0.copy(ocafeError0, object0, z);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(!(object0 instanceof Error)) {
                return false;
            }
            if(!A.areEqual(this.error, ((Error)object0).error)) {
                return false;
            }
            return A.areEqual(this.data, ((Error)object0).data) ? this.consumed == ((Error)object0).consumed : false;
        }

        public final boolean getConsumed() {
            return this.consumed;
        }

        @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncState
        public Object getData() {
            return this.data;
        }

        public final OcafeError getError() {
            return this.error;
        }

        public final boolean hasLayout() {
            return OcafeErrorKt.hasLayout(this.error.getErrorLayoutTypeCompat());
        }

        @Override
        public int hashCode() {
            int v = this.error.hashCode();
            return this.data == null ? Boolean.hashCode(this.consumed) + v * 961 : Boolean.hashCode(this.consumed) + (v * 0x1F + this.data.hashCode()) * 0x1F;
        }

        public final void setConsumed(boolean z) {
            this.consumed = z;
        }

        @Override
        public String toString() {
            boolean z = this.consumed;
            StringBuilder stringBuilder0 = new StringBuilder("Error(error=");
            stringBuilder0.append(this.error);
            stringBuilder0.append(", data=");
            stringBuilder0.append(this.data);
            stringBuilder0.append(", consumed=");
            return z.l(stringBuilder0, z, ")");
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\bÇ\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001A\u00020\u00062\b\u0010\u0007\u001A\u0004\u0018\u00010\bHÖ\u0003J\t\u0010\t\u001A\u00020\nHÖ\u0001J\t\u0010\u000B\u001A\u00020\fHÖ\u0001¨\u0006\r"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Initial;", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;", "", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Initial extends CafeAsyncState {
        public static final int $stable;
        public static final Initial INSTANCE;

        static {
            Initial.INSTANCE = new Initial();
            Initial.$stable = 8;
        }

        private Initial() {
            super(null, null);
        }

        // 去混淆评级： 低(20)
        @Override
        public boolean equals(Object object0) {
            return this == object0 ? true : object0 instanceof Initial;
        }

        @Override
        public int hashCode() {
            return 0x8F8BC3B2;
        }

        @Override
        public String toString() {
            return "Initial";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001A\u0004\u0018\u00018\u0001HÆ\u0003¢\u0006\u0002\u0010\u0007J \u0010\n\u001A\b\u0012\u0004\u0012\u00028\u00010\u00002\n\b\u0002\u0010\u0003\u001A\u0004\u0018\u00018\u0001HÆ\u0001¢\u0006\u0002\u0010\u000BJ\u0013\u0010\f\u001A\u00020\r2\b\u0010\u000E\u001A\u0004\u0018\u00010\u000FHÖ\u0003J\t\u0010\u0010\u001A\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001A\u00020\u0013HÖ\u0001R\u0018\u0010\u0003\u001A\u0004\u0018\u00018\u0001X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Loading;", "T", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;", "data", "<init>", "(Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Loading;", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Loading extends CafeAsyncState {
        public static final int $stable = 8;
        private final Object data;

        public Loading() {
            this(null, 1, null);
        }

        public Loading(Object object0) {
            super(object0, null);
            this.data = object0;
        }

        public Loading(Object object0, int v, s s0) {
            if((v & 1) != 0) {
                object0 = null;
            }
            this(object0);
        }

        public final Object component1() {
            return this.data;
        }

        public final Loading copy(Object object0) {
            return new Loading(object0);
        }

        public static Loading copy$default(Loading cafeAsyncState$Loading0, Object object0, int v, Object object1) {
            if((v & 1) != 0) {
                object0 = cafeAsyncState$Loading0.data;
            }
            return cafeAsyncState$Loading0.copy(object0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof Loading ? A.areEqual(this.data, ((Loading)object0).data) : false;
        }

        @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncState
        public Object getData() {
            return this.data;
        }

        @Override
        public int hashCode() {
            return this.data == null ? 0 : this.data.hashCode();
        }

        @Override
        public String toString() {
            return "Loading(data=" + this.data + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000F\u0012\u0006\u0010\u0003\u001A\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u000E\u0010\t\u001A\u00028\u0001H\u0096\u0002¢\u0006\u0002\u0010\u0007J\u000E\u0010\n\u001A\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001E\u0010\u000B\u001A\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001A\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\fJ\u0013\u0010\r\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001A\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001A\u00020\u0014HÖ\u0001R\u0016\u0010\u0003\u001A\u00028\u0001X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001A\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Success;", "T", "Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState;", "data", "<init>", "(Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "invoke", "component1", "copy", "(Ljava/lang/Object;)Lnet/daum/android/cafe/v5/domain/model/CafeAsyncState$Success;", "equals", "", "other", "", "hashCode", "", "toString", "", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    public static final class Success extends CafeAsyncState {
        public static final int $stable = 8;
        private final Object data;

        public Success(Object object0) {
            super(object0, null);
            this.data = object0;
        }

        public final Object component1() {
            return this.data;
        }

        public final Success copy(Object object0) {
            return new Success(object0);
        }

        public static Success copy$default(Success cafeAsyncState$Success0, Object object0, int v, Object object1) {
            if((v & 1) != 0) {
                object0 = cafeAsyncState$Success0.data;
            }
            return cafeAsyncState$Success0.copy(object0);
        }

        @Override
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 instanceof Success ? A.areEqual(this.data, ((Success)object0).data) : false;
        }

        @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncState
        public Object getData() {
            return this.data;
        }

        @Override
        public int hashCode() {
            return this.data == null ? 0 : this.data.hashCode();
        }

        @Override  // net.daum.android.cafe.v5.domain.model.CafeAsyncState
        public Object invoke() {
            return this.getData();
        }

        @Override
        public String toString() {
            return "Success(data=" + this.data + ")";
        }
    }

    public static final int $stable;
    private final Object data;

    private CafeAsyncState(Object object0) {
        super();
        this.data = object0;
    }

    public CafeAsyncState(Object object0, s s0) {
        this(object0);
    }

    public Object getData() {
        return this.data;
    }

    public Object invoke() {
        return this.getData();
    }
}

