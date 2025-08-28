package kotlin.text;

import Ka.a;
import U7.l;
import U7.p;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.f0;
import kotlin.collections.n0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.r;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.t;
import kotlin.sequences.v;
import net.daum.android.cafe.widget.errorlayout.d;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 52\u00060\u0001j\u0002`\u0002:\u000245B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u00A2\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001A\u00020\b\u00A2\u0006\u0004\b\u0005\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\u0006\u0010\n\u001A\u00020\u000B\u00A2\u0006\u0004\b\u0005\u0010\fB\u001F\b\u0016\u0012\u0006\u0010\u0007\u001A\u00020\b\u0012\f\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u000B0\u000E\u00A2\u0006\u0004\b\u0005\u0010\u000FJ\u0011\u0010\u0015\u001A\u00020\u00162\u0006\u0010\u0017\u001A\u00020\u0018H\u0086\u0004J\u000E\u0010\u0019\u001A\u00020\u00162\u0006\u0010\u0017\u001A\u00020\u0018J\u001A\u0010\u001A\u001A\u0004\u0018\u00010\u001B2\u0006\u0010\u0017\u001A\u00020\u00182\b\b\u0002\u0010\u001C\u001A\u00020\u001DJ\u001E\u0010\u001E\u001A\b\u0012\u0004\u0012\u00020\u001B0\u001F2\u0006\u0010\u0017\u001A\u00020\u00182\b\b\u0002\u0010\u001C\u001A\u00020\u001DJ\u0010\u0010 \u001A\u0004\u0018\u00010\u001B2\u0006\u0010\u0017\u001A\u00020\u0018J\u001A\u0010!\u001A\u0004\u0018\u00010\u001B2\u0006\u0010\u0017\u001A\u00020\u00182\u0006\u0010\"\u001A\u00020\u001DH\u0007J\u0018\u0010#\u001A\u00020\u00162\u0006\u0010\u0017\u001A\u00020\u00182\u0006\u0010\"\u001A\u00020\u001DH\u0007J\u0016\u0010$\u001A\u00020\b2\u0006\u0010\u0017\u001A\u00020\u00182\u0006\u0010%\u001A\u00020\bJ\"\u0010$\u001A\u00020\b2\u0006\u0010\u0017\u001A\u00020\u00182\u0012\u0010&\u001A\u000E\u0012\u0004\u0012\u00020\u001B\u0012\u0004\u0012\u00020\u00180\'J\u0016\u0010(\u001A\u00020\b2\u0006\u0010\u0017\u001A\u00020\u00182\u0006\u0010%\u001A\u00020\bJ\u001E\u0010)\u001A\b\u0012\u0004\u0012\u00020\b0*2\u0006\u0010\u0017\u001A\u00020\u00182\b\b\u0002\u0010+\u001A\u00020\u001DJ \u0010,\u001A\b\u0012\u0004\u0012\u00020\b0\u001F2\u0006\u0010\u0017\u001A\u00020\u00182\b\b\u0002\u0010+\u001A\u00020\u001DH\u0007J\b\u0010-\u001A\u00020\bH\u0016J\u0006\u0010.\u001A\u00020\u0004J\b\u0010/\u001A\u000200H\u0002J\u0010\u00101\u001A\u0002022\u0006\u0010\u0017\u001A\u000203H\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001A\u00020\b8F\u00A2\u0006\u0006\u001A\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001A\n\u0012\u0004\u0012\u00020\u000B\u0018\u00010\u000EX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0017\u0010\r\u001A\b\u0012\u0004\u0012\u00020\u000B0\u000E8F\u00A2\u0006\u0006\u001A\u0004\b\u0013\u0010\u0014\u00A8\u00066"}, d2 = {"Lkotlin/text/Regex;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "nativePattern", "Ljava/util/regex/Pattern;", "<init>", "(Ljava/util/regex/Pattern;)V", "pattern", "", "(Ljava/lang/String;)V", "option", "Lkotlin/text/RegexOption;", "(Ljava/lang/String;Lkotlin/text/RegexOption;)V", "options", "", "(Ljava/lang/String;Ljava/util/Set;)V", "getPattern", "()Ljava/lang/String;", "_options", "getOptions", "()Ljava/util/Set;", "matches", "", "input", "", "containsMatchIn", "find", "Lkotlin/text/MatchResult;", "startIndex", "", "findAll", "Lkotlin/sequences/Sequence;", "matchEntire", "matchAt", "index", "matchesAt", "replace", "replacement", "transform", "Lkotlin/Function1;", "replaceFirst", "split", "", "limit", "splitToSequence", "toString", "toPattern", "writeReplace", "", "readObject", "", "Ljava/io/ObjectInputStream;", "Serialized", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class Regex implements Serializable {
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u0000 \u000F2\u00060\u0001j\u0002`\u0002:\u0001\u000FB\u0017\u0012\u0006\u0010\u0003\u001A\u00020\u0004\u0012\u0006\u0010\u0005\u001A\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\r\u001A\u00020\u000EH\u0002R\u0011\u0010\u0003\u001A\u00020\u0004¢\u0006\b\n\u0000\u001A\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001A\u00020\u0006¢\u0006\b\n\u0000\u001A\u0004\b\u000B\u0010\f¨\u0006\u0010"}, d2 = {"Lkotlin/text/Regex$Serialized;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "pattern", "", "flags", "", "<init>", "(Ljava/lang/String;I)V", "getPattern", "()Ljava/lang/String;", "getFlags", "()I", "readResolve", "", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
    static final class Serialized implements Serializable {
        public static final C Companion;
        private final int flags;
        private final String pattern;
        private static final long serialVersionUID;

        static {
            Serialized.Companion = new C(null);
        }

        public Serialized(String s, int v) {
            A.checkNotNullParameter(s, "pattern");
            super();
            this.pattern = s;
            this.flags = v;
        }

        public final int getFlags() {
            return this.flags;
        }

        public final String getPattern() {
            return this.pattern;
        }

        private final Object readResolve() {
            Pattern pattern0 = Pattern.compile(this.pattern, this.flags);
            A.checkNotNullExpressionValue(pattern0, "compile(...)");
            return new Regex(pattern0);
        }
    }

    public static final B Companion;
    private Set _options;
    private final Pattern nativePattern;

    static {
        Regex.Companion = new B(null);
    }

    public Regex(String s) {
        A.checkNotNullParameter(s, "pattern");
        Pattern pattern0 = Pattern.compile(s);
        A.checkNotNullExpressionValue(pattern0, "compile(...)");
        this(pattern0);
    }

    public Regex(String s, Set set0) {
        A.checkNotNullParameter(s, "pattern");
        A.checkNotNullParameter(set0, "options");
        int v = E.access$toInt(set0);
        Pattern pattern0 = Pattern.compile(s, B.access$ensureUnicodeCase(Regex.Companion, v));
        A.checkNotNullExpressionValue(pattern0, "compile(...)");
        this(pattern0);
    }

    public Regex(String s, RegexOption regexOption0) {
        A.checkNotNullParameter(s, "pattern");
        A.checkNotNullParameter(regexOption0, "option");
        Pattern pattern0 = Pattern.compile(s, B.access$ensureUnicodeCase(Regex.Companion, regexOption0.getValue()));
        A.checkNotNullExpressionValue(pattern0, "compile(...)");
        this(pattern0);
    }

    public Regex(Pattern pattern0) {
        A.checkNotNullParameter(pattern0, "nativePattern");
        super();
        this.nativePattern = pattern0;
    }

    public static x a(Regex regex0, CharSequence charSequence0, int v) {
        return Regex.findAll$lambda$1(regex0, charSequence0, v);
    }

    public final boolean containsMatchIn(CharSequence charSequence0) {
        A.checkNotNullParameter(charSequence0, "input");
        return this.nativePattern.matcher(charSequence0).find();
    }

    public final x find(CharSequence charSequence0, int v) {
        A.checkNotNullParameter(charSequence0, "input");
        Matcher matcher0 = this.nativePattern.matcher(charSequence0);
        A.checkNotNullExpressionValue(matcher0, "matcher(...)");
        return E.access$findNext(matcher0, v, charSequence0);
    }

    public static x find$default(Regex regex0, CharSequence charSequence0, int v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 0;
        }
        return regex0.find(charSequence0, v);
    }

    public final t findAll(CharSequence charSequence0, int v) {
        A.checkNotNullParameter(charSequence0, "input");
        if(v >= 0 && v <= charSequence0.length()) {
            return SequencesKt__SequencesKt.generateSequence(new a(this, charSequence0, v, 2), kotlin.text.Regex.findAll.2.INSTANCE);
        }
        StringBuilder stringBuilder0 = d.f(v, "Start index out of bounds: ", ", input length: ");
        stringBuilder0.append(charSequence0.length());
        throw new IndexOutOfBoundsException(stringBuilder0.toString());

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 0x30)
        final class kotlin.text.Regex.findAll.2 extends FunctionReferenceImpl implements l {
            public static final kotlin.text.Regex.findAll.2 INSTANCE;

            static {
                kotlin.text.Regex.findAll.2.INSTANCE = new kotlin.text.Regex.findAll.2();
            }

            public kotlin.text.Regex.findAll.2() {
                super(1, x.class, "next", "next()Lkotlin/text/MatchResult;", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((x)object0));
            }

            public final x invoke(x x0) {
                A.checkNotNullParameter(x0, "p0");
                return ((kotlin.text.A)x0).next();
            }
        }

    }

    public static t findAll$default(Regex regex0, CharSequence charSequence0, int v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 0;
        }
        return regex0.findAll(charSequence0, v);
    }

    private static final x findAll$lambda$1(Regex regex0, CharSequence charSequence0, int v) {
        return regex0.find(charSequence0, v);
    }

    public final Set getOptions() {
        Set set0 = this._options;
        if(set0 == null) {
            int v = this.nativePattern.flags();
            EnumSet enumSet0 = EnumSet.allOf(RegexOption.class);
            A.checkNotNull(enumSet0);
            n0.retainAll(enumSet0, new D(v));
            set0 = Collections.unmodifiableSet(enumSet0);
            A.checkNotNullExpressionValue(set0, "unmodifiableSet(...)");
            this._options = set0;
        }
        return set0;
    }

    public final String getPattern() {
        String s = this.nativePattern.pattern();
        A.checkNotNullExpressionValue(s, "pattern(...)");
        return s;
    }

    public final x matchAt(CharSequence charSequence0, int v) {
        A.checkNotNullParameter(charSequence0, "input");
        Matcher matcher0 = this.nativePattern.matcher(charSequence0).useAnchoringBounds(false).useTransparentBounds(true).region(v, charSequence0.length());
        if(matcher0.lookingAt()) {
            A.checkNotNull(matcher0);
            return new kotlin.text.A(matcher0, charSequence0);
        }
        return null;
    }

    public final x matchEntire(CharSequence charSequence0) {
        A.checkNotNullParameter(charSequence0, "input");
        Matcher matcher0 = this.nativePattern.matcher(charSequence0);
        A.checkNotNullExpressionValue(matcher0, "matcher(...)");
        return E.access$matchEntire(matcher0, charSequence0);
    }

    public final boolean matches(CharSequence charSequence0) {
        A.checkNotNullParameter(charSequence0, "input");
        return this.nativePattern.matcher(charSequence0).matches();
    }

    public final boolean matchesAt(CharSequence charSequence0, int v) {
        A.checkNotNullParameter(charSequence0, "input");
        return this.nativePattern.matcher(charSequence0).useAnchoringBounds(false).useTransparentBounds(true).region(v, charSequence0.length()).lookingAt();
    }

    private final void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    public final String replace(CharSequence charSequence0, l l0) {
        A.checkNotNullParameter(charSequence0, "input");
        A.checkNotNullParameter(l0, "transform");
        int v = 0;
        x x0 = Regex.find$default(this, charSequence0, 0, 2, null);
        if(x0 == null) {
            return charSequence0.toString();
        }
        int v1 = charSequence0.length();
        StringBuilder stringBuilder0 = new StringBuilder(v1);
        do {
            stringBuilder0.append(charSequence0, v, ((int)((kotlin.text.A)x0).getRange().getStart()));
            stringBuilder0.append(((CharSequence)l0.invoke(x0)));
            v = ((int)((kotlin.text.A)x0).getRange().getEndInclusive()) + 1;
            x0 = ((kotlin.text.A)x0).next();
        }
        while(v < v1 && x0 != null);
        if(v < v1) {
            stringBuilder0.append(charSequence0, v, v1);
        }
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        return s;
    }

    public final String replace(CharSequence charSequence0, String s) {
        A.checkNotNullParameter(charSequence0, "input");
        A.checkNotNullParameter(s, "replacement");
        String s1 = this.nativePattern.matcher(charSequence0).replaceAll(s);
        A.checkNotNullExpressionValue(s1, "replaceAll(...)");
        return s1;
    }

    public final String replaceFirst(CharSequence charSequence0, String s) {
        A.checkNotNullParameter(charSequence0, "input");
        A.checkNotNullParameter(s, "replacement");
        String s1 = this.nativePattern.matcher(charSequence0).replaceFirst(s);
        A.checkNotNullExpressionValue(s1, "replaceFirst(...)");
        return s1;
    }

    public final List split(CharSequence charSequence0, int v) {
        int v1 = 10;
        A.checkNotNullParameter(charSequence0, "input");
        T.requireNonNegativeLimit(v);
        Matcher matcher0 = this.nativePattern.matcher(charSequence0);
        if(v != 1 && matcher0.find()) {
            if(v > 0) {
                v1 = Z7.B.coerceAtMost(v, 10);
            }
            List list0 = new ArrayList(v1);
            int v2 = 0;
            do {
                ((ArrayList)list0).add(charSequence0.subSequence(v2, matcher0.start()).toString());
                v2 = matcher0.end();
            }
            while((v - 1 < 0 || ((ArrayList)list0).size() != v - 1) && matcher0.find());
            ((ArrayList)list0).add(charSequence0.subSequence(v2, charSequence0.length()).toString());
            return list0;
        }
        return f0.listOf(charSequence0.toString());
    }

    public static List split$default(Regex regex0, CharSequence charSequence0, int v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 0;
        }
        return regex0.split(charSequence0, v);
    }

    public final t splitToSequence(CharSequence charSequence0, int v) {
        A.checkNotNullParameter(charSequence0, "input");
        T.requireNonNegativeLimit(v);
        return kotlin.sequences.x.sequence(new p(charSequence0, v, null) {
            final CharSequence $input;
            final int $limit;
            int I$0;
            int I$1;
            private Object L$0;
            Object L$1;
            int label;

            {
                Regex.this = regex0;
                this.$input = charSequence0;
                this.$limit = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                kotlin.coroutines.d d1 = new kotlin.text.Regex.splitToSequence.1(Regex.this, this.$input, this.$limit, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((v)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(v v0, kotlin.coroutines.d d0) {
                return ((kotlin.text.Regex.splitToSequence.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                int v4;
                int v3;
                int v2;
                Matcher matcher3;
                int v1;
                v v0 = (v)this.L$0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        Matcher matcher2 = Regex.this.nativePattern.matcher(this.$input);
                        if(this.$limit != 1 && matcher2.find()) {
                            v1 = 0;
                            matcher3 = matcher2;
                            v2 = 0;
                            goto label_30;
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 1;
                        return v0.yield(this.$input.toString(), this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        Matcher matcher0 = (Matcher)this.L$1;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    case 2: {
                        v3 = this.I$1;
                        matcher3 = (Matcher)this.L$1;
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 3: {
                        Matcher matcher1 = (Matcher)this.L$1;
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(true) {
                    v4 = matcher3.end();
                    if(v3 + 1 == this.$limit - 1 || !matcher3.find()) {
                        break;
                    }
                    v1 = v4;
                    v2 = v3 + 1;
                label_30:
                    int v5 = matcher3.start();
                    String s = this.$input.subSequence(v1, v5).toString();
                    this.L$0 = v0;
                    this.L$1 = matcher3;
                    this.I$0 = v1;
                    this.I$1 = v2;
                    this.label = 2;
                    if(v0.yield(s, this) == object1) {
                        return object1;
                    }
                    v3 = v2;
                }
                int v6 = this.$input.length();
                String s1 = this.$input.subSequence(v4, v6).toString();
                this.L$0 = null;
                this.L$1 = null;
                this.I$0 = v4;
                this.I$1 = v3 + 1;
                this.label = 3;
                return v0.yield(s1, this) == object1 ? object1 : L.INSTANCE;
            }
        });
    }

    public static t splitToSequence$default(Regex regex0, CharSequence charSequence0, int v, int v1, Object object0) {
        if((v1 & 2) != 0) {
            v = 0;
        }
        return regex0.splitToSequence(charSequence0, v);
    }

    public final Pattern toPattern() {
        return this.nativePattern;
    }

    @Override
    public String toString() {
        String s = this.nativePattern.toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        return s;
    }

    private final Object writeReplace() {
        String s = this.nativePattern.pattern();
        A.checkNotNullExpressionValue(s, "pattern(...)");
        return new Serialized(s, this.nativePattern.flags());
    }
}

