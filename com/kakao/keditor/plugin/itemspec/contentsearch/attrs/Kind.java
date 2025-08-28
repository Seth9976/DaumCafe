package com.kakao.keditor.plugin.itemspec.contentsearch.attrs;

import com.google.common.base.z;
import com.kakao.keditor.plugin.itemspec.EnumList;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.T0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00062\u00020\u0001:\b\u0005\u0006\u0007\b\t\n\u000B\fB\u0007\b\u0004¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001A\u00020\u0004\u0082\u0001\u0007\r\u000E\u000F\u0010\u0011\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind;", "", "()V", "toCdmValue", "", "Book", "Companion", "Exhibition", "Movie", "Music", "Person", "Play", "Tv", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind$Book;", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind$Exhibition;", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind$Movie;", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind$Music;", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind$Person;", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind$Play;", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind$Tv;", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public abstract class Kind {
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind$Book;", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind;", "()V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Book extends Kind {
        public static final Book INSTANCE;

        static {
            Book.INSTANCE = new Book();
        }

        private Book() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\u001E\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\"\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001A\u0004\u0018\u00010\u00042\b\u0010\u0005\u001A\u0004\u0018\u00010\u0006J\u000E\u0010\u0007\u001A\b\u0012\u0004\u0012\u00020\u00060\bH\u0016¨\u0006\t"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind$Companion;", "Lcom/kakao/keditor/plugin/itemspec/EnumList;", "()V", "byNameText", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind;", "name", "", "typeSet", "", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion implements EnumList {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final Kind byNameText(String s) {
            Kind kind0 = Music.INSTANCE;
            if(!A.areEqual(s, kind0.toCdmValue())) {
                kind0 = Movie.INSTANCE;
                if(!A.areEqual(s, kind0.toCdmValue())) {
                    kind0 = Tv.INSTANCE;
                    if(!A.areEqual(s, kind0.toCdmValue())) {
                        kind0 = Book.INSTANCE;
                        if(!A.areEqual(s, kind0.toCdmValue())) {
                            kind0 = Play.INSTANCE;
                            if(!A.areEqual(s, kind0.toCdmValue())) {
                                kind0 = Person.INSTANCE;
                                if(!A.areEqual(s, kind0.toCdmValue())) {
                                    return A.areEqual(s, Exhibition.INSTANCE.toCdmValue()) ? Exhibition.INSTANCE : null;
                                }
                            }
                        }
                    }
                }
            }
            return kind0;
        }

        @Override  // com.kakao.keditor.plugin.itemspec.EnumList
        public Set typeSet() {
            return T0.setOf(new String[]{Music.INSTANCE.toCdmValue(), Movie.INSTANCE.toCdmValue(), Tv.INSTANCE.toCdmValue(), Book.INSTANCE.toCdmValue(), Play.INSTANCE.toCdmValue(), Person.INSTANCE.toCdmValue(), Exhibition.INSTANCE.toCdmValue()});
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind$Exhibition;", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind;", "()V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Exhibition extends Kind {
        public static final Exhibition INSTANCE;

        static {
            Exhibition.INSTANCE = new Exhibition();
        }

        private Exhibition() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind$Movie;", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind;", "()V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Movie extends Kind {
        public static final Movie INSTANCE;

        static {
            Movie.INSTANCE = new Movie();
        }

        private Movie() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind$Music;", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind;", "()V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Music extends Kind {
        public static final Music INSTANCE;

        static {
            Music.INSTANCE = new Music();
        }

        private Music() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind$Person;", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind;", "()V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Person extends Kind {
        public static final Person INSTANCE;

        static {
            Person.INSTANCE = new Person();
        }

        private Person() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind$Play;", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind;", "()V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Play extends Kind {
        public static final Play INSTANCE;

        static {
            Play.INSTANCE = new Play();
        }

        private Play() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind$Tv;", "Lcom/kakao/keditor/plugin/itemspec/contentsearch/attrs/Kind;", "()V", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Tv extends Kind {
        public static final Tv INSTANCE;

        static {
            Tv.INSTANCE = new Tv();
        }

        private Tv() {
            super(null);
        }
    }

    public static final Companion Companion;

    static {
        Kind.Companion = new Companion(null);
    }

    private Kind() {
        super();
    }

    public Kind(s s0) {
        this();
    }

    public final String toCdmValue() {
        String s = this.getClass().getSimpleName();
        A.checkNotNullExpressionValue(s, "getSimpleName(...)");
        return z.m(Locale.ROOT, "ROOT", s, Locale.ROOT, "toLowerCase(...)");
    }
}

