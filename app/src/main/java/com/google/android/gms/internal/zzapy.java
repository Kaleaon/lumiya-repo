package com.google.android.gms.internal;

import com.google.common.logging.nano.Vr;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;

/* JADX INFO: loaded from: classes3.dex */
public class zzapy implements Closeable {
    private static final char[] bnX = ")]}'\n".toCharArray();
    private long bod;
    private int boe;
    private String bof;
    private int boh;
    private String[] boi;
    private int[] boj;
    private final Reader in;
    private boolean bnY = false;
    private final char[] bnZ = new char[1024];
    private int pos = 0;
    private int limit = 0;
    private int boa = 0;
    private int bob = 0;
    private int boc = 0;
    private int[] bog = new int[32];

    static {
        zzapd.blQ = new zzapd() { // from class: com.google.android.gms.internal.zzapy.1
            @Override // com.google.android.gms.internal.zzapd
            public void zzi(zzapy zzapyVar) throws IOException {
                if (zzapyVar instanceof zzapo) {
                    ((zzapo) zzapyVar).bq();
                    return;
                }
                int iBA = zzapyVar.boc;
                if (iBA == 0) {
                    iBA = zzapyVar.bA();
                }
                if (iBA == 13) {
                    zzapyVar.boc = 9;
                    return;
                }
                if (iBA == 12) {
                    zzapyVar.boc = 8;
                    return;
                }
                if (iBA == 14) {
                    zzapyVar.boc = 10;
                    return;
                }
                String strValueOf = String.valueOf(zzapyVar.bn());
                int lineNumber = zzapyVar.getLineNumber();
                int columnNumber = zzapyVar.getColumnNumber();
                String path = zzapyVar.getPath();
                throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 70 + String.valueOf(path).length()).append("Expected a name but was ").append(strValueOf).append(" ").append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
            }
        };
    }

    public zzapy(Reader reader) {
        this.boh = 0;
        int[] iArr = this.bog;
        int i = this.boh;
        this.boh = i + 1;
        iArr[i] = 6;
        this.boi = new String[32];
        this.boj = new int[32];
        if (reader == null) {
            throw new NullPointerException("in == null");
        }
        this.in = reader;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int bA() throws IOException {
        int i = this.bog[this.boh - 1];
        if (i == 1) {
            this.bog[this.boh - 1] = 2;
        } else if (i == 2) {
            switch (zzdg(true)) {
                case 44:
                    break;
                case 59:
                    bF();
                    break;
                case 93:
                    this.boc = 4;
                    return 4;
                default:
                    throw zzuv("Unterminated array");
            }
        } else {
            if (i == 3 || i == 5) {
                this.bog[this.boh - 1] = 4;
                if (i == 5) {
                    switch (zzdg(true)) {
                        case 44:
                            break;
                        case 59:
                            bF();
                            break;
                        case Vr.VREvent.VrCore.ErrorCode.CONTROLLER_BATTERY_READ_FAILED /* 125 */:
                            this.boc = 2;
                            return 2;
                        default:
                            throw zzuv("Unterminated object");
                    }
                }
                int iZzdg = zzdg(true);
                switch (iZzdg) {
                    case 34:
                        this.boc = 13;
                        return 13;
                    case 39:
                        bF();
                        this.boc = 12;
                        return 12;
                    case Vr.VREvent.VrCore.ErrorCode.CONTROLLER_BATTERY_READ_FAILED /* 125 */:
                        if (i == 5) {
                            throw zzuv("Expected name");
                        }
                        this.boc = 2;
                        return 2;
                    default:
                        bF();
                        this.pos--;
                        if (!zze((char) iZzdg)) {
                            throw zzuv("Expected name");
                        }
                        this.boc = 14;
                        return 14;
                }
            }
            if (i == 4) {
                this.bog[this.boh - 1] = 5;
                switch (zzdg(true)) {
                    case 58:
                        break;
                    case 59:
                    case 60:
                    default:
                        throw zzuv("Expected ':'");
                    case 61:
                        bF();
                        if ((this.pos < this.limit || zzagx(1)) && this.bnZ[this.pos] == '>') {
                            this.pos++;
                        }
                        break;
                }
            } else if (i == 6) {
                if (this.bnY) {
                    bI();
                }
                this.bog[this.boh - 1] = 7;
            } else if (i == 7) {
                if (zzdg(false) == -1) {
                    this.boc = 17;
                    return 17;
                }
                bF();
                this.pos--;
            } else if (i == 8) {
                throw new IllegalStateException("JsonReader is closed");
            }
        }
        switch (zzdg(true)) {
            case 34:
                if (this.boh == 1) {
                    bF();
                }
                this.boc = 9;
                return 9;
            case 39:
                bF();
                this.boc = 8;
                return 8;
            case 44:
            case 59:
                break;
            case 91:
                this.boc = 3;
                return 3;
            case 93:
                if (i == 1) {
                    this.boc = 4;
                    return 4;
                }
                break;
            case Vr.VREvent.VrCore.ErrorCode.CONTROLLER_GATT_CHARACTERISTIC_NOT_FOUND /* 123 */:
                this.boc = 1;
                return 1;
            default:
                this.pos--;
                if (this.boh == 1) {
                    bF();
                }
                int iBB = bB();
                if (iBB != 0) {
                    return iBB;
                }
                int iBC = bC();
                if (iBC != 0) {
                    return iBC;
                }
                if (!zze(this.bnZ[this.pos])) {
                    throw zzuv("Expected value");
                }
                bF();
                this.boc = 10;
                return 10;
        }
        if (i != 1 && i != 2) {
            throw zzuv("Unexpected value");
        }
        bF();
        this.pos--;
        this.boc = 7;
        return 7;
    }

    private int bB() throws IOException {
        String str;
        String str2;
        int i;
        char c = this.bnZ[this.pos];
        if (c == 't' || c == 'T') {
            str = "true";
            str2 = "TRUE";
            i = 5;
        } else if (c == 'f' || c == 'F') {
            str = "false";
            str2 = "FALSE";
            i = 6;
        } else {
            if (c != 'n' && c != 'N') {
                return 0;
            }
            str = "null";
            str2 = "NULL";
            i = 7;
        }
        int length = str.length();
        for (int i2 = 1; i2 < length; i2++) {
            if (this.pos + i2 >= this.limit && !zzagx(i2 + 1)) {
                return 0;
            }
            char c2 = this.bnZ[this.pos + i2];
            if (c2 != str.charAt(i2) && c2 != str2.charAt(i2)) {
                return 0;
            }
        }
        if ((this.pos + length < this.limit || zzagx(length + 1)) && zze(this.bnZ[this.pos + length])) {
            return 0;
        }
        this.pos += length;
        this.boc = i;
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x0054 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:90:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0089 A[SYNTHETIC] */
    private int bC() throws IOException {
        char c;
        char c2;
        boolean z;
        boolean z2;
        char[] cArr = this.bnZ;
        int i = this.pos;
        long j = 0;
        boolean z3 = false;
        boolean z4 = true;
        char c3 = 0;
        int i2 = 0;
        int i3 = this.limit;
        int i4 = i;
        while (true) {
            if (i4 + i2 != i3) {
                c = cArr[i4 + i2];
                switch (c) {
                    case '+':
                        if (c3 == 5) {
                            return 0;
                        }
                        c2 = 6;
                        z = z4;
                        z2 = z3;
                        continue;
                        continue;
                        i2++;
                        z3 = z2;
                        z4 = z;
                        c3 = c2;
                        break;
                        break;
                    case '-':
                        if (c3 == 0) {
                            c2 = 1;
                            boolean z5 = z4;
                            z2 = true;
                            z = z5;
                            continue;
                            continue;
                        } else {
                            if (c3 == 5) {
                                return 0;
                            }
                            c2 = 6;
                            z = z4;
                            z2 = z3;
                        }
                        i2++;
                        z3 = z2;
                        z4 = z;
                        c3 = c2;
                        break;
                    case '.':
                        if (c3 == 2) {
                            return 0;
                        }
                        c2 = 3;
                        z = z4;
                        z2 = z3;
                        continue;
                        continue;
                        i2++;
                        z3 = z2;
                        z4 = z;
                        c3 = c2;
                        break;
                        break;
                    case 'E':
                    case 'e':
                        if (c3 == 2 && c3 != 4) {
                            return 0;
                        }
                        c2 = 5;
                        z = z4;
                        z2 = z3;
                        continue;
                        continue;
                        i2++;
                        z3 = z2;
                        z4 = z;
                        c3 = c2;
                        break;
                        break;
                    default:
                        if (c < '0' && c <= '9') {
                            if (c3 == 1 || c3 == 0) {
                                j = -(c - '0');
                                c2 = 2;
                                z = z4;
                                z2 = z3;
                            } else if (c3 == 2) {
                                if (j == 0) {
                                    return 0;
                                }
                                long j2 = (10 * j) - ((long) (c - '0'));
                                boolean z6 = (j > -922337203685477580L || (j == -922337203685477580L && j2 < j)) & z4;
                                z2 = z3;
                                j = j2;
                                char c4 = c3;
                                z = z6;
                                c2 = c4;
                            } else if (c3 == 3) {
                                c2 = 4;
                                z = z4;
                                z2 = z3;
                            } else if (c3 == 5 || c3 == 6) {
                                c2 = 7;
                                z = z4;
                                z2 = z3;
                            } else {
                                c2 = c3;
                                z = z4;
                                z2 = z3;
                            }
                            i2++;
                            z3 = z2;
                            z4 = z;
                            c3 = c2;
                        } else if (zze(c)) {
                            return 0;
                        }
                        break;
                }
            } else {
                if (i2 == cArr.length) {
                    return 0;
                }
                if (zzagx(i2 + 1)) {
                    i4 = this.pos;
                    i3 = this.limit;
                    c = cArr[i4 + i2];
                    switch (c) {
                        case '+':
                            if (c3 == 5) {
                                return 0;
                            }
                            c2 = 6;
                            z = z4;
                            z2 = z3;
                            continue;
                            continue;
                            i2++;
                            z3 = z2;
                            z4 = z;
                            c3 = c2;
                            break;
                            break;
                        case '-':
                            if (c3 == 0) {
                                c2 = 1;
                                boolean z7 = z4;
                                z2 = true;
                                z = z7;
                                continue;
                                continue;
                            } else {
                                if (c3 == 5) {
                                    return 0;
                                }
                                c2 = 6;
                                z = z4;
                                z2 = z3;
                            }
                            i2++;
                            z3 = z2;
                            z4 = z;
                            c3 = c2;
                            break;
                        case '.':
                            if (c3 == 2) {
                                return 0;
                            }
                            c2 = 3;
                            z = z4;
                            z2 = z3;
                            continue;
                            continue;
                            i2++;
                            z3 = z2;
                            z4 = z;
                            c3 = c2;
                            break;
                            break;
                        case 'E':
                        case 'e':
                            if (c3 == 2) {
                            }
                            c2 = 5;
                            z = z4;
                            z2 = z3;
                            continue;
                            continue;
                            i2++;
                            z3 = z2;
                            z4 = z;
                            c3 = c2;
                            break;
                        default:
                            if (c < '0') {
                            }
                            if (zze(c)) {
                                return 0;
                            }
                            break;
                    }
                }
            }
        }
        if (c3 == 2 && z4 && (j != Long.MIN_VALUE || z3)) {
            if (!z3) {
                j = -j;
            }
            this.bod = j;
            this.pos += i2;
            this.boc = 15;
            return 15;
        }
        if (c3 != 2 && c3 != 4 && c3 != 7) {
            return 0;
        }
        this.boe = i2;
        this.boc = 16;
        return 16;
    }

    private String bD() throws IOException {
        String string;
        StringBuilder sb = null;
        int i = 0;
        while (true) {
            if (this.pos + i < this.limit) {
                switch (this.bnZ[this.pos + i]) {
                    case '\t':
                    case '\n':
                    case '\f':
                    case '\r':
                    case ' ':
                    case ',':
                    case ':':
                    case '[':
                    case ']':
                    case Vr.VREvent.VrCore.ErrorCode.CONTROLLER_GATT_CHARACTERISTIC_NOT_FOUND /* 123 */:
                    case Vr.VREvent.VrCore.ErrorCode.CONTROLLER_BATTERY_READ_FAILED /* 125 */:
                        break;
                    case '#':
                    case '/':
                    case ';':
                    case '=':
                    case '\\':
                        bF();
                        break;
                    default:
                        i++;
                        continue;
                }
            } else if (i >= this.bnZ.length) {
                if (sb == null) {
                    sb = new StringBuilder();
                }
                sb.append(this.bnZ, this.pos, i);
                this.pos = i + this.pos;
                if (zzagx(1)) {
                    i = 0;
                } else {
                    i = 0;
                }
            } else if (zzagx(i + 1)) {
            }
        }
        if (sb == null) {
            string = new String(this.bnZ, this.pos, i);
        } else {
            sb.append(this.bnZ, this.pos, i);
            string = sb.toString();
        }
        this.pos = i + this.pos;
        return string;
    }

    private void bE() throws IOException {
        do {
            int i = 0;
            while (this.pos + i < this.limit) {
                switch (this.bnZ[this.pos + i]) {
                    case '\t':
                    case '\n':
                    case '\f':
                    case '\r':
                    case ' ':
                    case ',':
                    case ':':
                    case '[':
                    case ']':
                    case Vr.VREvent.VrCore.ErrorCode.CONTROLLER_GATT_CHARACTERISTIC_NOT_FOUND /* 123 */:
                    case Vr.VREvent.VrCore.ErrorCode.CONTROLLER_BATTERY_READ_FAILED /* 125 */:
                        break;
                    case '#':
                    case '/':
                    case ';':
                    case '=':
                    case '\\':
                        bF();
                        break;
                    default:
                        i++;
                        break;
                }
                this.pos = i + this.pos;
                return;
            }
            this.pos = i + this.pos;
        } while (zzagx(1));
    }

    private void bF() throws IOException {
        if (!this.bnY) {
            throw zzuv("Use JsonReader.setLenient(true) to accept malformed JSON");
        }
    }

    private void bG() throws IOException {
        char c;
        do {
            if (this.pos >= this.limit && !zzagx(1)) {
                return;
            }
            char[] cArr = this.bnZ;
            int i = this.pos;
            this.pos = i + 1;
            c = cArr[i];
            if (c == '\n') {
                this.boa++;
                this.bob = this.pos;
                return;
            }
        } while (c != '\r');
    }

    private char bH() throws IOException {
        int i;
        if (this.pos == this.limit && !zzagx(1)) {
            throw zzuv("Unterminated escape sequence");
        }
        char[] cArr = this.bnZ;
        int i2 = this.pos;
        this.pos = i2 + 1;
        char c = cArr[i2];
        switch (c) {
            case '\n':
                this.boa++;
                this.bob = this.pos;
                return c;
            case 'b':
                return '\b';
            case 'f':
                return '\f';
            case 'n':
                return '\n';
            case 'r':
                return '\r';
            case 't':
                return '\t';
            case 'u':
                if (this.pos + 4 > this.limit && !zzagx(4)) {
                    throw zzuv("Unterminated escape sequence");
                }
                int i3 = this.pos;
                int i4 = i3 + 4;
                char c2 = 0;
                for (int i5 = i3; i5 < i4; i5++) {
                    char c3 = this.bnZ[i5];
                    char c4 = (char) (c2 << 4);
                    if (c3 >= '0' && c3 <= '9') {
                        i = c3 - '0';
                    } else if (c3 >= 'a' && c3 <= 'f') {
                        i = (c3 - 'a') + 10;
                    } else {
                        if (c3 < 'A' || c3 > 'F') {
                            String strValueOf = String.valueOf(new String(this.bnZ, this.pos, 4));
                            throw new NumberFormatException(strValueOf.length() != 0 ? "\\u".concat(strValueOf) : new String("\\u"));
                        }
                        i = (c3 - 'A') + 10;
                    }
                    c2 = (char) (c4 + i);
                }
                this.pos += 4;
                return c2;
            default:
                return c;
        }
    }

    private void bI() throws IOException {
        zzdg(true);
        this.pos--;
        if (this.pos + bnX.length <= this.limit || zzagx(bnX.length)) {
            for (int i = 0; i < bnX.length; i++) {
                if (this.bnZ[this.pos + i] != bnX[i]) {
                    return;
                }
            }
            this.pos += bnX.length;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getColumnNumber() {
        return (this.pos - this.bob) + 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLineNumber() {
        return this.boa + 1;
    }

    private void zzagw(int i) {
        if (this.boh == this.bog.length) {
            int[] iArr = new int[this.boh * 2];
            int[] iArr2 = new int[this.boh * 2];
            String[] strArr = new String[this.boh * 2];
            System.arraycopy(this.bog, 0, iArr, 0, this.boh);
            System.arraycopy(this.boj, 0, iArr2, 0, this.boh);
            System.arraycopy(this.boi, 0, strArr, 0, this.boh);
            this.bog = iArr;
            this.boj = iArr2;
            this.boi = strArr;
        }
        int[] iArr3 = this.bog;
        int i2 = this.boh;
        this.boh = i2 + 1;
        iArr3[i2] = i;
    }

    private boolean zzagx(int i) throws IOException {
        char[] cArr = this.bnZ;
        this.bob -= this.pos;
        if (this.limit != this.pos) {
            this.limit -= this.pos;
            System.arraycopy(cArr, this.pos, cArr, 0, this.limit);
        } else {
            this.limit = 0;
        }
        this.pos = 0;
        do {
            int i2 = this.in.read(cArr, this.limit, cArr.length - this.limit);
            if (i2 == -1) {
                return false;
            }
            this.limit = i2 + this.limit;
            if (this.boa == 0 && this.bob == 0 && this.limit > 0 && cArr[0] == 65279) {
                this.pos++;
                this.bob++;
                i++;
            }
        } while (this.limit < i);
        return true;
    }

    private int zzdg(boolean z) throws IOException {
        char[] cArr = this.bnZ;
        int i = this.pos;
        int i2 = this.limit;
        while (true) {
            if (i == i2) {
                this.pos = i;
                if (!zzagx(1)) {
                    if (!z) {
                        return -1;
                    }
                    String strValueOf = String.valueOf("End of input at line ");
                    throw new EOFException(new StringBuilder(String.valueOf(strValueOf).length() + 30).append(strValueOf).append(getLineNumber()).append(" column ").append(getColumnNumber()).toString());
                }
                i = this.pos;
                i2 = this.limit;
            }
            int i3 = i + 1;
            char c = cArr[i];
            if (c == '\n') {
                this.boa++;
                this.bob = i3;
                i = i3;
            } else if (c == ' ' || c == '\r') {
                i = i3;
            } else if (c == '\t') {
                i = i3;
            } else if (c == '/') {
                this.pos = i3;
                if (i3 == i2) {
                    this.pos--;
                    boolean zZzagx = zzagx(2);
                    this.pos++;
                    if (!zZzagx) {
                        return c;
                    }
                }
                bF();
                switch (cArr[this.pos]) {
                    case '*':
                        this.pos++;
                        if (!zzuu("*/")) {
                            throw zzuv("Unterminated comment");
                        }
                        i = this.pos + 2;
                        i2 = this.limit;
                        break;
                        break;
                    case '/':
                        this.pos++;
                        bG();
                        i = this.pos;
                        i2 = this.limit;
                        break;
                    default:
                        return c;
                }
            } else {
                if (c != '#') {
                    this.pos = i3;
                    return c;
                }
                this.pos = i3;
                bF();
                bG();
                i = this.pos;
                i2 = this.limit;
            }
        }
    }

    private boolean zze(char c) throws IOException {
        switch (c) {
            case '#':
            case '/':
            case ';':
            case '=':
            case '\\':
                bF();
            case '\t':
            case '\n':
            case '\f':
            case '\r':
            case ' ':
            case ',':
            case ':':
            case '[':
            case ']':
            case Vr.VREvent.VrCore.ErrorCode.CONTROLLER_GATT_CHARACTERISTIC_NOT_FOUND /* 123 */:
            case Vr.VREvent.VrCore.ErrorCode.CONTROLLER_BATTERY_READ_FAILED /* 125 */:
                return false;
            default:
                return true;
        }
    }

    private String zzf(char c) throws IOException {
        char[] cArr = this.bnZ;
        StringBuilder sb = new StringBuilder();
        do {
            int i = this.pos;
            int i2 = this.limit;
            int i3 = i;
            while (i3 < i2) {
                int i4 = i3 + 1;
                char c2 = cArr[i3];
                if (c2 == c) {
                    this.pos = i4;
                    sb.append(cArr, i, (i4 - i) - 1);
                    return sb.toString();
                }
                if (c2 == '\\') {
                    this.pos = i4;
                    sb.append(cArr, i, (i4 - i) - 1);
                    sb.append(bH());
                    i = this.pos;
                    i2 = this.limit;
                    i4 = i;
                } else if (c2 == '\n') {
                    this.boa++;
                    this.bob = i4;
                }
                i3 = i4;
            }
            sb.append(cArr, i, i3 - i);
            this.pos = i3;
        } while (zzagx(1));
        throw zzuv("Unterminated string");
    }

    private void zzg(char c) throws IOException {
        char[] cArr = this.bnZ;
        do {
            int i = this.pos;
            int i2 = this.limit;
            int i3 = i;
            while (i3 < i2) {
                int i4 = i3 + 1;
                char c2 = cArr[i3];
                if (c2 == c) {
                    this.pos = i4;
                    return;
                }
                if (c2 == '\\') {
                    this.pos = i4;
                    bH();
                    i4 = this.pos;
                    i2 = this.limit;
                } else if (c2 == '\n') {
                    this.boa++;
                    this.bob = i4;
                }
                i3 = i4;
            }
            this.pos = i3;
        } while (zzagx(1));
        throw zzuv("Unterminated string");
    }

    private boolean zzuu(String str) throws IOException {
        while (true) {
            if (this.pos + str.length() > this.limit && !zzagx(str.length())) {
                return false;
            }
            if (this.bnZ[this.pos] != '\n') {
                for (int i = 0; i < str.length(); i++) {
                    if (this.bnZ[this.pos + i] == str.charAt(i)) {
                    }
                }
                return true;
            }
            this.boa++;
            this.bob = this.pos + 1;
            this.pos++;
        }
    }

    private IOException zzuv(String str) throws IOException {
        int lineNumber = getLineNumber();
        int columnNumber = getColumnNumber();
        String path = getPath();
        throw new zzaqb(new StringBuilder(String.valueOf(str).length() + 45 + String.valueOf(path).length()).append(str).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
    }

    public void beginArray() throws IOException {
        int iBA = this.boc;
        if (iBA == 0) {
            iBA = bA();
        }
        if (iBA == 3) {
            zzagw(1);
            this.boj[this.boh - 1] = 0;
            this.boc = 0;
        } else {
            String strValueOf = String.valueOf(bn());
            int lineNumber = getLineNumber();
            int columnNumber = getColumnNumber();
            String path = getPath();
            throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 74 + String.valueOf(path).length()).append("Expected BEGIN_ARRAY but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
        }
    }

    public void beginObject() throws IOException {
        int iBA = this.boc;
        if (iBA == 0) {
            iBA = bA();
        }
        if (iBA == 1) {
            zzagw(3);
            this.boc = 0;
        } else {
            String strValueOf = String.valueOf(bn());
            int lineNumber = getLineNumber();
            int columnNumber = getColumnNumber();
            String path = getPath();
            throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 75 + String.valueOf(path).length()).append("Expected BEGIN_OBJECT but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
        }
    }

    public zzapz bn() throws IOException {
        int iBA = this.boc;
        if (iBA == 0) {
            iBA = bA();
        }
        switch (iBA) {
            case 1:
                return zzapz.BEGIN_OBJECT;
            case 2:
                return zzapz.END_OBJECT;
            case 3:
                return zzapz.BEGIN_ARRAY;
            case 4:
                return zzapz.END_ARRAY;
            case 5:
            case 6:
                return zzapz.BOOLEAN;
            case 7:
                return zzapz.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return zzapz.STRING;
            case 12:
            case 13:
            case 14:
                return zzapz.NAME;
            case 15:
            case 16:
                return zzapz.NUMBER;
            case 17:
                return zzapz.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.boc = 0;
        this.bog[0] = 8;
        this.boh = 1;
        this.in.close();
    }

    public void endArray() throws IOException {
        int iBA = this.boc;
        if (iBA == 0) {
            iBA = bA();
        }
        if (iBA != 4) {
            String strValueOf = String.valueOf(bn());
            int lineNumber = getLineNumber();
            int columnNumber = getColumnNumber();
            String path = getPath();
            throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 72 + String.valueOf(path).length()).append("Expected END_ARRAY but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
        }
        this.boh--;
        int[] iArr = this.boj;
        int i = this.boh - 1;
        iArr[i] = iArr[i] + 1;
        this.boc = 0;
    }

    public void endObject() throws IOException {
        int iBA = this.boc;
        if (iBA == 0) {
            iBA = bA();
        }
        if (iBA != 2) {
            String strValueOf = String.valueOf(bn());
            int lineNumber = getLineNumber();
            int columnNumber = getColumnNumber();
            String path = getPath();
            throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 73 + String.valueOf(path).length()).append("Expected END_OBJECT but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
        }
        this.boh--;
        this.boi[this.boh] = null;
        int[] iArr = this.boj;
        int i = this.boh - 1;
        iArr[i] = iArr[i] + 1;
        this.boc = 0;
    }

    public String getPath() {
        StringBuilder sbAppend = new StringBuilder().append('$');
        int i = this.boh;
        for (int i2 = 0; i2 < i; i2++) {
            switch (this.bog[i2]) {
                case 1:
                case 2:
                    sbAppend.append('[').append(this.boj[i2]).append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sbAppend.append('.');
                    if (this.boi[i2] != null) {
                        sbAppend.append(this.boi[i2]);
                    }
                    break;
            }
        }
        return sbAppend.toString();
    }

    public boolean hasNext() throws IOException {
        int iBA = this.boc;
        if (iBA == 0) {
            iBA = bA();
        }
        return (iBA == 2 || iBA == 4) ? false : true;
    }

    public final boolean isLenient() {
        return this.bnY;
    }

    public boolean nextBoolean() throws IOException {
        int iBA = this.boc;
        if (iBA == 0) {
            iBA = bA();
        }
        if (iBA == 5) {
            this.boc = 0;
            int[] iArr = this.boj;
            int i = this.boh - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iBA == 6) {
            this.boc = 0;
            int[] iArr2 = this.boj;
            int i2 = this.boh - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return false;
        }
        String strValueOf = String.valueOf(bn());
        int lineNumber = getLineNumber();
        int columnNumber = getColumnNumber();
        String path = getPath();
        throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 72 + String.valueOf(path).length()).append("Expected a boolean but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
    }

    public double nextDouble() throws IOException {
        int iBA = this.boc;
        if (iBA == 0) {
            iBA = bA();
        }
        if (iBA == 15) {
            this.boc = 0;
            int[] iArr = this.boj;
            int i = this.boh - 1;
            iArr[i] = iArr[i] + 1;
            return this.bod;
        }
        if (iBA == 16) {
            this.bof = new String(this.bnZ, this.pos, this.boe);
            this.pos += this.boe;
        } else if (iBA == 8 || iBA == 9) {
            this.bof = zzf(iBA == 8 ? '\'' : '\"');
        } else if (iBA == 10) {
            this.bof = bD();
        } else if (iBA != 11) {
            String strValueOf = String.valueOf(bn());
            int lineNumber = getLineNumber();
            int columnNumber = getColumnNumber();
            String path = getPath();
            throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 71 + String.valueOf(path).length()).append("Expected a double but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
        }
        this.boc = 11;
        double d = Double.parseDouble(this.bof);
        if (!this.bnY && (Double.isNaN(d) || Double.isInfinite(d))) {
            int lineNumber2 = getLineNumber();
            int columnNumber2 = getColumnNumber();
            String path2 = getPath();
            throw new zzaqb(new StringBuilder(String.valueOf(path2).length() + 102).append("JSON forbids NaN and infinities: ").append(d).append(" at line ").append(lineNumber2).append(" column ").append(columnNumber2).append(" path ").append(path2).toString());
        }
        this.bof = null;
        this.boc = 0;
        int[] iArr2 = this.boj;
        int i2 = this.boh - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return d;
    }

    public int nextInt() throws IOException {
        int iBA = this.boc;
        if (iBA == 0) {
            iBA = bA();
        }
        if (iBA == 15) {
            int i = (int) this.bod;
            if (this.bod != i) {
                long j = this.bod;
                int lineNumber = getLineNumber();
                int columnNumber = getColumnNumber();
                String path = getPath();
                throw new NumberFormatException(new StringBuilder(String.valueOf(path).length() + 89).append("Expected an int but was ").append(j).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
            }
            this.boc = 0;
            int[] iArr = this.boj;
            int i2 = this.boh - 1;
            iArr[i2] = iArr[i2] + 1;
            return i;
        }
        if (iBA == 16) {
            this.bof = new String(this.bnZ, this.pos, this.boe);
            this.pos += this.boe;
        } else {
            if (iBA != 8 && iBA != 9) {
                String strValueOf = String.valueOf(bn());
                int lineNumber2 = getLineNumber();
                int columnNumber2 = getColumnNumber();
                String path2 = getPath();
                throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 69 + String.valueOf(path2).length()).append("Expected an int but was ").append(strValueOf).append(" at line ").append(lineNumber2).append(" column ").append(columnNumber2).append(" path ").append(path2).toString());
            }
            this.bof = zzf(iBA == 8 ? '\'' : '\"');
            try {
                int i3 = Integer.parseInt(this.bof);
                this.boc = 0;
                int[] iArr2 = this.boj;
                int i4 = this.boh - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException e) {
            }
        }
        this.boc = 11;
        double d = Double.parseDouble(this.bof);
        int i5 = (int) d;
        if (i5 != d) {
            String str = this.bof;
            int lineNumber3 = getLineNumber();
            int columnNumber3 = getColumnNumber();
            String path3 = getPath();
            throw new NumberFormatException(new StringBuilder(String.valueOf(str).length() + 69 + String.valueOf(path3).length()).append("Expected an int but was ").append(str).append(" at line ").append(lineNumber3).append(" column ").append(columnNumber3).append(" path ").append(path3).toString());
        }
        this.bof = null;
        this.boc = 0;
        int[] iArr3 = this.boj;
        int i6 = this.boh - 1;
        iArr3[i6] = iArr3[i6] + 1;
        return i5;
    }

    public long nextLong() throws IOException {
        int iBA = this.boc;
        if (iBA == 0) {
            iBA = bA();
        }
        if (iBA == 15) {
            this.boc = 0;
            int[] iArr = this.boj;
            int i = this.boh - 1;
            iArr[i] = iArr[i] + 1;
            return this.bod;
        }
        if (iBA == 16) {
            this.bof = new String(this.bnZ, this.pos, this.boe);
            this.pos += this.boe;
        } else {
            if (iBA != 8 && iBA != 9) {
                String strValueOf = String.valueOf(bn());
                int lineNumber = getLineNumber();
                int columnNumber = getColumnNumber();
                String path = getPath();
                throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 69 + String.valueOf(path).length()).append("Expected a long but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
            }
            this.bof = zzf(iBA == 8 ? '\'' : '\"');
            try {
                long j = Long.parseLong(this.bof);
                this.boc = 0;
                int[] iArr2 = this.boj;
                int i2 = this.boh - 1;
                iArr2[i2] = iArr2[i2] + 1;
                return j;
            } catch (NumberFormatException e) {
            }
        }
        this.boc = 11;
        double d = Double.parseDouble(this.bof);
        long j2 = (long) d;
        if (j2 != d) {
            String str = this.bof;
            int lineNumber2 = getLineNumber();
            int columnNumber2 = getColumnNumber();
            String path2 = getPath();
            throw new NumberFormatException(new StringBuilder(String.valueOf(str).length() + 69 + String.valueOf(path2).length()).append("Expected a long but was ").append(str).append(" at line ").append(lineNumber2).append(" column ").append(columnNumber2).append(" path ").append(path2).toString());
        }
        this.bof = null;
        this.boc = 0;
        int[] iArr3 = this.boj;
        int i3 = this.boh - 1;
        iArr3[i3] = iArr3[i3] + 1;
        return j2;
    }

    public String nextName() throws IOException {
        String strZzf;
        int iBA = this.boc;
        if (iBA == 0) {
            iBA = bA();
        }
        if (iBA == 14) {
            strZzf = bD();
        } else if (iBA == 12) {
            strZzf = zzf('\'');
        } else {
            if (iBA != 13) {
                String strValueOf = String.valueOf(bn());
                int lineNumber = getLineNumber();
                int columnNumber = getColumnNumber();
                String path = getPath();
                throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 69 + String.valueOf(path).length()).append("Expected a name but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
            }
            strZzf = zzf('\"');
        }
        this.boc = 0;
        this.boi[this.boh - 1] = strZzf;
        return strZzf;
    }

    public void nextNull() throws IOException {
        int iBA = this.boc;
        if (iBA == 0) {
            iBA = bA();
        }
        if (iBA == 7) {
            this.boc = 0;
            int[] iArr = this.boj;
            int i = this.boh - 1;
            iArr[i] = iArr[i] + 1;
            return;
        }
        String strValueOf = String.valueOf(bn());
        int lineNumber = getLineNumber();
        int columnNumber = getColumnNumber();
        String path = getPath();
        throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 67 + String.valueOf(path).length()).append("Expected null but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
    }

    public String nextString() throws IOException {
        String str;
        int iBA = this.boc;
        if (iBA == 0) {
            iBA = bA();
        }
        if (iBA == 10) {
            str = bD();
        } else if (iBA == 8) {
            str = zzf('\'');
        } else if (iBA == 9) {
            str = zzf('\"');
        } else if (iBA == 11) {
            str = this.bof;
            this.bof = null;
        } else if (iBA == 15) {
            str = Long.toString(this.bod);
        } else {
            if (iBA != 16) {
                String strValueOf = String.valueOf(bn());
                int lineNumber = getLineNumber();
                int columnNumber = getColumnNumber();
                String path = getPath();
                throw new IllegalStateException(new StringBuilder(String.valueOf(strValueOf).length() + 71 + String.valueOf(path).length()).append("Expected a string but was ").append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(columnNumber).append(" path ").append(path).toString());
            }
            str = new String(this.bnZ, this.pos, this.boe);
            this.pos += this.boe;
        }
        this.boc = 0;
        int[] iArr = this.boj;
        int i = this.boh - 1;
        iArr[i] = iArr[i] + 1;
        return str;
    }

    public final void setLenient(boolean z) {
        this.bnY = z;
    }

    public void skipValue() throws IOException {
        int i = 0;
        do {
            int iBA = this.boc;
            if (iBA == 0) {
                iBA = bA();
            }
            if (iBA == 3) {
                zzagw(1);
                i++;
            } else if (iBA == 1) {
                zzagw(3);
                i++;
            } else if (iBA == 4 || iBA == 2) {
                this.boh--;
                i--;
            } else if (iBA == 14 || iBA == 10) {
                bE();
            } else if (iBA == 8 || iBA == 12) {
                zzg('\'');
            } else if (iBA == 9 || iBA == 13) {
                zzg('\"');
            } else if (iBA == 16) {
                this.pos += this.boe;
            }
            this.boc = 0;
        } while (i != 0);
        int[] iArr = this.boj;
        int i2 = this.boh - 1;
        iArr[i2] = iArr[i2] + 1;
        this.boi[this.boh - 1] = "null";
    }

    public String toString() {
        String strValueOf = String.valueOf(getClass().getSimpleName());
        int lineNumber = getLineNumber();
        return new StringBuilder(String.valueOf(strValueOf).length() + 39).append(strValueOf).append(" at line ").append(lineNumber).append(" column ").append(getColumnNumber()).toString();
    }
}
