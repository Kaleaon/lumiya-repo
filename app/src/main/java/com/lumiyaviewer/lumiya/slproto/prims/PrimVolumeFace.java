package com.lumiyaviewer.lumiya.slproto.prims;

import com.lumiyaviewer.lumiya.slproto.types.LLVector2;
import com.lumiyaviewer.lumiya.slproto.types.LLVector3;
import com.lumiyaviewer.lumiya.slproto.types.Vector2Array;
import com.lumiyaviewer.lumiya.slproto.types.Vector3Array;
import com.lumiyaviewer.lumiya.slproto.types.VertexArray;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class PrimVolumeFace {
    public static final int BOTTOM_MASK = 1024;
    public static final int CAP_MASK = 2;
    public static final int END_MASK = 4;
    public static final int FLAT_MASK = 256;
    public static final int HOLLOW_MASK = 64;
    public static final int INNER_MASK = 16;
    public static final int OPEN_MASK = 128;
    public static final int OUTER_MASK = 32;
    public static final int SIDE_MASK = 8;
    public static final int SINGLE_MASK = 1;
    public static final int TOP_MASK = 512;
    public int BeginS;
    public int BeginT;
    public LLVector3 Center;
    public int[] Edge;
    public int ID;
    public short[] Indices;
    public Vector3Array Normals;
    public int NumIndices;
    public int NumS;
    public int NumT;
    public int NumVertices;
    public Vector3Array Positions;
    public Vector2Array TexCoords;
    public int TypeMask;
    public VertexArray vertexArray;
    public LLVector2[] TexCoordExtents = {new LLVector2(), new LLVector2()};
    public LLVector3[] Extents = {new LLVector3(), new LLVector3()};

    private boolean createCap(PrimVolume primVolume) {
        int i;
        boolean z;
        boolean z2;
        if ((this.TypeMask & 64) == 0 && (this.TypeMask & 128) == 0 && primVolume.volumeParams.PathParams.Begin == 0.0f && primVolume.volumeParams.PathParams.End == 1.0f && primVolume.getProfileType() == 1 && primVolume.getPathType() == 16) {
            return createUnCutCubeCap(primVolume);
        }
        Vector3Array vector3Array = primVolume.Mesh;
        ArrayList<LLVector3> arrayList = primVolume.Profile.Profile;
        int size = arrayList.size();
        int size2 = (arrayList.size() - 2) * 3;
        if ((this.TypeMask & 64) == 0 && (this.TypeMask & 128) == 0) {
            resizeVertices(size + 1);
            resizeIndices(size2 + 3);
        } else {
            resizeVertices(size);
            resizeIndices(size2);
        }
        int size3 = (this.TypeMask & 512) != 0 ? primVolume.Profile.Total * (primVolume.Path.Path.size() - 1) : this.BeginS;
        LLVector2 lLVector2 = new LLVector2();
        LLVector2 lLVector3 = new LLVector2();
        LLVector3 lLVector4 = this.Extents[0];
        LLVector3 lLVector5 = this.Extents[1];
        Vector2Array vector2Array = this.TexCoords;
        Vector3Array vector3Array2 = this.Positions;
        Vector3Array vector3Array3 = this.Normals;
        for (int i2 = 0; i2 < size; i2++) {
            if ((this.TypeMask & 512) != 0) {
                vector2Array.set(i2, 0.5f + arrayList.get(i2).x, arrayList.get(i2).y + 0.5f);
            } else {
                vector2Array.set(i2, 0.5f + arrayList.get(i2).x, 0.5f - arrayList.get(i2).y);
            }
            vector3Array2.set(i2, vector3Array, i2 + size3);
            if (i2 == 0) {
                vector3Array2.get(i2, lLVector4);
                vector3Array2.get(i2, lLVector5);
                vector2Array.get(i2, lLVector2);
                vector2Array.get(i2, lLVector3);
            } else {
                vector3Array2.minMaxVector(i2, lLVector4, lLVector5);
                vector2Array.minMaxVector(i2, lLVector2, lLVector3);
            }
        }
        this.Center = new LLVector3(lLVector4);
        this.Center.add(lLVector5);
        this.Center.mul(0.5f);
        LLVector2 lLVector2Sum = LLVector2.sum(lLVector2, lLVector3);
        lLVector2Sum.mul(0.5f);
        LLVector3 lLVector6 = new LLVector3(this.Center);
        LLVector3 lLVector7 = new LLVector3(this.Center);
        vector3Array2.subFromVector(lLVector6, 0);
        vector3Array2.subFromVector(lLVector7, 1);
        LLVector3 lLVector3Cross = (this.TypeMask & 512) != 0 ? LLVector3.cross(lLVector6, lLVector7) : LLVector3.cross(lLVector7, lLVector6);
        lLVector3Cross.normVec();
        if ((this.TypeMask & 64) == 0 && (this.TypeMask & 128) == 0) {
            vector3Array2.set(size, this.Center);
            vector2Array.set(size, lLVector2Sum.x, lLVector2Sum.y);
            i = size + 1;
        } else {
            i = size;
        }
        vector3Array3.fill(0, i, lLVector3Cross);
        if ((this.TypeMask & 64) == 0) {
            int i3 = 2;
            int i4 = 1;
            if ((this.TypeMask & 512) != 0) {
                i3 = 1;
                i4 = 2;
            }
            for (int i5 = 0; i5 < i - 2; i5++) {
                this.Indices[i5 * 3] = (short) (i - 1);
                this.Indices[(i5 * 3) + i3] = (short) i5;
                this.Indices[(i5 * 3) + i4] = (short) (i5 + 1);
            }
            return true;
        }
        if ((this.TypeMask & 512) != 0) {
            int i6 = 0;
            int i7 = i - 1;
            int i8 = 0;
            while (true) {
                int i9 = i8;
                if (i7 - i6 <= 1) {
                    return true;
                }
                LLVector3 lLVector8 = new LLVector3(arrayList.get(i6));
                LLVector3 lLVector9 = new LLVector3(arrayList.get(i7));
                LLVector3 lLVector10 = new LLVector3(arrayList.get(i6 + 1));
                LLVector3 lLVector11 = new LLVector3(arrayList.get(i7 - 1));
                lLVector8.z = 0.0f;
                lLVector9.z = 0.0f;
                lLVector10.z = 0.0f;
                lLVector11.z = 0.0f;
                float f = ((lLVector8.x * lLVector10.y) - (lLVector10.x * lLVector8.y)) + ((lLVector10.x * lLVector9.y) - (lLVector9.x * lLVector10.y)) + ((lLVector9.x * lLVector8.y) - (lLVector8.x * lLVector9.y));
                float f2 = ((lLVector8.x * lLVector11.y) - (lLVector11.x * lLVector8.y)) + ((lLVector11.x * lLVector10.y) - (lLVector10.x * lLVector11.y)) + ((lLVector10.x * lLVector8.y) - (lLVector8.x * lLVector10.y));
                float f3 = ((lLVector9.x * lLVector8.y) - (lLVector8.x * lLVector9.y)) + ((lLVector8.x * lLVector11.y) - (lLVector11.x * lLVector8.y)) + ((lLVector11.x * lLVector9.y) - (lLVector9.x * lLVector11.y));
                float f4 = ((lLVector9.x * lLVector10.y) - (lLVector10.x * lLVector9.y)) + ((lLVector10.x * lLVector11.y) - (lLVector11.x * lLVector10.y)) + ((lLVector11.x * lLVector9.y) - (lLVector9.x * lLVector11.y));
                boolean z3 = f >= 0.0f;
                if (f4 < 0.0f) {
                    z3 = false;
                }
                boolean z4 = f3 >= 0.0f;
                if (f2 < 0.0f) {
                    z4 = false;
                }
                if (!z3) {
                    z2 = false;
                } else if (z4) {
                    z2 = LLVector3.sub(lLVector8, lLVector10).magVecSquared() < LLVector3.sub(lLVector9, lLVector11).magVecSquared();
                } else {
                    z2 = true;
                }
                if (z2) {
                    int i10 = i9 + 1;
                    this.Indices[i9] = (short) i6;
                    int i11 = i10 + 1;
                    this.Indices[i10] = (short) (i6 + 1);
                    i8 = i11 + 1;
                    this.Indices[i11] = (short) i7;
                    i6++;
                } else {
                    int i12 = i9 + 1;
                    this.Indices[i9] = (short) i6;
                    int i13 = i12 + 1;
                    this.Indices[i12] = (short) (i7 - 1);
                    i8 = i13 + 1;
                    this.Indices[i13] = (short) i7;
                    i7--;
                }
            }
        } else {
            int i14 = 0;
            int i15 = i - 1;
            int i16 = 0;
            while (true) {
                int i17 = i16;
                if (i15 - i14 <= 1) {
                    return true;
                }
                LLVector3 lLVector12 = new LLVector3(arrayList.get(i14));
                LLVector3 lLVector13 = new LLVector3(arrayList.get(i15));
                LLVector3 lLVector14 = new LLVector3(arrayList.get(i14 + 1));
                LLVector3 lLVector15 = new LLVector3(arrayList.get(i15 - 1));
                lLVector12.z = 0.0f;
                lLVector13.z = 0.0f;
                lLVector14.z = 0.0f;
                lLVector15.z = 0.0f;
                float f5 = ((lLVector12.x * lLVector14.y) - (lLVector14.x * lLVector12.y)) + ((lLVector14.x * lLVector13.y) - (lLVector13.x * lLVector14.y)) + ((lLVector13.x * lLVector12.y) - (lLVector12.x * lLVector13.y));
                float f6 = ((lLVector12.x * lLVector15.y) - (lLVector15.x * lLVector12.y)) + ((lLVector15.x * lLVector14.y) - (lLVector14.x * lLVector15.y)) + ((lLVector14.x * lLVector12.y) - (lLVector12.x * lLVector14.y));
                float f7 = ((lLVector13.x * lLVector12.y) - (lLVector12.x * lLVector13.y)) + ((lLVector12.x * lLVector15.y) - (lLVector15.x * lLVector12.y)) + ((lLVector15.x * lLVector13.y) - (lLVector13.x * lLVector15.y));
                float f8 = ((lLVector13.x * lLVector14.y) - (lLVector14.x * lLVector13.y)) + ((lLVector14.x * lLVector15.y) - (lLVector15.x * lLVector14.y)) + ((lLVector15.x * lLVector13.y) - (lLVector13.x * lLVector15.y));
                boolean z5 = f5 >= 0.0f;
                if (f8 < 0.0f) {
                    z5 = false;
                }
                boolean z6 = f7 >= 0.0f;
                if (f6 < 0.0f) {
                    z6 = false;
                }
                if (!z5) {
                    z = false;
                } else if (z6) {
                    z = LLVector3.sub(lLVector12, lLVector14).magVecSquared() < LLVector3.sub(lLVector13, lLVector15).magVecSquared();
                } else {
                    z = true;
                }
                if (z) {
                    int i18 = i17 + 1;
                    this.Indices[i17] = (short) i14;
                    int i19 = i18 + 1;
                    this.Indices[i18] = (short) i15;
                    i16 = i19 + 1;
                    this.Indices[i19] = (short) (i14 + 1);
                    i14++;
                } else {
                    int i20 = i17 + 1;
                    this.Indices[i17] = (short) i14;
                    int i21 = i20 + 1;
                    this.Indices[i20] = (short) i15;
                    i16 = i21 + 1;
                    this.Indices[i21] = (short) (i15 - 1);
                    i15--;
                }
            }
        }
    }

    private boolean createSide(PrimVolume primVolume) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z = (this.TypeMask & 256) != 0;
        byte b = primVolume.volumeParams.SculptType;
        byte b2 = (byte) (b & 7);
        boolean z2 = (b & 64) != 0;
        boolean z3 = (b & (-128)) != 0;
        boolean z4 = z2 ? !z3 : z3;
        Vector3Array vector3Array = primVolume.Mesh;
        ArrayList<LLVector3> arrayList = primVolume.Profile.Profile;
        ArrayList<PrimPath.PathPoint> arrayList2 = primVolume.Path.Path;
        int i6 = primVolume.Profile.Total;
        int i7 = this.NumS * this.NumT;
        int i8 = (this.NumS - 1) * (this.NumT - 1) * 6;
        resizeVertices(i7);
        resizeIndices(i8);
        this.Edge = new int[i8];
        Vector3Array vector3Array2 = this.Positions;
        Vector3Array vector3Array3 = this.Normals;
        Vector2Array vector2Array = this.TexCoords;
        int iFloor = (int) Math.floor(arrayList.get(this.BeginS).z);
        int i9 = ((this.TypeMask & 16) == 0 || (this.TypeMask & 256) == 0 || this.NumS <= 2) ? this.NumS : this.NumS / 2;
        int i10 = this.BeginT;
        int i11 = 0;
        while (true) {
            int i12 = i10;
            if (i12 >= this.BeginT + this.NumT) {
                break;
            }
            float f = arrayList2.get(i12).TexT;
            int i13 = 0;
            int i14 = i11;
            while (i13 < i9) {
                float f2 = ((this.TypeMask & 4) != 0 || this.BeginS + i13 >= arrayList.size()) ? i13 != 0 ? 1.0f : 0.0f : !z ? arrayList.get(this.BeginS + i13).z : arrayList.get(this.BeginS + i13).z - iFloor;
                if (z4) {
                    f2 = 1.0f - f2;
                }
                int i15 = this.BeginS + i13 >= i6 ? this.BeginS + i13 + ((i12 - 1) * i6) : this.BeginS + i13 + (i6 * i12);
                vector3Array2.set(i14, vector3Array, i15);
                vector2Array.set(i14, f2, f);
                int i16 = i14 + 1;
                if ((this.TypeMask & 16) == 0 || (this.TypeMask & 256) == 0 || this.NumS <= 2 || i13 <= 0) {
                    i5 = i16;
                } else {
                    vector3Array2.set(i16, vector3Array, i15);
                    vector2Array.set(i16, f2, f);
                    i5 = i16 + 1;
                }
                i13++;
                i14 = i5;
            }
            if ((this.TypeMask & 16) == 0 || (this.TypeMask & 256) == 0 || this.NumS <= 2) {
                i11 = i14;
            } else {
                int i17 = (this.TypeMask & 128) != 0 ? i9 - 1 : 0;
                int i18 = this.BeginS + i17 + (i6 * i12);
                float f3 = this.BeginS + i17 < arrayList.size() ? arrayList.get(i17 + this.BeginS).z - iFloor : i17 != 0 ? 1.0f : 0.0f;
                vector3Array2.set(i14, vector3Array, i18);
                vector2Array.set(i14, f3, f);
                i11 = i14 + 1;
            }
            i10 = i12 + 1;
        }
        LLVector3 lLVector3 = this.Extents[0];
        LLVector3 lLVector4 = this.Extents[1];
        vector3Array2.get(0, lLVector3);
        vector3Array2.get(0, lLVector4);
        vector3Array2.minMaxVector(lLVector3, lLVector4);
        this.Center = new LLVector3(lLVector3);
        this.Center.add(lLVector4);
        this.Center.mul(0.5f);
        int i19 = 0;
        int i20 = 0;
        boolean z5 = (this.TypeMask & 256) != 0;
        for (int i21 = 0; i21 < this.NumT - 1; i21++) {
            for (int i22 = 0; i22 < this.NumS - 1; i22++) {
                int i23 = i19 + 1;
                this.Indices[i19] = (short) ((this.NumS * i21) + i22);
                int i24 = i23 + 1;
                this.Indices[i23] = (short) (i22 + 1 + (this.NumS * (i21 + 1)));
                int i25 = i24 + 1;
                this.Indices[i24] = (short) ((this.NumS * (i21 + 1)) + i22);
                int i26 = i25 + 1;
                this.Indices[i25] = (short) ((this.NumS * i21) + i22);
                int i27 = i26 + 1;
                this.Indices[i26] = (short) (i22 + 1 + (this.NumS * i21));
                i19 = i27 + 1;
                this.Indices[i27] = (short) (i22 + 1 + (this.NumS * (i21 + 1)));
                int i28 = i20 + 1;
                this.Edge[i20] = ((this.NumS - 1) * 2 * i21) + (i22 * 2) + 1;
                if (i21 < this.NumT - 2) {
                    this.Edge[i28] = ((this.NumS - 1) * 2 * (i21 + 1)) + (i22 * 2) + 1;
                    i = i28 + 1;
                } else if (this.NumT <= 3 || primVolume.Path.Open) {
                    this.Edge[i28] = -1;
                    i = i28 + 1;
                } else {
                    this.Edge[i28] = (i22 * 2) + 1;
                    i = i28 + 1;
                }
                if (i22 > 0) {
                    this.Edge[i] = ((((this.NumS - 1) * 2) * i21) + (i22 * 2)) - 1;
                    i2 = i + 1;
                } else if (z5 || primVolume.Path.Open) {
                    this.Edge[i] = -1;
                    i2 = i + 1;
                } else {
                    this.Edge[i] = ((this.NumS - 1) * 2 * i21) + ((this.NumS - 2) * 2) + 1;
                    i2 = i + 1;
                }
                if (i21 > 0) {
                    i3 = i2 + 1;
                    this.Edge[i2] = ((this.NumS - 1) * 2 * (i21 - 1)) + (i22 * 2);
                } else if (this.NumT <= 3 || primVolume.Path.Open) {
                    i3 = i2 + 1;
                    this.Edge[i2] = -1;
                } else {
                    i3 = i2 + 1;
                    this.Edge[i2] = ((this.NumS - 1) * 2 * (this.NumT - 2)) + (i22 * 2);
                }
                if (i22 < this.NumS - 2) {
                    i4 = i3 + 1;
                    this.Edge[i3] = ((this.NumS - 1) * 2 * i21) + ((i22 + 1) * 2);
                } else if (z5 || primVolume.Path.Open) {
                    i4 = i3 + 1;
                    this.Edge[i3] = -1;
                } else {
                    i4 = i3 + 1;
                    this.Edge[i3] = (this.NumS - 1) * 2 * i21;
                }
                i20 = i4 + 1;
                this.Edge[i4] = ((this.NumS - 1) * 2 * i21) + (i22 * 2);
            }
        }
        this.Normals.clear();
        LLVector3[] lLVector3Arr = new LLVector3[3];
        short[] sArr = new short[3];
        for (int i29 = 0; i29 < 3; i29++) {
            lLVector3Arr[i29] = new LLVector3();
        }
        LLVector3 lLVector5 = new LLVector3();
        LLVector3 lLVector6 = new LLVector3();
        for (int i30 = 0; i30 < this.NumIndices / 3; i30++) {
            for (int i31 = 0; i31 < 3; i31++) {
                sArr[i31] = this.Indices[(i30 * 3) + i31];
                vector3Array2.get(sArr[i31], lLVector3Arr[i31]);
            }
            lLVector5.setSub(lLVector3Arr[0], lLVector3Arr[1]);
            lLVector6.setSub(lLVector3Arr[0], lLVector3Arr[2]);
            lLVector5.setCross(lLVector6);
            for (int i32 = 0; i32 < 3; i32++) {
                this.Normals.add(sArr[i32], lLVector5);
            }
            this.Normals.add(sArr[(i30 & 1) + 1], lLVector5);
        }
        LLVector3 lLVector7 = new LLVector3();
        LLVector3 lLVector8 = new LLVector3();
        LLVector3 lLVector9 = new LLVector3();
        vector3Array2.get(0, lLVector8);
        vector3Array2.get(this.NumS * (this.NumT - 2), lLVector9);
        lLVector7.setSub(lLVector8, lLVector9);
        boolean z6 = lLVector7.dot(lLVector7) < 1.0E-6f;
        vector3Array2.get(this.NumS - 1, lLVector8);
        vector3Array2.get(((this.NumS * (this.NumT - 2)) + this.NumS) - 1, lLVector9);
        lLVector7.setSub(lLVector8, lLVector9);
        boolean z7 = lLVector7.dot(lLVector7) < 1.0E-6f;
        if (b2 == 0) {
            if (!primVolume.Path.Open) {
                for (int i33 = 0; i33 < this.NumS; i33++) {
                    vector3Array3.setAdd(i33, (this.NumS * (this.NumT - 1)) + i33);
                }
            }
            if (!primVolume.Path.Open && (!z6)) {
                for (int i34 = 0; i34 < this.NumT; i34++) {
                    vector3Array3.setAdd(this.NumS * i34, ((this.NumS * i34) + this.NumS) - 1);
                }
            }
            if (primVolume.getPathType() != 32 || (primVolume.getProfileType() & 15) != 5) {
                return true;
            }
            if (z6) {
                for (int i35 = 0; i35 < this.NumT; i35++) {
                    vector3Array3.set(this.NumS * i35, 1.0f, 0.0f, 0.0f);
                }
            }
            if (!z7) {
                return true;
            }
            for (int i36 = 0; i36 < this.NumT; i36++) {
                vector3Array3.set(((this.NumS * i36) + this.NumS) - 1, -1.0f, 0.0f, 0.0f);
            }
            return true;
        }
        boolean z8 = b2 == 1;
        boolean z9 = b2 == 1 || b2 == 2 || b2 == 4;
        boolean z10 = b2 == 2;
        if (z8) {
            LLVector3 lLVector10 = new LLVector3();
            for (int i37 = 0; i37 < this.NumS; i37++) {
                vector3Array3.addToVector(i37, lLVector10);
            }
            for (int i38 = 0; i38 < this.NumS; i38++) {
                vector3Array3.set(i38, lLVector10);
            }
            lLVector10.set(0.0f, 0.0f, 0.0f);
            for (int i39 = 0; i39 < this.NumS; i39++) {
                vector3Array3.addToVector((this.NumS * (this.NumT - 1)) + i39, lLVector10);
            }
            for (int i40 = 0; i40 < this.NumS; i40++) {
                vector3Array3.set((this.NumS * (this.NumT - 1)) + i40, lLVector10);
            }
        }
        if (z9) {
            for (int i41 = 0; i41 < this.NumT; i41++) {
                vector3Array3.setAdd(this.NumS * i41, ((this.NumS * i41) + this.NumS) - 1);
            }
        }
        if (!z10) {
            return true;
        }
        for (int i42 = 0; i42 < this.NumS; i42++) {
            vector3Array3.setAdd(i42, (this.NumS * (this.NumT - 1)) + i42);
        }
        return true;
    }

    private boolean createUnCutCubeCap(PrimVolume primVolume) {
        int i;
        Vector3Array vector3Array = primVolume.Mesh;
        ArrayList<LLVector3> arrayList = primVolume.Profile.Profile;
        int i2 = primVolume.Profile.Total;
        int size = primVolume.Path.Path.size();
        int size2 = (arrayList.size() - 1) / 4;
        LLVector3 lLVector3 = this.Extents[0];
        LLVector3 lLVector4 = this.Extents[1];
        int i3 = (this.TypeMask & 512) != 0 ? i2 * (size - 1) : this.BeginS;
        VertexArray vertexArray = new VertexArray(4);
        LLVector3 lLVector5 = new LLVector3();
        Vector3Array vertices = vertexArray.getVertices();
        Vector2Array texCoords = vertexArray.getTexCoords();
        int i4 = 0;
        while (true) {
            int i5 = i4;
            if (i5 >= 4) {
                break;
            }
            vertices.set(i5, vector3Array, (size2 * i5) + i3);
            texCoords.set(i5, 0.5f + arrayList.get(size2 * i5).x, 0.5f - arrayList.get(size2 * i5).y);
            i4 = i5 + 1;
        }
        LLVector3 lLVector6 = new LLVector3();
        vertices.getSub(1, 0, lLVector5);
        vertices.getSub(2, 1, lLVector6);
        lLVector5.setCross(lLVector6);
        lLVector5.normVec();
        if ((this.TypeMask & 512) == 0) {
            lLVector5.mul(-1.0f);
        } else {
            texCoords.swap(0, 3);
            texCoords.swap(1, 2);
        }
        resizeVertices((size2 + 1) * (size2 + 1));
        Vector3Array vector3Array2 = this.Positions;
        int i6 = 0;
        LLVector3 lLVector7 = new LLVector3();
        LLVector3 lLVector8 = new LLVector3();
        LLVector2 lLVector2 = new LLVector2();
        LLVector2 lLVector9 = new LLVector2();
        int i7 = 0;
        while (true) {
            int i8 = i7;
            if (i8 >= size2 + 1) {
                break;
            }
            int i9 = 0;
            while (true) {
                int i10 = i9;
                if (i10 < size2 + 1) {
                    this.vertexArray.LerpPlanarVertex(i6, vertexArray, 0, vertexArray, 1, vertexArray, 3, i8 / size2, i10 / size2, lLVector7, lLVector8, lLVector2, lLVector9);
                    this.vertexArray.getNormals().set(i6, lLVector5);
                    if (i8 == 0 && i10 == 0) {
                        vector3Array2.get(i6, lLVector3);
                        vector3Array2.get(i6, lLVector4);
                    } else {
                        vector3Array2.minMaxVector(i6, lLVector3, lLVector4);
                    }
                    i6++;
                    i9 = i10 + 1;
                }
            }
            i7 = i8 + 1;
        }
        this.Center = new LLVector3(lLVector3);
        this.Center.add(lLVector4);
        this.Center.mul(0.5f);
        resizeIndices(size2 * size2 * 6);
        short[] sArr = this.Indices;
        short[] sArr2 = {0, 1, (short) (size2 + 1 + 1), (short) (size2 + 1 + 1), (short) (size2 + 1), 0};
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int i13 = i12;
            if (i13 >= size2) {
                return true;
            }
            int i14 = 0;
            while (i14 < size2) {
                if ((this.TypeMask & 512) != 0) {
                    i = i11;
                    int i15 = 5;
                    while (i15 >= 0) {
                        sArr[i] = (short) (((size2 + 1) * i14) + i13 + sArr2[i15]);
                        i15--;
                        i++;
                    }
                } else {
                    i = i11;
                    int i16 = 0;
                    while (i16 < 6) {
                        sArr[i] = (short) (((size2 + 1) * i14) + i13 + sArr2[i16]);
                        i16++;
                        i++;
                    }
                }
                i14++;
                i11 = i;
            }
            i12 = i13 + 1;
        }
    }

    private void resizeIndices(int i) {
        if (i != this.NumIndices) {
            if (i != 0) {
                this.Indices = new short[i];
            } else {
                this.Indices = null;
            }
            this.NumIndices = i;
        }
    }

    private void resizeVertices(int i) {
        if (this.NumVertices != i) {
            if (i != 0) {
                this.vertexArray = new VertexArray(i);
                this.Positions = this.vertexArray.getVertices();
                this.Normals = this.vertexArray.getNormals();
                this.TexCoords = this.vertexArray.getTexCoords();
            } else {
                this.Positions = null;
                this.Normals = null;
                this.TexCoords = null;
                this.vertexArray = null;
            }
            this.NumVertices = i;
        }
    }

    public boolean create(PrimVolume primVolume) {
        boolean zCreateSide;
        if ((this.TypeMask & 2) != 0) {
            zCreateSide = createCap(primVolume);
        } else {
            zCreateSide = ((this.TypeMask & 4) == 0 && (this.TypeMask & 8) == 0) ? false : createSide(primVolume);
        }
        if (zCreateSide) {
            this.TexCoordExtents[0] = new LLVector2(1.0f, 1.0f);
            this.TexCoordExtents[1] = new LLVector2(0.0f, 0.0f);
            this.TexCoords.minMaxVector(this.TexCoordExtents[0], this.TexCoordExtents[1]);
            this.TexCoordExtents[0].x = Math.max(0.0f, this.TexCoordExtents[0].x);
            this.TexCoordExtents[0].y = Math.max(0.0f, this.TexCoordExtents[0].y);
            this.TexCoordExtents[1].x = Math.min(1.0f, this.TexCoordExtents[1].x);
            this.TexCoordExtents[1].y = Math.min(1.0f, this.TexCoordExtents[1].y);
        }
        return zCreateSide;
    }
}
