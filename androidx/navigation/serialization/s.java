package androidx.navigation.serialization;

import B.e;
import androidx.navigation.f;
import androidx.navigation.t0;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;

public final class s {
    public final b a;
    public final String b;
    public String c;
    public String d;

    public s(String s, b b0) {
        A.checkNotNullParameter(s, "path");
        A.checkNotNullParameter(b0, "serializer");
        super();
        this.c = "";
        this.d = "";
        this.a = b0;
        this.b = s;
    }

    public s(b b0) {
        A.checkNotNullParameter(b0, "serializer");
        super();
        this.c = "";
        this.d = "";
        this.a = b0;
        this.b = b0.getDescriptor().getSerialName();
    }

    public final void a(String s, String s1) {
        String s2 = this.d.length() == 0 ? "?" : "&";
        this.d = this.d + s2 + s + '=' + s1;
    }

    public final void appendArg(int v, String s, t0 t00, List list0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(t00, "type");
        A.checkNotNullParameter(list0, "value");
        switch(r.$EnumSwitchMapping$0[(t00 instanceof f || this.a.getDescriptor().isElementOptional(v) ? RouteBuilder.ParamType.QUERY : RouteBuilder.ParamType.PATH).ordinal()]) {
            case 1: {
                if(list0.size() == 1) {
                    String s1 = (String)s0.first(list0);
                    this.c = this.c + '/' + s1;
                    return;
                }
                StringBuilder stringBuilder0 = e.y("Expected one value for argument ", s, ", found ");
                stringBuilder0.append(list0.size());
                stringBuilder0.append("values instead.");
                throw new IllegalArgumentException(stringBuilder0.toString().toString());
            }
            case 2: {
                for(Object object0: list0) {
                    this.a(s, ((String)object0));
                }
            }
        }
    }

    public final void appendPattern(int v, String s, t0 t00) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(t00, "type");
        switch(r.$EnumSwitchMapping$0[(t00 instanceof f || this.a.getDescriptor().isElementOptional(v) ? RouteBuilder.ParamType.QUERY : RouteBuilder.ParamType.PATH).ordinal()]) {
            case 1: {
                this.c = this.c + '/' + ("{" + s + '}');
                return;
            }
            case 2: {
                this.a(s, "{" + s + '}');
            }
        }
    }

    public final String build() {
        return this.b + this.c + this.d;
    }
}

