package com.google.android.gms.common.server.response;

import android.os.Parcel;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.zzab;
import com.google.android.gms.common.internal.zzac;
import com.google.android.gms.common.server.converter.ConverterWrapper;
import com.google.android.gms.common.util.zzp;
import com.google.android.gms.common.util.zzq;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FastJsonResponse {

    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final com.google.android.gms.common.server.response.zza CREATOR = new com.google.android.gms.common.server.response.zza();
        protected final String DA;
        private FieldMappingDictionary DB;
        private zza<I, O> DC;
        protected final int Dt;
        protected final boolean Du;
        protected final int Dv;
        protected final boolean Dw;
        protected final String Dx;
        protected final int Dy;
        protected final Class<? extends FastJsonResponse> Dz;
        private final int mVersionCode;

        Field(int i, int i2, boolean z, int i3, boolean z2, String str, int i4, String str2, ConverterWrapper converterWrapper) {
            this.mVersionCode = i;
            this.Dt = i2;
            this.Du = z;
            this.Dv = i3;
            this.Dw = z2;
            this.Dx = str;
            this.Dy = i4;
            if (str2 == null) {
                this.Dz = null;
                this.DA = null;
            } else {
                this.Dz = SafeParcelResponse.class;
                this.DA = str2;
            }
            if (converterWrapper == null) {
                this.DC = null;
            } else {
                this.DC = (zza<I, O>) converterWrapper.zzavo();
            }
        }

        protected Field(int i, boolean z, int i2, boolean z2, String str, int i3, Class<? extends FastJsonResponse> cls, zza<I, O> zzaVar) {
            this.mVersionCode = 1;
            this.Dt = i;
            this.Du = z;
            this.Dv = i2;
            this.Dw = z2;
            this.Dx = str;
            this.Dy = i3;
            this.Dz = cls;
            if (cls == null) {
                this.DA = null;
            } else {
                this.DA = cls.getCanonicalName();
            }
            this.DC = zzaVar;
        }

        public static Field zza(String str, int i, zza<?, ?> zzaVar, boolean z) {
            return new Field(zzaVar.zzavq(), z, zzaVar.zzavr(), false, str, i, null, zzaVar);
        }

        public static <T extends FastJsonResponse> Field<T, T> zza(String str, int i, Class<T> cls) {
            return new Field<>(11, false, 11, false, str, i, cls, null);
        }

        public static <T extends FastJsonResponse> Field<ArrayList<T>, ArrayList<T>> zzb(String str, int i, Class<T> cls) {
            return new Field<>(11, true, 11, true, str, i, cls, null);
        }

        public static Field<Integer, Integer> zzk(String str, int i) {
            return new Field<>(0, false, 0, false, str, i, null, null);
        }

        public static Field<Boolean, Boolean> zzl(String str, int i) {
            return new Field<>(6, false, 6, false, str, i, null, null);
        }

        public static Field<String, String> zzm(String str, int i) {
            return new Field<>(7, false, 7, false, str, i, null, null);
        }

        public I convertBack(O o) {
            return this.DC.convertBack(o);
        }

        public int getVersionCode() {
            return this.mVersionCode;
        }

        public String toString() {
            zzab.zza zzaVarZzg = zzab.zzx(this).zzg("versionCode", Integer.valueOf(this.mVersionCode)).zzg("typeIn", Integer.valueOf(this.Dt)).zzg("typeInArray", Boolean.valueOf(this.Du)).zzg("typeOut", Integer.valueOf(this.Dv)).zzg("typeOutArray", Boolean.valueOf(this.Dw)).zzg("outputFieldName", this.Dx).zzg("safeParcelFieldId", Integer.valueOf(this.Dy)).zzg("concreteTypeName", zzawa());
            Class<? extends FastJsonResponse> clsZzavz = zzavz();
            if (clsZzavz != null) {
                zzaVarZzg.zzg("concreteType.class", clsZzavz.getCanonicalName());
            }
            if (this.DC != null) {
                zzaVarZzg.zzg("converterName", this.DC.getClass().getCanonicalName());
            }
            return zzaVarZzg.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            com.google.android.gms.common.server.response.zza zzaVar = CREATOR;
            com.google.android.gms.common.server.response.zza.zza(this, parcel, i);
        }

        public void zza(FieldMappingDictionary fieldMappingDictionary) {
            this.DB = fieldMappingDictionary;
        }

        public int zzavq() {
            return this.Dt;
        }

        public int zzavr() {
            return this.Dv;
        }

        public boolean zzavv() {
            return this.Du;
        }

        public boolean zzavw() {
            return this.Dw;
        }

        public String zzavx() {
            return this.Dx;
        }

        public int zzavy() {
            return this.Dy;
        }

        public Class<? extends FastJsonResponse> zzavz() {
            return this.Dz;
        }

        String zzawa() {
            if (this.DA == null) {
                return null;
            }
            return this.DA;
        }

        public boolean zzawb() {
            return this.DC != null;
        }

        ConverterWrapper zzawc() {
            if (this.DC == null) {
                return null;
            }
            return ConverterWrapper.zza(this.DC);
        }

        public Map<String, Field<?, ?>> zzawd() {
            zzac.zzy(this.DA);
            zzac.zzy(this.DB);
            return this.DB.zzie(this.DA);
        }
    }

    public interface zza<I, O> {
        I convertBack(O o);

        int zzavq();

        int zzavr();
    }

    private void zza(StringBuilder sb, Field field, Object obj) {
        if (field.zzavq() == 11) {
            sb.append(field.zzavz().cast(obj).toString());
        } else {
            if (field.zzavq() != 7) {
                sb.append(obj);
                return;
            }
            sb.append("\"");
            sb.append(zzp.zzii((String) obj));
            sb.append("\"");
        }
    }

    private void zza(StringBuilder sb, Field field, ArrayList<Object> arrayList) {
        sb.append("[");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(",");
            }
            Object obj = arrayList.get(i);
            if (obj != null) {
                zza(sb, field, obj);
            }
        }
        sb.append("]");
    }

    public String toString() {
        Map<String, Field<?, ?>> mapZzavs = zzavs();
        StringBuilder sb = new StringBuilder(100);
        for (String str : mapZzavs.keySet()) {
            Field<?, ?> field = mapZzavs.get(str);
            if (zza(field)) {
                Object objZza = zza(field, zzb(field));
                if (sb.length() == 0) {
                    sb.append("{");
                } else {
                    sb.append(",");
                }
                sb.append("\"").append(str).append("\":");
                if (objZza != null) {
                    switch (field.zzavr()) {
                        case 8:
                            sb.append("\"").append(com.google.android.gms.common.util.zzc.zzp((byte[]) objZza)).append("\"");
                            break;
                        case 9:
                            sb.append("\"").append(com.google.android.gms.common.util.zzc.zzq((byte[]) objZza)).append("\"");
                            break;
                        case 10:
                            zzq.zza(sb, (HashMap) objZza);
                            break;
                        default:
                            if (field.zzavv()) {
                                zza(sb, (Field) field, (ArrayList<Object>) objZza);
                            } else {
                                zza(sb, field, objZza);
                            }
                            break;
                    }
                } else {
                    sb.append("null");
                }
            }
        }
        if (sb.length() > 0) {
            sb.append("}");
        } else {
            sb.append("{}");
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected <O, I> I zza(Field<I, O> field, Object obj) {
        return ((Field) field).DC != null ? field.convertBack(obj) : obj;
    }

    protected boolean zza(Field field) {
        if (field.zzavr() == 11) {
            return field.zzavw() ? zzid(field.zzavx()) : zzic(field.zzavx());
        }
        return zzib(field.zzavx());
    }

    public abstract Map<String, Field<?, ?>> zzavs();

    public HashMap<String, Object> zzavt() {
        return null;
    }

    public HashMap<String, Object> zzavu() {
        return null;
    }

    protected Object zzb(Field field) {
        String strZzavx = field.zzavx();
        if (field.zzavz() == null) {
            return zzia(field.zzavx());
        }
        zzac.zza(zzia(field.zzavx()) == null, "Concrete field shouldn't be value object: %s", field.zzavx());
        HashMap<String, Object> mapZzavu = field.zzavw() ? zzavu() : zzavt();
        if (mapZzavu != null) {
            return mapZzavu.get(strZzavx);
        }
        try {
            char upperCase = Character.toUpperCase(strZzavx.charAt(0));
            String strValueOf = String.valueOf(strZzavx.substring(1));
            return getClass().getMethod(new StringBuilder(String.valueOf(strValueOf).length() + 4).append("get").append(upperCase).append(strValueOf).toString(), new Class[0]).invoke(this, new Object[0]);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    protected abstract Object zzia(String str);

    protected abstract boolean zzib(String str);

    protected boolean zzic(String str) {
        throw new UnsupportedOperationException("Concrete types not supported");
    }

    protected boolean zzid(String str) {
        throw new UnsupportedOperationException("Concrete type arrays not supported");
    }
}
