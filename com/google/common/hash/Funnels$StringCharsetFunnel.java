package com.google.common.hash;

import com.google.common.base.j0;
import java.io.Serializable;
import java.nio.charset.Charset;

class Funnels.StringCharsetFunnel implements Funnel, Serializable {
    static class SerializedForm implements Serializable {
        private final String charsetCanonicalName;
        private static final long serialVersionUID;

        public SerializedForm(Charset charset0) {
            super();
            this.charsetCanonicalName = charset0.name();
        }

        private Object readResolve() {
            return r.stringFunnel(Charset.forName(this.charsetCanonicalName));
        }
    }

    private final Charset charset;

    public Funnels.StringCharsetFunnel(Charset charset0) {
        super();
        this.charset = (Charset)j0.checkNotNull(charset0);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof Funnels.StringCharsetFunnel ? this.charset.equals(((Funnels.StringCharsetFunnel)object0).charset) : false;
    }

    public void funnel(CharSequence charSequence0, U u0) {
        u0.putString(charSequence0, this.charset);
    }

    @Override  // com.google.common.hash.Funnel
    public void funnel(Object object0, U u0) {
        this.funnel(((CharSequence)object0), u0);
    }

    @Override
    public int hashCode() {
        return Funnels.StringCharsetFunnel.class.hashCode() ^ this.charset.hashCode();
    }

    @Override
    public String toString() {
        return "Funnels.stringFunnel(" + this.charset.name() + ")";
    }

    public Object writeReplace() {
        return new SerializedForm(this.charset);
    }
}

