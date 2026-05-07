package com.dtsp.monitor.socket.common.protocol.codec;

import com.dtsp.monitor.socket.common.framework.commons.transform.ByteBufUtils;
import com.dtsp.monitor.socket.common.framework.orm.BeanMetadata;
import com.dtsp.monitor.socket.common.framework.orm.MessageHelper;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import io.netty.buffer.ByteBuf;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:29
 * @Version 1.0
 */
public class DataFrameMessageDecoder extends JTMessageDecoder {
    private BeanMetadata<? extends AbstractMessage> dataFrameMetadata;
    private byte[] dataFramePrefix;

    public DataFrameMessageDecoder(String basePackage, Class<? extends AbstractMessage> dataFrameClass, byte[] dataFramePrefix) {
        super(basePackage);
        this.dataFrameMetadata = MessageHelper.getBeanMetadata(dataFrameClass, 0);
        this.dataFramePrefix = dataFramePrefix;
    }

    public AbstractMessage decode(ByteBuf buf, int version) {
        return ByteBufUtils.startsWith(buf, this.dataFramePrefix) ? (AbstractMessage)this.dataFrameMetadata.decode(buf) : super.decode(buf, 0);
    }
}