package N5;

import A3.b;
import M5.A1;
import M5.A;
import M5.B1;
import M5.C1;
import M5.D1;
import M5.E1;
import M5.F1;
import M5.I0;
import M5.J0;
import M5.K0;
import M5.L0;
import M5.M0;
import M5.N0;
import M5.Q0;
import M5.R0;
import M5.U0;
import M5.V0;
import M5.W0;
import M5.X0;
import M5.Y0;
import M5.b1;
import M5.c1;
import M5.d1;
import M5.e1;
import M5.f1;
import M5.h1;
import M5.i1;
import M5.k1;
import M5.l1;
import M5.m1;
import M5.n1;
import M5.o1;
import M5.p1;
import M5.q1;
import M5.r1;
import M5.s1;
import M5.x1;
import M5.y1;
import M5.z1;
import V5.a;
import X5.e;
import android.util.Base64;
import android.util.JsonReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import jeb.synthetic.TWR;

public final class c {
    public static final a a;

    static {
        c.a = new e().configureWith(A.CONFIG).ignoreNullValues(true).build();
    }

    public c() {
        super();
    }

    public static i1 a(JsonReader jsonReader0) {
        h1 h10 = i1.builder();
        jsonReader0.beginObject();
        while(jsonReader0.hasNext()) {
            String s = jsonReader0.nextName();
            s.getClass();
            switch(s) {
                case "file": {
                    h10.setFile(jsonReader0.nextString());
                    break;
                }
                case "importance": {
                    h10.setImportance(jsonReader0.nextInt());
                    break;
                }
                case "offset": {
                    h10.setOffset(jsonReader0.nextLong());
                    break;
                }
                case "pc": {
                    h10.setPc(jsonReader0.nextLong());
                    break;
                }
                case "symbol": {
                    h10.setSymbol(jsonReader0.nextString());
                    break;
                }
                default: {
                    jsonReader0.skipValue();
                }
            }
        }
        jsonReader0.endObject();
        return h10.build();
    }

    public J0 applicationExitInfoFromJson(String s) {
        J0 j00;
        try {
            JsonReader jsonReader0 = new JsonReader(new StringReader(s));
            try {
                j00 = c.c(jsonReader0);
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(jsonReader0, throwable0);
                throw throwable0;
            }
            jsonReader0.close();
            return j00;
        }
        catch(IllegalStateException illegalStateException0) {
            throw new IOException(illegalStateException0);
        }
    }

    public String applicationExitInfoToJson(J0 j00) {
        return ((X5.c)c.a).encode(j00);
    }

    public static M0 b(JsonReader jsonReader0) {
        L0 l00 = M0.builder();
        jsonReader0.beginObject();
        while(jsonReader0.hasNext()) {
            String s = jsonReader0.nextName();
            s.getClass();
            if(s.equals("key")) {
                l00.setKey(jsonReader0.nextString());
            }
            else if(s.equals("value")) {
                l00.setValue(jsonReader0.nextString());
            }
            else {
                jsonReader0.skipValue();
            }
        }
        jsonReader0.endObject();
        return l00.build();
    }

    public static J0 c(JsonReader jsonReader0) {
        I0 i00 = J0.builder();
        jsonReader0.beginObject();
        while(jsonReader0.hasNext()) {
            String s = jsonReader0.nextName();
            s.getClass();
            switch(s) {
                case "buildIdMappingForArch": {
                    i00.setBuildIdMappingForArch(c.d(jsonReader0, new b(25)));
                    break;
                }
                case "importance": {
                    i00.setImportance(jsonReader0.nextInt());
                    break;
                }
                case "pid": {
                    i00.setPid(jsonReader0.nextInt());
                    break;
                }
                case "processName": {
                    i00.setProcessName(jsonReader0.nextString());
                    break;
                }
                case "pss": {
                    i00.setPss(jsonReader0.nextLong());
                    break;
                }
                case "reasonCode": {
                    i00.setReasonCode(jsonReader0.nextInt());
                    break;
                }
                case "rss": {
                    i00.setRss(jsonReader0.nextLong());
                    break;
                }
                case "timestamp": {
                    i00.setTimestamp(jsonReader0.nextLong());
                    break;
                }
                case "traceFile": {
                    i00.setTraceFile(jsonReader0.nextString());
                    break;
                }
                default: {
                    jsonReader0.skipValue();
                }
            }
        }
        jsonReader0.endObject();
        return i00.build();
    }

    public static List d(JsonReader jsonReader0, N5.b b0) {
        ArrayList arrayList0 = new ArrayList();
        jsonReader0.beginArray();
        while(jsonReader0.hasNext()) {
            arrayList0.add(b0.parse(jsonReader0));
        }
        jsonReader0.endArray();
        return Collections.unmodifiableList(arrayList0);
    }

    public static z1 e(JsonReader jsonReader0) {
        o1 o10 = z1.builder();
        jsonReader0.beginObject();
        while(jsonReader0.hasNext()) {
            String s = jsonReader0.nextName();
            s.getClass();
            switch(s) {
                case "app": {
                    Y0 y00 = n1.builder();
                    jsonReader0.beginObject();
                    while(jsonReader0.hasNext()) {
                        String s3 = jsonReader0.nextName();
                        s3.getClass();
                        switch(s3) {
                            case "appProcessDetails": {
                                ArrayList arrayList0 = new ArrayList();
                                jsonReader0.beginArray();
                                while(jsonReader0.hasNext()) {
                                    arrayList0.add(c.g(jsonReader0));
                                }
                                jsonReader0.endArray();
                                y00.setAppProcessDetails(Collections.unmodifiableList(arrayList0));
                                break;
                            }
                            case "background": {
                                y00.setBackground(Boolean.valueOf(jsonReader0.nextBoolean()));
                                break;
                            }
                            case "currentProcessDetails": {
                                y00.setCurrentProcessDetails(c.g(jsonReader0));
                                break;
                            }
                            case "customAttributes": {
                                ArrayList arrayList2 = new ArrayList();
                                jsonReader0.beginArray();
                                while(jsonReader0.hasNext()) {
                                    arrayList2.add(c.b(jsonReader0));
                                }
                                jsonReader0.endArray();
                                y00.setCustomAttributes(Collections.unmodifiableList(arrayList2));
                                break;
                            }
                            case "execution": {
                                b1 b10 = k1.builder();
                                jsonReader0.beginObject();
                                while(jsonReader0.hasNext()) {
                                    String s4 = jsonReader0.nextName();
                                    s4.getClass();
                                    switch(s4) {
                                        case "appExitInfo": {
                                            b10.setAppExitInfo(c.c(jsonReader0));
                                            break;
                                        }
                                        case "binaries": {
                                            b10.setBinaries(c.d(jsonReader0, new b(29)));
                                            break;
                                        }
                                        case "exception": {
                                            b10.setException(c.f(jsonReader0));
                                            break;
                                        }
                                        case "signal": {
                                            e1 e10 = f1.builder();
                                            jsonReader0.beginObject();
                                            while(jsonReader0.hasNext()) {
                                                String s5 = jsonReader0.nextName();
                                                s5.getClass();
                                                switch(s5) {
                                                    case "address": {
                                                        e10.setAddress(jsonReader0.nextLong());
                                                        break;
                                                    }
                                                    case "code": {
                                                        e10.setCode(jsonReader0.nextString());
                                                        break;
                                                    }
                                                    case "name": {
                                                        e10.setName(jsonReader0.nextString());
                                                        break;
                                                    }
                                                    default: {
                                                        jsonReader0.skipValue();
                                                    }
                                                }
                                            }
                                            jsonReader0.endObject();
                                            b10.setSignal(e10.build());
                                            break;
                                        }
                                        case "threads": {
                                            b10.setThreads(c.d(jsonReader0, new b(28)));
                                            break;
                                        }
                                        default: {
                                            jsonReader0.skipValue();
                                        }
                                    }
                                }
                                jsonReader0.endObject();
                                y00.setExecution(b10.build());
                                break;
                            }
                            case "internalKeys": {
                                ArrayList arrayList1 = new ArrayList();
                                jsonReader0.beginArray();
                                while(jsonReader0.hasNext()) {
                                    arrayList1.add(c.b(jsonReader0));
                                }
                                jsonReader0.endArray();
                                y00.setInternalKeys(Collections.unmodifiableList(arrayList1));
                                break;
                            }
                            case "uiOrientation": {
                                y00.setUiOrientation(jsonReader0.nextInt());
                                break;
                            }
                            default: {
                                jsonReader0.skipValue();
                            }
                        }
                    }
                    jsonReader0.endObject();
                    o10.setApp(y00.build());
                    break;
                }
                case "device": {
                    p1 p10 = q1.builder();
                    jsonReader0.beginObject();
                    while(jsonReader0.hasNext()) {
                        String s1 = jsonReader0.nextName();
                        s1.getClass();
                        switch(s1) {
                            case "batteryLevel": {
                                p10.setBatteryLevel(jsonReader0.nextDouble());
                                break;
                            }
                            case "batteryVelocity": {
                                p10.setBatteryVelocity(jsonReader0.nextInt());
                                break;
                            }
                            case "diskUsed": {
                                p10.setDiskUsed(jsonReader0.nextLong());
                                break;
                            }
                            case "orientation": {
                                p10.setOrientation(jsonReader0.nextInt());
                                break;
                            }
                            case "proximityOn": {
                                p10.setProximityOn(jsonReader0.nextBoolean());
                                break;
                            }
                            case "ramUsed": {
                                p10.setRamUsed(jsonReader0.nextLong());
                                break;
                            }
                            default: {
                                jsonReader0.skipValue();
                            }
                        }
                    }
                    jsonReader0.endObject();
                    o10.setDevice(p10.build());
                    break;
                }
                case "log": {
                    r1 r10 = s1.builder();
                    jsonReader0.beginObject();
                    while(jsonReader0.hasNext()) {
                        if(jsonReader0.nextName().equals("content")) {
                            r10.setContent(jsonReader0.nextString());
                        }
                        else {
                            jsonReader0.skipValue();
                        }
                    }
                    jsonReader0.endObject();
                    o10.setLog(r10.build());
                    break;
                }
                case "rollouts": {
                    x1 x10 = y1.builder();
                    jsonReader0.beginObject();
                    while(jsonReader0.hasNext()) {
                        String s2 = jsonReader0.nextName();
                        s2.getClass();
                        if(s2.equals("assignments")) {
                            x10.setRolloutAssignments(c.d(jsonReader0, new b(27)));
                        }
                        else {
                            jsonReader0.skipValue();
                        }
                    }
                    jsonReader0.endObject();
                    o10.setRollouts(x10.build());
                    break;
                }
                case "timestamp": {
                    o10.setTimestamp(jsonReader0.nextLong());
                    break;
                }
                case "type": {
                    o10.setType(jsonReader0.nextString());
                    break;
                }
                default: {
                    jsonReader0.skipValue();
                }
            }
        }
        jsonReader0.endObject();
        return o10.build();
    }

    public z1 eventFromJson(String s) {
        z1 z10;
        try {
            JsonReader jsonReader0 = new JsonReader(new StringReader(s));
            try {
                z10 = c.e(jsonReader0);
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(jsonReader0, throwable0);
                throw throwable0;
            }
            jsonReader0.close();
            return z10;
        }
        catch(IllegalStateException illegalStateException0) {
            throw new IOException(illegalStateException0);
        }
    }

    public String eventToJson(z1 z10) {
        return ((X5.c)c.a).encode(z10);
    }

    public static d1 f(JsonReader jsonReader0) {
        c1 c10 = d1.builder();
        jsonReader0.beginObject();
        while(jsonReader0.hasNext()) {
            String s = jsonReader0.nextName();
            s.getClass();
            switch(s) {
                case "causedBy": {
                    c10.setCausedBy(c.f(jsonReader0));
                    break;
                }
                case "frames": {
                    ArrayList arrayList0 = new ArrayList();
                    jsonReader0.beginArray();
                    while(jsonReader0.hasNext()) {
                        arrayList0.add(c.a(jsonReader0));
                    }
                    jsonReader0.endArray();
                    c10.setFrames(Collections.unmodifiableList(arrayList0));
                    break;
                }
                case "overflowCount": {
                    c10.setOverflowCount(jsonReader0.nextInt());
                    break;
                }
                case "reason": {
                    c10.setReason(jsonReader0.nextString());
                    break;
                }
                case "type": {
                    c10.setType(jsonReader0.nextString());
                    break;
                }
                default: {
                    jsonReader0.skipValue();
                }
            }
        }
        jsonReader0.endObject();
        return c10.build();
    }

    public static m1 g(JsonReader jsonReader0) {
        l1 l10 = m1.builder();
        jsonReader0.beginObject();
        while(jsonReader0.hasNext()) {
            String s = jsonReader0.nextName();
            s.getClass();
            switch(s) {
                case "defaultProcess": {
                    l10.setDefaultProcess(jsonReader0.nextBoolean());
                    break;
                }
                case "importance": {
                    l10.setImportance(jsonReader0.nextInt());
                    break;
                }
                case "pid": {
                    l10.setPid(jsonReader0.nextInt());
                    break;
                }
                case "processName": {
                    l10.setProcessName(jsonReader0.nextString());
                    break;
                }
                default: {
                    jsonReader0.skipValue();
                }
            }
        }
        jsonReader0.endObject();
        return l10.build();
    }

    public static F1 h(JsonReader jsonReader0) {
        V0 v00;
        K0 k00 = F1.builder();
        jsonReader0.beginObject();
        while(jsonReader0.hasNext()) {
            String s = jsonReader0.nextName();
            s.getClass();
        alab1:
            switch(s) {
                case "appExitInfo": {
                    k00.setAppExitInfo(c.c(jsonReader0));
                    continue;
                }
                case "appQualitySessionId": {
                    k00.setAppQualitySessionId(jsonReader0.nextString());
                    continue;
                }
                case "buildVersion": {
                    k00.setBuildVersion(jsonReader0.nextString());
                    continue;
                }
                case "displayVersion": {
                    k00.setDisplayVersion(jsonReader0.nextString());
                    continue;
                }
                case "firebaseInstallationId": {
                    k00.setFirebaseInstallationId(jsonReader0.nextString());
                    continue;
                }
                case "gmpAppId": {
                    k00.setGmpAppId(jsonReader0.nextString());
                    continue;
                }
                case "installationUuid": {
                    k00.setInstallationUuid(jsonReader0.nextString());
                    continue;
                }
                case "ndkPayload": {
                    N0 n00 = Q0.builder();
                    jsonReader0.beginObject();
                    while(jsonReader0.hasNext()) {
                        String s1 = jsonReader0.nextName();
                        s1.getClass();
                        if(s1.equals("files")) {
                            n00.setFiles(c.d(jsonReader0, new b(26)));
                        }
                        else if(s1.equals("orgId")) {
                            n00.setOrgId(jsonReader0.nextString());
                        }
                        else {
                            jsonReader0.skipValue();
                        }
                    }
                    jsonReader0.endObject();
                    k00.setNdkPayload(n00.build());
                    continue;
                }
                case "platform": {
                    k00.setPlatform(jsonReader0.nextInt());
                    continue;
                }
                case "sdkVersion": {
                    k00.setSdkVersion(jsonReader0.nextString());
                    continue;
                }
                case "session": {
                    v00 = E1.builder();
                    jsonReader0.beginObject();
                    while(true) {
                        if(!jsonReader0.hasNext()) {
                            break alab1;
                        }
                        String s2 = jsonReader0.nextName();
                        s2.getClass();
                        switch(s2) {
                            case "app": {
                                R0 r00 = U0.builder();
                                jsonReader0.beginObject();
                                while(jsonReader0.hasNext()) {
                                    String s5 = jsonReader0.nextName();
                                    s5.getClass();
                                    switch(s5) {
                                        case "developmentPlatform": {
                                            r00.setDevelopmentPlatform(jsonReader0.nextString());
                                            break;
                                        }
                                        case "developmentPlatformVersion": {
                                            r00.setDevelopmentPlatformVersion(jsonReader0.nextString());
                                            break;
                                        }
                                        case "displayVersion": {
                                            r00.setDisplayVersion(jsonReader0.nextString());
                                            break;
                                        }
                                        case "identifier": {
                                            r00.setIdentifier(jsonReader0.nextString());
                                            break;
                                        }
                                        case "installationUuid": {
                                            r00.setInstallationUuid(jsonReader0.nextString());
                                            break;
                                        }
                                        case "version": {
                                            r00.setVersion(jsonReader0.nextString());
                                            break;
                                        }
                                        default: {
                                            jsonReader0.skipValue();
                                        }
                                    }
                                }
                                jsonReader0.endObject();
                                v00.setApp(r00.build());
                                break;
                            }
                            case "appQualitySessionId": {
                                v00.setAppQualitySessionId(jsonReader0.nextString());
                                break;
                            }
                            case "crashed": {
                                v00.setCrashed(jsonReader0.nextBoolean());
                                break;
                            }
                            case "device": {
                                W0 w00 = X0.builder();
                                jsonReader0.beginObject();
                                while(jsonReader0.hasNext()) {
                                    String s3 = jsonReader0.nextName();
                                    s3.getClass();
                                    switch(s3) {
                                        case "arch": {
                                            w00.setArch(jsonReader0.nextInt());
                                            break;
                                        }
                                        case "cores": {
                                            w00.setCores(jsonReader0.nextInt());
                                            break;
                                        }
                                        case "diskSpace": {
                                            w00.setDiskSpace(jsonReader0.nextLong());
                                            break;
                                        }
                                        case "manufacturer": {
                                            w00.setManufacturer(jsonReader0.nextString());
                                            break;
                                        }
                                        case "model": {
                                            w00.setModel(jsonReader0.nextString());
                                            break;
                                        }
                                        case "modelClass": {
                                            w00.setModelClass(jsonReader0.nextString());
                                            break;
                                        }
                                        case "ram": {
                                            w00.setRam(jsonReader0.nextLong());
                                            break;
                                        }
                                        case "simulator": {
                                            w00.setSimulator(jsonReader0.nextBoolean());
                                            break;
                                        }
                                        case "state": {
                                            w00.setState(jsonReader0.nextInt());
                                            break;
                                        }
                                        default: {
                                            jsonReader0.skipValue();
                                        }
                                    }
                                }
                                jsonReader0.endObject();
                                v00.setDevice(w00.build());
                                break;
                            }
                            case "endedAt": {
                                v00.setEndedAt(jsonReader0.nextLong());
                                break;
                            }
                            case "events": {
                                ArrayList arrayList0 = new ArrayList();
                                jsonReader0.beginArray();
                                while(jsonReader0.hasNext()) {
                                    arrayList0.add(c.e(jsonReader0));
                                }
                                jsonReader0.endArray();
                                v00.setEvents(Collections.unmodifiableList(arrayList0));
                                break;
                            }
                            case "generator": {
                                v00.setGenerator(jsonReader0.nextString());
                                break;
                            }
                            case "generatorType": {
                                v00.setGeneratorType(jsonReader0.nextInt());
                                break;
                            }
                            case "identifier": {
                                v00.setIdentifierFromUtf8Bytes(Base64.decode(jsonReader0.nextString(), 2));
                                break;
                            }
                            case "os": {
                                A1 a10 = B1.builder();
                                jsonReader0.beginObject();
                                while(jsonReader0.hasNext()) {
                                    String s4 = jsonReader0.nextName();
                                    s4.getClass();
                                    switch(s4) {
                                        case "buildVersion": {
                                            a10.setBuildVersion(jsonReader0.nextString());
                                            break;
                                        }
                                        case "jailbroken": {
                                            a10.setJailbroken(jsonReader0.nextBoolean());
                                            break;
                                        }
                                        case "platform": {
                                            a10.setPlatform(jsonReader0.nextInt());
                                            break;
                                        }
                                        case "version": {
                                            a10.setVersion(jsonReader0.nextString());
                                            break;
                                        }
                                        default: {
                                            jsonReader0.skipValue();
                                        }
                                    }
                                }
                                jsonReader0.endObject();
                                v00.setOs(a10.build());
                                break;
                            }
                            case "startedAt": {
                                v00.setStartedAt(jsonReader0.nextLong());
                                break;
                            }
                            case "user": {
                                C1 c10 = D1.builder();
                                jsonReader0.beginObject();
                                while(jsonReader0.hasNext()) {
                                    if(jsonReader0.nextName().equals("identifier")) {
                                        c10.setIdentifier(jsonReader0.nextString());
                                    }
                                    else {
                                        jsonReader0.skipValue();
                                    }
                                }
                                jsonReader0.endObject();
                                v00.setUser(c10.build());
                                break;
                            }
                            default: {
                                jsonReader0.skipValue();
                            }
                        }
                    }
                }
                default: {
                    jsonReader0.skipValue();
                    continue;
                }
            }
            jsonReader0.endObject();
            k00.setSession(v00.build());
        }
        jsonReader0.endObject();
        return k00.build();
    }

    public F1 reportFromJson(String s) {
        F1 f10;
        try {
            JsonReader jsonReader0 = new JsonReader(new StringReader(s));
            try {
                f10 = c.h(jsonReader0);
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(jsonReader0, throwable0);
                throw throwable0;
            }
            jsonReader0.close();
            return f10;
        }
        catch(IllegalStateException illegalStateException0) {
            throw new IOException(illegalStateException0);
        }
    }

    public String reportToJson(F1 f10) {
        return ((X5.c)c.a).encode(f10);
    }
}

