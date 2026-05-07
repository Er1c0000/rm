package com.dtsp.monitor.socket.common.protocol.commons.transform;

import com.dtsp.monitor.socket.common.framework.commons.transform.Bytes;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;
import com.dtsp.monitor.socket.common.protocol.basics.BytesParameter;
import com.dtsp.monitor.socket.common.protocol.commons.Charsets;

import java.util.*;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:38
 * @Version 1.0
 */

public class TerminalParameterUtils {
    private static final Map<Integer, DataType> MAPPER;

    public TerminalParameterUtils() {
    }

    public static Map<Integer, String> transform(List<BytesParameter> bytesParameters) {
        if (bytesParameters == null) {
            return null;
        } else {
            Map<Integer, String> result = new TreeMap();
            Iterator var2 = bytesParameters.iterator();

            while(var2.hasNext()) {
                BytesParameter bytesParameter = (BytesParameter)var2.next();
                Integer id = bytesParameter.getId();
                result.put(id, String.valueOf(toValue(id, bytesParameter.getValue())));
            }

            return result;
        }
    }

    public static List<BytesParameter> transform(Map<Integer, String> parameters) {
        if (parameters == null) {
            return null;
        } else {
            List<BytesParameter> result = new ArrayList(parameters.size());
            Iterator var2 = parameters.entrySet().iterator();

            while(var2.hasNext()) {
                Map.Entry<Integer, String> entry = (Map.Entry)var2.next();
                Integer id = (Integer)entry.getKey();
                result.add(new BytesParameter(id, toBytes(id, (String)entry.getValue())));
            }

            return result;
        }
    }

    public static Object toValue(int id, byte[] bytes) {
        DataType dataType = (DataType)MAPPER.get(id);
        if (dataType != null) {
            switch (dataType) {
                case WORD:
                    return Bytes.getInt16(bytes, 0);
                case DWORD:
                    return Bytes.getInt32(bytes, 0);
                case BYTE:
                    return bytes[0];
                case BYTES:
                    return bytes;
            }
        }

        return new String(bytes, Charsets.GBK);
    }

    public static byte[] toBytes(int id, String value) {
        DataType dataType = (DataType)MAPPER.get(id);
        if (dataType != null) {
            switch (dataType) {
                case WORD:
                    return Bytes.setInt16(new byte[2], 0, Integer.parseInt(value));
                case DWORD:
                    return Bytes.setInt32(new byte[4], 0, Integer.parseInt(value));
                case BYTE:
                    return new byte[]{(byte)Integer.parseInt(value)};
                case BYTES:
                default:
                    break;
                case STRING:
                    return value.getBytes(Charsets.GBK);
            }
        }

        return null;
    }

    public static byte[] toBytes(int id, int value) {
        DataType dataType = (DataType)MAPPER.get(id);
        if (dataType != null) {
            switch (dataType) {
                case WORD:
                    return Bytes.setInt16(new byte[2], 0, value);
                case DWORD:
                    return Bytes.setInt32(new byte[4], 0, value);
                case BYTE:
                    return new byte[]{(byte)value};
            }
        }

        return null;
    }

    static {
        Map<Integer, DataType> map = new HashMap(ParameterType.values().length);
        Arrays.stream(ParameterType.values()).forEach((p) -> {
            DataType var10000 = (DataType)map.put(p.id, p.type);
        });
        MAPPER = Collections.unmodifiableMap(map);
    }
}
