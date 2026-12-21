package com.google.crypto.tink.internal;

import a.AbstractC2519wz;
import a.C2597xz;
import a.LM;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
final class JsonParser$JsonElementTypeAdapter extends TypeAdapter<JsonElement> {
    private JsonParser$JsonElementTypeAdapter() {
    }

    public static JsonElement a(JsonReader jsonReader, JsonToken jsonToken) throws IOException {
        int i = AbstractC2519wz.f2758a[jsonToken.ordinal()];
        if (i == 3) {
            String strNextString = jsonReader.nextString();
            if (a.a(strNextString)) {
                return new JsonPrimitive(strNextString);
            }
            throw new IOException("illegal characters in string");
        }
        if (i == 4) {
            return new JsonPrimitive(new C2597xz(jsonReader.nextString()));
        }
        if (i == 5) {
            return new JsonPrimitive(Boolean.valueOf(jsonReader.nextBoolean()));
        }
        if (i == 6) {
            jsonReader.nextNull();
            return JsonNull.INSTANCE;
        }
        throw new IllegalStateException("Unexpected token: " + jsonToken);
    }

    public static JsonElement b(JsonReader jsonReader, JsonToken jsonToken) throws IOException {
        int i = AbstractC2519wz.f2758a[jsonToken.ordinal()];
        if (i == 1) {
            jsonReader.beginArray();
            return new JsonArray();
        }
        if (i != 2) {
            return null;
        }
        jsonReader.beginObject();
        return new JsonObject();
    }

    @Override // com.google.gson.TypeAdapter
    public final JsonElement read(JsonReader jsonReader) throws IOException {
        String strNextName;
        JsonToken jsonTokenPeek = jsonReader.peek();
        JsonElement jsonElementB = b(jsonReader, jsonTokenPeek);
        if (jsonElementB == null) {
            return a(jsonReader, jsonTokenPeek);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (jsonReader.hasNext()) {
                if (jsonElementB instanceof JsonObject) {
                    strNextName = jsonReader.nextName();
                    if (!a.a(strNextName)) {
                        throw new IOException("illegal characters in string");
                    }
                } else {
                    strNextName = null;
                }
                JsonToken jsonTokenPeek2 = jsonReader.peek();
                JsonElement jsonElementB2 = b(jsonReader, jsonTokenPeek2);
                boolean z = jsonElementB2 != null;
                if (jsonElementB2 == null) {
                    jsonElementB2 = a(jsonReader, jsonTokenPeek2);
                }
                if (jsonElementB instanceof JsonArray) {
                    ((JsonArray) jsonElementB).add(jsonElementB2);
                } else {
                    JsonObject jsonObject = (JsonObject) jsonElementB;
                    if (jsonObject.has(strNextName)) {
                        throw new IOException(LM.n("duplicate key: ", strNextName));
                    }
                    jsonObject.add(strNextName, jsonElementB2);
                }
                if (z) {
                    arrayDeque.addLast(jsonElementB);
                    if (arrayDeque.size() > 100) {
                        throw new IOException("too many recursions");
                    }
                    jsonElementB = jsonElementB2;
                } else {
                    continue;
                }
            } else {
                if (jsonElementB instanceof JsonArray) {
                    jsonReader.endArray();
                } else {
                    jsonReader.endObject();
                }
                if (arrayDeque.isEmpty()) {
                    return jsonElementB;
                }
                jsonElementB = (JsonElement) arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.gson.TypeAdapter
    public final void write(JsonWriter jsonWriter, JsonElement jsonElement) {
        throw new UnsupportedOperationException("write is not supported");
    }

    public /* synthetic */ JsonParser$JsonElementTypeAdapter(int i) {
        this();
    }
}
