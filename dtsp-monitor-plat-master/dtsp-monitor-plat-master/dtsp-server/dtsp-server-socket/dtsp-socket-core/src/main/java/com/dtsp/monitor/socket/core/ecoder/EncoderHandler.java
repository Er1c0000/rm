package com.dtsp.monitor.socket.core.ecoder;

import cn.hutool.core.util.HexUtil;
import com.dtsp.monitor.socket.core.entity.MessageProtocol;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 编码器
 * @author mlx99
 *
 */
public class EncoderHandler extends MessageToByteEncoder {
	private static final Logger logger = LoggerFactory.getLogger(MessageToByteEncoder.class);

	protected void encode(ChannelHandlerContext ctx, Object msg, ByteBuf out) throws Exception {
		if (msg instanceof MessageProtocol) {
			MessageProtocol protocol = (MessageProtocol) msg;
			out.writeBytes(protocol.getStx());
			out.writeBytes(protocol.getLen());
			out.writeBytes(protocol.getVersion());

			out.writeBytes(protocol.getAddrType());
			out.writeBytes(protocol.getAddr());
			out.writeBytes(protocol.getCode());
			out.writeBytes(protocol.getDataCode());
			out.writeBytes(protocol.getSessionId());
			out.writeBytes(protocol.getData());
			out.writeBytes(protocol.getCrc());
			out.writeBytes(protocol.getEtx());
			//打印返回报文
			ByteBuf buf = out.copy();
			byte[] b = new byte[buf.readableBytes()];
			// 复制内容到字节数组b
			buf.readBytes(b);
			String outStr = HexUtil.encodeHexStr(b);
			logger.info("数据编码成功：" + outStr.toUpperCase());
		} else {
			logger.info("不支持的数据协议：" + msg.getClass() + "\t期待的数据协议类是：" + MessageProtocol.class);
			//不支持的协议直接返回原类型数据
			out.writeBytes(msg.toString().getBytes());
		}
	}
}
