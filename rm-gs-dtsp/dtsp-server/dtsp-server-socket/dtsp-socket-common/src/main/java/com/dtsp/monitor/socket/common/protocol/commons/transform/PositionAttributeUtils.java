package com.dtsp.monitor.socket.common.protocol.commons.transform;

import com.dtsp.monitor.socket.common.protocol.basics.BytesAttribute;
import com.dtsp.monitor.socket.common.protocol.commons.transform.attribute.*;
import org.apache.commons.lang3.builder.ReflectionToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.function.Function;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:38
 * @Version 1.0
 */

public abstract class PositionAttributeUtils {
    private static final Logger log = LoggerFactory.getLogger(PositionAttributeUtils.class.getSimpleName());
    private static final Map<Integer, Function<byte[], Attribute>> MAPPER;

    public PositionAttributeUtils() {
    }

    public static Map<Integer, Attribute> transform(List<BytesAttribute> bytesAttributes) {
        if (bytesAttributes == null) {
            return null;
        } else {
            Map<Integer, Attribute> result = new TreeMap();
            Iterator var2 = bytesAttributes.iterator();

            while(var2.hasNext()) {
                BytesAttribute bytesAttribute = (BytesAttribute)var2.next();
                Integer id = bytesAttribute.getId();
                Function<byte[], Attribute> function = (Function)MAPPER.get(id);
                if (function != null) {
                    try {
                        Attribute attribute = (Attribute)function.apply(bytesAttribute.getValue());
                        result.put(attribute.getAttributeId(), attribute);
                    } catch (Exception var7) {
                        Exception e = var7;
                        log.error(bytesAttribute.toString());
                        log.error("set attributes error", e);
                    }
                }
            }

            return result;
        }
    }

    public static List<BytesAttribute> transform(Map<Integer, Attribute> attributes) {
        if (attributes == null) {
            return null;
        } else {
            List<BytesAttribute> result = new ArrayList(attributes.size());
            Iterator var2 = attributes.values().iterator();

            while(var2.hasNext()) {
                Attribute attribute = (Attribute)var2.next();

                try {
                    Integer id = attribute.getAttributeId();
                    byte[] bytes = attribute.toBytes();
                    result.add(new BytesAttribute(id, bytes));
                } catch (Exception var6) {
                    Exception e = var6;
                    log.error(ReflectionToStringBuilder.toString(attribute, ToStringStyle.SHORT_PREFIX_STYLE));
                    log.error("set bytesAttributes error", e);
                }
            }

            return result;
        }
    }

    static {
        Map<Integer, Function<byte[], Attribute>> map = new HashMap(15);
        map.put(1, (bytes) -> {
            return (new Mileage()).formBytes(bytes);
        });
        map.put(2, (bytes) -> {
            return (new Oil()).formBytes(bytes);
        });
        map.put(3, (bytes) -> {
            return (new Speed()).formBytes(bytes);
        });
        map.put(4, (bytes) -> {
            return (new AlarmEventId()).formBytes(bytes);
        });
        map.put(5, (bytes) -> {
            return (new TirePressure()).formBytes(bytes);
        });
        map.put(6, (bytes) -> {
            return (new CarriageTemperature()).formBytes(bytes);
        });
        map.put(17, (bytes) -> {
            return (new OverSpeedAlarm()).formBytes(bytes);
        });
        map.put(18, (bytes) -> {
            return (new InOutAreaAlarm()).formBytes(bytes);
        });
        map.put(19, (bytes) -> {
            return (new RouteDriveTimeAlarm()).formBytes(bytes);
        });
        map.put(37, (bytes) -> {
            return (new Signal()).formBytes(bytes);
        });
        map.put(42, (bytes) -> {
            return (new IoState()).formBytes(bytes);
        });
        map.put(43, (bytes) -> {
            return (new AnalogQuantity()).formBytes(bytes);
        });
        map.put(48, (bytes) -> {
            return (new SignalStrength()).formBytes(bytes);
        });
        map.put(49, (bytes) -> {
            return (new GnssCount()).formBytes(bytes);
        });
        MAPPER = Collections.unmodifiableMap(map);
    }
}