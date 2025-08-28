package com.kakao.kandinsky.textedit.contract;

import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u000B\n\u0002\u0010\u000B\n\u0002\b\u0005\b\u0087\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0019\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\f\u001A\u00020\u0003HÆ\u0003J\u0010\u0010\r\u001A\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ$\u0010\u000E\u001A\u00020\u00002\b\b\u0002\u0010\u0002\u001A\u00020\u00032\n\b\u0003\u0010\u0004\u001A\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000FJ\u0013\u0010\u0010\u001A\u00020\u00112\b\u0010\u0012\u001A\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001A\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001A\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001A\u00020\u0003¢\u0006\b\n\u0000\u001A\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001A\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000B\u001A\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/kakao/kandinsky/textedit/contract/FontData;", "", "alias", "", "resource", "", "(Ljava/lang/String;Ljava/lang/Integer;)V", "getAlias", "()Ljava/lang/String;", "getResource", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/kakao/kandinsky/textedit/contract/FontData;", "equals", "", "other", "hashCode", "toString", "Companion", "textedit_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class FontData {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/kandinsky/textedit/contract/FontData$Companion;", "", "()V", "SYSTEM_FONT", "Lcom/kakao/kandinsky/textedit/contract/FontData;", "getSYSTEM_FONT", "()Lcom/kakao/kandinsky/textedit/contract/FontData;", "textedit_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final FontData getSYSTEM_FONT() {
            return FontData.SYSTEM_FONT;
        }
    }

    public static final int $stable;
    public static final Companion Companion;
    private static final FontData SYSTEM_FONT;
    private final String alias;
    private final Integer resource;

    static {
        FontData.Companion = new Companion(null);
        FontData.SYSTEM_FONT = new FontData("기본서체", null);
    }

    public FontData(String s, Integer integer0) {
        A.checkNotNullParameter(s, "alias");
        super();
        this.alias = s;
        this.resource = integer0;
    }

    public FontData(String s, Integer integer0, int v, s s1) {
        if((v & 2) != 0) {
            integer0 = null;
        }
        this(s, integer0);
    }

    public final String component1() {
        return this.alias;
    }

    public final Integer component2() {
        return this.resource;
    }

    public final FontData copy(String s, Integer integer0) {
        A.checkNotNullParameter(s, "alias");
        return new FontData(s, integer0);
    }

    public static FontData copy$default(FontData fontData0, String s, Integer integer0, int v, Object object0) {
        if((v & 1) != 0) {
            s = fontData0.alias;
        }
        if((v & 2) != 0) {
            integer0 = fontData0.resource;
        }
        return fontData0.copy(s, integer0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof FontData)) {
            return false;
        }
        return A.areEqual(this.alias, ((FontData)object0).alias) ? A.areEqual(this.resource, ((FontData)object0).resource) : false;
    }

    public final String getAlias() {
        return this.alias;
    }

    public final Integer getResource() {
        return this.resource;
    }

    @Override
    public int hashCode() {
        int v = this.alias.hashCode();
        return this.resource == null ? v * 0x1F : v * 0x1F + this.resource.hashCode();
    }

    @Override
    public String toString() {
        return "FontData(alias=" + this.alias + ", resource=" + this.resource + ")";
    }
}

