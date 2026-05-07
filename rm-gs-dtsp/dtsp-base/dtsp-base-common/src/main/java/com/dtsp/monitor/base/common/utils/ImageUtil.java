package com.dtsp.monitor.base.common.utils;

import cn.hutool.core.img.ImgUtil;
import cn.hutool.core.io.FileUtil;
import cn.hutool.extra.qrcode.QrCodeUtil;
import cn.hutool.extra.qrcode.QrConfig;
import com.dtsp.monitor.base.common.config.DtspConfig;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.util.Base64;

/**
 * 图片工具
 *
 * @author xsj
 * @date 2022年09月27日 9:48
 **/
public class ImageUtil {

    /**
     *
     * @author xsj
     * @date 2022/09/27 09:52
     * @param width 图片宽度
     * @param height 图片高度
     * @param fontsize 文字大小
     * @param drawStr 文字内容
     * @param x 文字内容X坐标
     * @param y 文字内容Y坐标
     * @param Imgsavepath 文件存放路径
     * @param imgname 文件名称
     * @return
     */
    public static void createImg(int width, int height, int fontsize, String drawStr, int x, int y, String Imgsavepath,String imgname){
        try{
            //int width = 300; // 图片宽
            //int height = 400;// 图片高
            BufferedImage bi = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);// INT精确度达到一定,RGB三原色，高度70,宽度150
            // 得到它的绘制环境(这张图片的笔)
            Graphics2D g2 = (Graphics2D) bi.getGraphics();
            g2.setColor(Color.WHITE); // 设置背景颜色
            g2.fillRect(0, 0, width, height);// 填充整张图片(其实就是设置背景颜色)
            g2.setColor(Color.black);// 设置字体颜色
            //g2.setStroke(new BasicStroke(2.0f)); // 边框加粗
            //g2.drawRect(1, 1, width - 2, height - 2); // 画边框就是黑边框
            // 设置标题的字体,字号,大小
            Font titleFont = new Font("宋体", Font.BOLD, fontsize);
            g2.setFont(titleFont);
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON); // 抗锯齿

            g2.drawString(drawStr, x, y);

            g2.dispose(); // 释放对象
            FileOutputStream o = new FileOutputStream(Imgsavepath+"/qrcode/"+imgname);
            ImageIO.write(bi, "JPEG", o);// 保存图片 JPEG表示保存格式
            o.close();
        }catch (Exception e){
            e.printStackTrace();
        }

    }
    public static void createQrcodeImg(String url, Long id, String name, String upload,String flag){
        try{
            QrConfig config = new QrConfig(300, 300);
            // 设置边距，既二维码和背景之间的边距
            config.setMargin(0);
            // 设置前景色，既二维码颜色（黑色）
            config.setForeColor(Color.BLACK.getRGB());
            // 设置背景色（白色）
            config.setBackColor(Color.WHITE.getRGB());
            // 本地资源路径
            String localPath = DtspConfig.getProfile();
            String drawStr = name;
            String imgname = "qrcodeDemo.jpg";
            //createImg(300,400,20,"",100,370,localPath,imgname);

            String path = upload+"/"+flag+"/"+id+".jpg";
            System.out.println("二维码写入路径："+path);
            QrCodeUtil.generate(url,config, FileUtil.file(path));
            ImgUtil.pressImage(
                    FileUtil.file(localPath+"/qrcodeTemplate/"+imgname),//原图片--底图
                    FileUtil.file(path),//生成的水印图片名称，没有会自动生成
                    ImgUtil.read(FileUtil.file(path)), //水印图片--二维码图
                    0, //x坐标修正值。 默认在中间，偏移量相对于中间偏移
                    -220, //y坐标修正值。 默认在中间，偏移量相对于中间偏移
                    1.0f//透明度：范围是[0.0, 1.0] 之内
            );
            ImgUtil.pressText(//
                    FileUtil.file(path), //
                    FileUtil.file(path), //
                    drawStr, Color.WHITE, //文字
                    new Font("黑体", Font.BOLD, 40), //字体
                    0, //x坐标修正值。 默认在中间，偏移量相对于中间偏移
                    -410, //y坐标修正值。 默认在中间，偏移量相对于中间偏移
                    1.0f//透明度：alpha 必须是范围 [0.0, 1.0] 之内（包含边界值）的一个浮点数字
            );
            ImgUtil.pressText(//
                    FileUtil.file(path), //
                    FileUtil.file(path), //
                    "微信扫码学车报名", Color.WHITE, //文字
                    new Font("黑体", Font.BOLD, 45), //字体
                    0, //x坐标修正值。 默认在中间，偏移量相对于中间偏移
                    40, //y坐标修正值。 默认在中间，偏移量相对于中间偏移
                    1.0f//透明度：alpha 必须是范围 [0.0, 1.0] 之内（包含边界值）的一个浮点数字
            );
        /*File file1 = new File(localPath+"/qrcode/"+imgname);//删除背景图片
        if(file1.exists()){
            file1.delete();
        }*/
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    /**
     * 图片转Base64字符串
     * @param imageFileName
     * @return String 图片base64
     */
    public static String convertImageToBase64Str(String imageFileName) {
        ByteArrayOutputStream baos = null;
        try {
            //获取图片类型
            String suffix = imageFileName.substring(imageFileName.lastIndexOf(".") + 1);
            //构建文件
            File imageFile = new File(imageFileName);
            //通过ImageIO把文件读取成BufferedImage对象
            BufferedImage bufferedImage = ImageIO.read(imageFile);
            //构建字节数组输出流
            baos = new ByteArrayOutputStream();
            //写入流
            ImageIO.write(bufferedImage, suffix, baos);
            //通过字节数组流获取字节数组
            byte[] bytes = baos.toByteArray();
            //获取JDK8里的编码器Base64.Encoder转为base64字符
            return Base64.getEncoder().encodeToString(bytes);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (baos != null) {
                    baos.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    /**
     * Base64字符串转图片
     * @param base64String
     * @param imageFileName
     */
    public static void convertBase64StrToImage(String base64String, String imageFileName, String upload) {
        ByteArrayInputStream bais = null;
        try {
            //获取图片类型
            String suffix = imageFileName.substring(imageFileName.lastIndexOf(".") + 1);
            //获取JDK8里的解码器Base64.Decoder,将base64字符串转为字节数组
            byte[] bytes = Base64.getDecoder().decode(base64String);
            //构建字节数组输入流
            bais = new ByteArrayInputStream(bytes);
            //通过ImageIO把字节数组输入流转为BufferedImage
            BufferedImage bufferedImage = ImageIO.read(bais);
            //构建文件
            File imageFile = new File(upload+imageFileName);
            //写入生成文件
            ImageIO.write(bufferedImage, suffix, imageFile);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (bais != null) {
                    bais.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    public static void createMiniQrcodeImg(String filepath, Long id, String name, String upload){
        try{
            filepath = upload+filepath;
            // 本地资源路径
            String localPath = DtspConfig.getProfile();
            String drawStr = name;
            String imgname = "miniQrcodeDemo.jpg";
            //createImg(300,400,20,"",100,370,localPath,imgname);
            ImgUtil.pressImage(
                    FileUtil.file(localPath+"/qrcodeTemplate/"+imgname),//原图片--底图
                    FileUtil.file(filepath),//生成的水印图片名称，没有会自动生成
                    ImgUtil.read(FileUtil.file(filepath)), //水印图片--二维码图
                    0, //x坐标修正值。 默认在中间，偏移量相对于中间偏移
                    0, //y坐标修正值。 默认在中间，偏移量相对于中间偏移
                    1.0f//透明度：范围是[0.0, 1.0] 之内
            );
            ImgUtil.pressText(//
                    FileUtil.file(filepath), //
                    FileUtil.file(filepath), //
                    drawStr, Color.WHITE, //文字
                    new Font("黑体", Font.BOLD, 40), //字体
                    0, //x坐标修正值。 默认在中间，偏移量相对于中间偏移
                    -300, //y坐标修正值。 默认在中间，偏移量相对于中间偏移
                    1.0f//透明度：alpha 必须是范围 [0.0, 1.0] 之内（包含边界值）的一个浮点数字
            );
        /*File file1 = new File(localPath+"/qrcode/"+imgname);//删除背景图片
        if(file1.exists()){
            file1.delete();
        }*/
        }catch (Exception e){
            e.printStackTrace();
        }

    }
}
