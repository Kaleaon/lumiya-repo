package com.lumiyaviewer.lumiya.slproto.https;

import com.lumiyaviewer.lumiya.Debug;
import java.io.BufferedInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class LLSDContentTypeDetector {

    public enum LLSDContentType {
        llsdXML,
        llsdBinary;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static LLSDContentType[] valuesCustom() {
            return values();
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00c7  */
    public static LLSDContentType DetectContentType(BufferedInputStream bufferedInputStream, String str) throws IOException {
        int length;
        boolean z;
        boolean z2;
        boolean z3;
        bufferedInputStream.mark(64);
        byte[] bArr = {-17, -69, -65};
        byte[] bArr2 = new byte[32];
        int i = bufferedInputStream.read(bArr2, 0, bArr2.length);
        if (i >= bArr.length) {
            int i2 = 0;
            while (true) {
                if (i2 >= i || i2 >= bArr.length) {
                    z3 = true;
                    break;
                }
                if (bArr2[i2] != bArr[i2]) {
                    z3 = false;
                    break;
                }
                i2++;
            }
            if (z3) {
                length = bArr.length;
            } else {
                length = 0;
            }
        } else {
            length = 0;
        }
        String str2 = new String(bArr2, length, i - length, "UTF-8");
        bufferedInputStream.reset();
        bufferedInputStream.skip(length);
        if (str2.startsWith("<llsd>") || str2.startsWith("<?xml")) {
            z = true;
            z2 = false;
        } else if (str2.startsWith("<? LLSD/Binary ?>") || str2.startsWith("{") || str2.startsWith("<?llsd/binary")) {
            z = false;
            z2 = true;
        } else {
            z = false;
            z2 = false;
        }
        Object[] objArr = new Object[5];
        objArr[0] = str;
        objArr[1] = z2 ? "true" : "false";
        objArr[2] = z ? "true" : "false";
        objArr[3] = Integer.valueOf(length);
        objArr[4] = str2;
        Debug.Printf("LLSD: contentType '%s', detected binary %s, xml %s, skipBytes %d, firstString '%s'", objArr);
        if (z2) {
            z = true;
        }
        if (!z && str.equalsIgnoreCase("application/llsd+binary")) {
            z2 = true;
        }
        if (z2) {
            Debug.Printf("LLSD: using binary parser", new Object[0]);
            return LLSDContentType.llsdBinary;
        }
        Debug.Printf("LLSD: using XML parser", new Object[0]);
        return LLSDContentType.llsdXML;
    }
}
