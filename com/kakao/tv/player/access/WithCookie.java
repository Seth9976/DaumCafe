package com.kakao.tv.player.access;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000B\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000E\n\u0000\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001B\u0012\u0006\u0010\u0003\u001A\u00028\u0000\u0012\f\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u000E\u0010\r\u001A\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\u000BJ\u000F\u0010\u000E\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J.\u0010\u000F\u001A\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001A\u00028\u00002\u000E\b\u0002\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001A\u00020\u00122\b\u0010\u0013\u001A\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0014\u001A\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001A\u00020\u0017HÖ\u0001R\u0017\u0010\u0004\u001A\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001A\u0004\b\b\u0010\tR\u0013\u0010\u0003\u001A\u00028\u0000¢\u0006\n\n\u0002\u0010\f\u001A\u0004\b\n\u0010\u000B¨\u0006\u0018"}, d2 = {"Lcom/kakao/tv/player/access/WithCookie;", "T", "", "source", "cookies", "", "Ljava/net/HttpCookie;", "(Ljava/lang/Object;Ljava/util/List;)V", "getCookies", "()Ljava/util/List;", "getSource", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/util/List;)Lcom/kakao/tv/player/access/WithCookie;", "equals", "", "other", "hashCode", "", "toString", "", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class WithCookie {
    private final List cookies;
    private final Object source;

    public WithCookie(Object object0, List list0) {
        A.checkNotNullParameter(list0, "cookies");
        super();
        this.source = object0;
        this.cookies = list0;
    }

    public final Object component1() {
        return this.source;
    }

    public final List component2() {
        return this.cookies;
    }

    public final WithCookie copy(Object object0, List list0) {
        A.checkNotNullParameter(list0, "cookies");
        return new WithCookie(object0, list0);
    }

    public static WithCookie copy$default(WithCookie withCookie0, Object object0, List list0, int v, Object object1) {
        if((v & 1) != 0) {
            object0 = withCookie0.source;
        }
        if((v & 2) != 0) {
            list0 = withCookie0.cookies;
        }
        return withCookie0.copy(object0, list0);
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return this == object0 || object0 instanceof WithCookie && A.areEqual(this.source, ((WithCookie)object0).source) && A.areEqual(this.cookies, ((WithCookie)object0).cookies);
    }

    public final List getCookies() {
        return this.cookies;
    }

    public final Object getSource() {
        return this.source;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.source == null ? 0 : this.source.hashCode();
        List list0 = this.cookies;
        if(list0 != null) {
            v = list0.hashCode();
        }
        return v1 * 0x1F + v;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("WithCookie(source=");
        stringBuilder0.append(this.source);
        stringBuilder0.append(", cookies=");
        return d.d(stringBuilder0, this.cookies, ")");
    }
}

