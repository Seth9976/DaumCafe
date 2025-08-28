package kotlin.reflect.jvm.internal.impl.load.java;

import U7.a;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.collections.G0;
import kotlin.collections.f0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.n;

public final class Jsr305Settings {
    public final ReportLevel a;
    public final ReportLevel b;
    public final Map c;
    public final boolean d;

    public Jsr305Settings(ReportLevel reportLevel0, ReportLevel reportLevel1, Map map0) {
        A.checkNotNullParameter(reportLevel0, "globalLevel");
        A.checkNotNullParameter(map0, "userDefinedLevelForSpecificAnnotation");
        super();
        this.a = reportLevel0;
        this.b = reportLevel1;
        this.c = map0;
        n.lazy(new a() {
            {
                Jsr305Settings.this = jsr305Settings0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final String[] invoke() {
                Jsr305Settings jsr305Settings0 = Jsr305Settings.this;
                List list0 = f0.createListBuilder();
                list0.add(jsr305Settings0.getGlobalLevel().getDescription());
                ReportLevel reportLevel0 = jsr305Settings0.getMigrationLevel();
                if(reportLevel0 != null) {
                    list0.add("under-migration:" + reportLevel0.getDescription());
                }
                for(Object object0: jsr305Settings0.getUserDefinedLevelForSpecificAnnotation().entrySet()) {
                    list0.add("@" + ((Map.Entry)object0).getKey() + ':' + ((ReportLevel)((Map.Entry)object0).getValue()).getDescription());
                }
                return (String[])f0.build(list0).toArray(new String[0]);
            }
        });
        this.d = reportLevel0 == ReportLevel.IGNORE && reportLevel1 == ReportLevel.IGNORE && map0.isEmpty();
    }

    public Jsr305Settings(ReportLevel reportLevel0, ReportLevel reportLevel1, Map map0, int v, s s0) {
        if((v & 2) != 0) {
            reportLevel1 = null;
        }
        if((v & 4) != 0) {
            map0 = G0.emptyMap();
        }
        this(reportLevel0, reportLevel1, map0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Jsr305Settings)) {
            return false;
        }
        if(this.a != ((Jsr305Settings)object0).a) {
            return false;
        }
        return this.b == ((Jsr305Settings)object0).b ? A.areEqual(this.c, ((Jsr305Settings)object0).c) : false;
    }

    public final ReportLevel getGlobalLevel() {
        return this.a;
    }

    public final ReportLevel getMigrationLevel() {
        return this.b;
    }

    public final Map getUserDefinedLevelForSpecificAnnotation() {
        return this.c;
    }

    @Override
    public int hashCode() {
        int v = this.a.hashCode();
        return this.b == null ? this.c.hashCode() + v * 961 : this.c.hashCode() + (v * 0x1F + this.b.hashCode()) * 0x1F;
    }

    public final boolean isDisabled() {
        return this.d;
    }

    @Override
    public String toString() {
        return "Jsr305Settings(globalLevel=" + this.a + ", migrationLevel=" + this.b + ", userDefinedLevelForSpecificAnnotation=" + this.c + ')';
    }
}

