package com.kakao.sdk.common.model;

import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import androidx.compose.animation.j0;
import androidx.compose.ui.contentcapture.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000B\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\t\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u00A2\u0006\u0004\b\n\u0010\u000BJ\u0010\u0010\f\u001A\u00020\u0002H\u00C6\u0003\u00A2\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000E\u001A\u00020\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u000E\u0010\u000FJ\u0012\u0010\u0010\u001A\u0004\u0018\u00010\u0004H\u00C6\u0003\u00A2\u0006\u0004\b\u0010\u0010\u000FJ\u0018\u0010\u0011\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007H\u00C6\u0003\u00A2\u0006\u0004\b\u0013\u0010\u0012JT\u0010\u0014\u001A\u00020\u00002\b\b\u0002\u0010\u0003\u001A\u00020\u00022\b\b\u0002\u0010\u0005\u001A\u00020\u00042\n\b\u0002\u0010\u0006\u001A\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007H\u00C6\u0001\u00A2\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001A\u00020\u0004H\u00D6\u0001\u00A2\u0006\u0004\b\u0016\u0010\u000FJ\u0010\u0010\u0017\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b\u0017\u0010\rJ\u001A\u0010\u001B\u001A\u00020\u001A2\b\u0010\u0019\u001A\u0004\u0018\u00010\u0018H\u00D6\u0003\u00A2\u0006\u0004\b\u001B\u0010\u001CJ\u0010\u0010\u001D\u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b\u001D\u0010\rJ \u0010\"\u001A\u00020!2\u0006\u0010\u001F\u001A\u00020\u001E2\u0006\u0010 \u001A\u00020\u0002H\u00D6\u0001\u00A2\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001A\u00020\u00028\u0006\u00A2\u0006\f\n\u0004\b\u0003\u0010$\u001A\u0004\b%\u0010\rR\u0017\u0010\u0005\u001A\u00020\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0005\u0010&\u001A\u0004\b\'\u0010\u000FR\u0019\u0010\u0006\u001A\u0004\u0018\u00010\u00048\u0006\u00A2\u0006\f\n\u0004\b\u0006\u0010&\u001A\u0004\b(\u0010\u000FR\u001F\u0010\b\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0006\u00A2\u0006\f\n\u0004\b\b\u0010)\u001A\u0004\b*\u0010\u0012R\u001F\u0010\t\u001A\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0006\u00A2\u0006\f\n\u0004\b\t\u0010)\u001A\u0004\b+\u0010\u0012\u00A8\u0006,"}, d2 = {"Lcom/kakao/sdk/common/model/ApiErrorResponse;", "Landroid/os/Parcelable;", "", "code", "", "msg", "apiType", "", "requiredScopes", "allowedScopes", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "()Ljava/util/List;", "component5", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/kakao/sdk/common/model/ApiErrorResponse;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/L;", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getCode", "Ljava/lang/String;", "getMsg", "getApiType", "Ljava/util/List;", "getRequiredScopes", "getAllowedScopes", "common_release"}, k = 1, mv = {1, 6, 0}, xi = 0x30)
public final class ApiErrorResponse implements Parcelable {
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 0x30)
    public static final class Creator implements Parcelable.Creator {
        public Creator() {
            super();
        }

        public final ApiErrorResponse createFromParcel(Parcel parcel0) {
            A.checkNotNullParameter(parcel0, "parcel");
            return new ApiErrorResponse(parcel0.readInt(), parcel0.readString(), parcel0.readString(), parcel0.createStringArrayList(), parcel0.createStringArrayList());
        }

        @Override  // android.os.Parcelable$Creator
        public Object createFromParcel(Parcel parcel0) {
            return this.createFromParcel(parcel0);
        }

        public final ApiErrorResponse[] newArray(int v) {
            return new ApiErrorResponse[v];
        }

        @Override  // android.os.Parcelable$Creator
        public Object[] newArray(int v) {
            return this.newArray(v);
        }
    }

    public static final Parcelable.Creator CREATOR;
    private final List allowedScopes;
    private final String apiType;
    private final int code;
    private final String msg;
    private final List requiredScopes;

    static {
        ApiErrorResponse.CREATOR = new Creator();
    }

    public ApiErrorResponse(int v, String s, String s1, List list0, List list1) {
        A.checkNotNullParameter(s, "msg");
        super();
        this.code = v;
        this.msg = s;
        this.apiType = s1;
        this.requiredScopes = list0;
        this.allowedScopes = list1;
    }

    public ApiErrorResponse(int v, String s, String s1, List list0, List list1, int v1, s s2) {
        this(v, s, ((v1 & 4) == 0 ? s1 : null), ((v1 & 8) == 0 ? list0 : null), ((v1 & 16) == 0 ? list1 : null));
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.msg;
    }

    public final String component3() {
        return this.apiType;
    }

    public final List component4() {
        return this.requiredScopes;
    }

    public final List component5() {
        return this.allowedScopes;
    }

    public final ApiErrorResponse copy(int v, String s, String s1, List list0, List list1) {
        A.checkNotNullParameter(s, "msg");
        return new ApiErrorResponse(v, s, s1, list0, list1);
    }

    public static ApiErrorResponse copy$default(ApiErrorResponse apiErrorResponse0, int v, String s, String s1, List list0, List list1, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = apiErrorResponse0.code;
        }
        if((v1 & 2) != 0) {
            s = apiErrorResponse0.msg;
        }
        if((v1 & 4) != 0) {
            s1 = apiErrorResponse0.apiType;
        }
        if((v1 & 8) != 0) {
            list0 = apiErrorResponse0.requiredScopes;
        }
        if((v1 & 16) != 0) {
            list1 = apiErrorResponse0.allowedScopes;
        }
        return apiErrorResponse0.copy(v, s, s1, list0, list1);
    }

    @Override  // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof ApiErrorResponse)) {
            return false;
        }
        if(this.code != ((ApiErrorResponse)object0).code) {
            return false;
        }
        if(!A.areEqual(this.msg, ((ApiErrorResponse)object0).msg)) {
            return false;
        }
        if(!A.areEqual(this.apiType, ((ApiErrorResponse)object0).apiType)) {
            return false;
        }
        return A.areEqual(this.requiredScopes, ((ApiErrorResponse)object0).requiredScopes) ? A.areEqual(this.allowedScopes, ((ApiErrorResponse)object0).allowedScopes) : false;
    }

    public final List getAllowedScopes() {
        return this.allowedScopes;
    }

    public final String getApiType() {
        return this.apiType;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final List getRequiredScopes() {
        return this.requiredScopes;
    }

    @Override
    public int hashCode() {
        int v = j0.e(this.code * 0x1F, 0x1F, this.msg);
        int v1 = 0;
        int v2 = this.apiType == null ? 0 : this.apiType.hashCode();
        int v3 = this.requiredScopes == null ? 0 : this.requiredScopes.hashCode();
        List list0 = this.allowedScopes;
        if(list0 != null) {
            v1 = list0.hashCode();
        }
        return ((v + v2) * 0x1F + v3) * 0x1F + v1;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ApiErrorResponse(code=");
        stringBuilder0.append(this.code);
        stringBuilder0.append(", msg=");
        stringBuilder0.append(this.msg);
        stringBuilder0.append(", apiType=");
        stringBuilder0.append(this.apiType);
        stringBuilder0.append(", requiredScopes=");
        stringBuilder0.append(this.requiredScopes);
        stringBuilder0.append(", allowedScopes=");
        return a.u(stringBuilder0, this.allowedScopes, ')');
    }

    @Override  // android.os.Parcelable
    public void writeToParcel(Parcel parcel0, int v) {
        A.checkNotNullParameter(parcel0, "out");
        parcel0.writeInt(this.code);
        parcel0.writeString(this.msg);
        parcel0.writeString(this.apiType);
        parcel0.writeStringList(this.requiredScopes);
        parcel0.writeStringList(this.allowedScopes);
    }
}

