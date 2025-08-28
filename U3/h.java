package U3;

import j4.Y;

public final class h {
    public final String copyright;
    public final String lang;
    public final String moreInformationURL;
    public final String source;
    public final String title;

    public h(String s, String s1, String s2, String s3, String s4) {
        super();
        this.title = s;
        this.source = s1;
        this.copyright = s2;
        this.moreInformationURL = s3;
        this.lang = s4;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null) {
            Class class0 = object0.getClass();
            return h.class == class0 && (Y.areEqual(this.title, ((h)object0).title) && Y.areEqual(this.source, ((h)object0).source) && Y.areEqual(this.copyright, ((h)object0).copyright) && Y.areEqual(this.moreInformationURL, ((h)object0).moreInformationURL) && Y.areEqual(this.lang, ((h)object0).lang));
        }
        return false;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.title == null ? 0 : this.title.hashCode();
        int v2 = this.source == null ? 0 : this.source.hashCode();
        int v3 = this.copyright == null ? 0 : this.copyright.hashCode();
        int v4 = this.moreInformationURL == null ? 0 : this.moreInformationURL.hashCode();
        String s = this.lang;
        if(s != null) {
            v = s.hashCode();
        }
        return ((((v1 + 0x20F) * 0x1F + v2) * 0x1F + v3) * 0x1F + v4) * 0x1F + v;
    }
}

