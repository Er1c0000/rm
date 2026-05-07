package com.dtsp.monitor.socket.common.framework.codec;

import com.dtsp.monitor.socket.common.framework.commons.transform.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.TooLongFrameException;
import io.netty.util.internal.ObjectUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:52
 * @Version 1.0
 */
public class DelimiterBasedFrameDecoder extends ByteToMessageDecoder {
    private final Delimiter[] delimiters;
    private final int maxFrameLength;
    private final boolean failFast;
    private boolean discardingTooLongFrame;
    private int tooLongFrameLength;
    private static final Logger log = LoggerFactory.getLogger(DelimiterBasedFrameDecoder.class.getSimpleName());

    public DelimiterBasedFrameDecoder(int maxFrameLength, Delimiter... delimiters) {
        this(maxFrameLength, true, delimiters);
    }

    public DelimiterBasedFrameDecoder(int maxFrameLength, boolean failFast, Delimiter... delimiters) {
        System.out.println("DelimiterBasedFrameDecoder>>>>>>>>>>>>>>");
        validateMaxFrameLength(maxFrameLength);
        ObjectUtil.checkNonEmpty(delimiters, "delimiters");
        this.delimiters = delimiters;
        this.maxFrameLength = maxFrameLength;
        this.failFast = failFast;
    }

    @Override
    protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) throws Exception {
        if (in != null && in.readableBytes() > 0) {
            try {
                // 直接读取最后一个字节进行比较，避免转换为十六进制字符串
                int lastByteIndex = in.writerIndex() - 1;
                if (lastByteIndex >= 0 && in.getByte(lastByteIndex) == 0x7e) {
                    Object decoded = this.decode(ctx, in);
                    if (decoded != null) {
                        out.add(decoded);
                    } else {
                        in.clear();
                    }
                }
            } catch (Exception e) {
                // 记录异常日志并处理
                log.error("Error during decoding", e);
                in.clear(); // 清空缓冲区以防止无限循环
            }
            /*
            String hexDump = ByteBufUtil.hexDump(in);
            if (StringUtils.endsWithIgnoreCase(hexDump, "7e")) {
                Object decoded = this.decode(ctx, in);
                if (decoded != null) {
                    out.add(decoded);
                } else {
                    in.clear();
                }
            }
            */
        }
    }

    protected Object decode(ChannelHandlerContext ctx, ByteBuf buffer) throws Exception {
        int minFrameLength = Integer.MAX_VALUE;
        Delimiter minDelim = null;
        Delimiter[] delimiters = this.delimiters;
        int delimiterCount = delimiters.length;

        for (int i = 0; i < delimiterCount; ++i) {
            Delimiter delim = delimiters[i];
            if (buffer.readableBytes() >= delim.value.length) {
                int frameLength = ByteBufUtils.indexOf(buffer, delim.value);
                if (frameLength >= 0 && frameLength < minFrameLength) {
                    minFrameLength = frameLength;
                    minDelim = delim;
                }
            }
        }

        if (minDelim != null) {
            int minDelimLength = minDelim.value.length;
            if (this.discardingTooLongFrame) {
                this.discardingTooLongFrame = false;
                skipBytes(buffer, minFrameLength + minDelimLength);
                int tooLongFrameLength = this.tooLongFrameLength;
                this.tooLongFrameLength = 0;
                if (!this.failFast) {
                    this.fail((long)tooLongFrameLength);
                }
                return null;
            } else if (minFrameLength > this.maxFrameLength) {
                skipBytes(buffer, minFrameLength + minDelimLength);
                this.fail((long)minFrameLength);
                return null;
            } else {
                ByteBuf frame;
                if (minDelim.strip) {
                    frame = buffer.readRetainedSlice(minFrameLength);
                    skipBytes(buffer, minDelimLength);
                } else {
                    frame = buffer.readRetainedSlice(minFrameLength + minDelimLength);
                    skipBytes(buffer, minFrameLength + minDelimLength);
                }
                return frame;
            }
        } else {
            int readableBytes = buffer.readableBytes();
            if (readableBytes > 0) {
                if (!this.discardingTooLongFrame) {
                    if (readableBytes > this.maxFrameLength) {
                        this.tooLongFrameLength = readableBytes;
                        skipBytes(buffer, readableBytes);
                        this.discardingTooLongFrame = true;
                        if (this.failFast) {
                            this.fail((long)this.tooLongFrameLength);
                        }
                    }
                } else {
                    this.tooLongFrameLength += readableBytes;
                    skipBytes(buffer, readableBytes);
                }
            }
            return null;
        }
    }

    private void skipBytes(ByteBuf buffer, int length) {
        buffer.skipBytes(length);
    }


    /*
    protected Object decode(ChannelHandlerContext ctx, ByteBuf buffer) throws Exception {
        int minFrameLength = Integer.MAX_VALUE;
        Delimiter minDelim = null;
        Delimiter[] var5 = this.delimiters;
        int var6 = var5.length;

        int tooLongFrameLength;
        for(tooLongFrameLength = 0; tooLongFrameLength < var6; ++tooLongFrameLength) {
            Delimiter delim = var5[tooLongFrameLength];
            int frameLength = ByteBufUtils.indexOf(buffer, delim.value);
            if (frameLength >= 0 && frameLength < minFrameLength) {
                minFrameLength = frameLength;
                minDelim = delim;
            }
        }

        if (minDelim != null) {
            int minDelimLength = minDelim.value.length;
            if (this.discardingTooLongFrame) {
                this.discardingTooLongFrame = false;
                buffer.skipBytes(minFrameLength + minDelimLength);
                tooLongFrameLength = this.tooLongFrameLength;
                this.tooLongFrameLength = 0;
                if (!this.failFast) {
                    this.fail((long)tooLongFrameLength);
                }

                return null;
            } else if (minFrameLength > this.maxFrameLength) {
                buffer.skipBytes(minFrameLength + minDelimLength);
                this.fail((long)minFrameLength);
                return null;
            } else {
                ByteBuf frame;
                if (minDelim.strip) {
                    frame = buffer.readRetainedSlice(minFrameLength);
                    buffer.skipBytes(minDelimLength);
                } else {
                    frame = buffer.readRetainedSlice(minFrameLength + minDelimLength);

                    buffer.skipBytes(minFrameLength + minDelimLength);
                }

                return frame;
            }
        } else {
            if (!this.discardingTooLongFrame) {
                if (buffer.readableBytes() > this.maxFrameLength) {
                    this.tooLongFrameLength = buffer.readableBytes();
                    buffer.skipBytes(buffer.readableBytes());
                    this.discardingTooLongFrame = true;
                    if (this.failFast) {
                        this.fail((long)this.tooLongFrameLength);
                    }
                }
            } else {
                this.tooLongFrameLength += buffer.readableBytes();
                buffer.skipBytes(buffer.readableBytes());
            }
            return null;
        }

    }
    */



    private void fail(long frameLength) {
        if (frameLength > 0L) {
            throw new TooLongFrameException("frame length exceeds " + this.maxFrameLength + ": " + frameLength + " - discarded");
        } else {
            throw new TooLongFrameException("frame length exceeds " + this.maxFrameLength + " - discarding");
        }
    }

    private static void validateMaxFrameLength(int maxFrameLength) {
        ObjectUtil.checkPositive(maxFrameLength, "maxFrameLength");
    }
}
