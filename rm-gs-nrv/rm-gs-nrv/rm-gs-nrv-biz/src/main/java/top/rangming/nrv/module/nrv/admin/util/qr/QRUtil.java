package top.rangming.nrv.module.nrv.admin.util.qr;


import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import org.springframework.core.io.ClassPathResource;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;

public class QRUtil {
    public static byte[] geneQR(String url) throws WriterException, IOException {
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(url, BarcodeFormat.QR_CODE, 300, 300);
        BufferedImage qrCodeImage =MatrixToImageWriter.toBufferedImage(bitMatrix);
        // 转换为字节数组
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(qrCodeImage, "png", baos);
        byte[] imageBytes = baos.toByteArray();
        return imageBytes;
    }
    public static byte[] getQR(String url) throws WriterException, IOException {
        byte[] qrCodeBytes = geneQR(url); // 你的二维码生成方法

        try {
            // 1. 将byte[]转为Image对象
            Image qrCodeImage = ImageIO.read(new ByteArrayInputStream(qrCodeBytes));

            // 2. 读取背景图（如果背景图也是byte[]，同样用ImageIO.read转换）
//            InputStream backgroundStream = QRUtil.class.getClassLoader().getResourceAsStream("images/background.png");
//            if (backgroundStream == null) {
//                throw new RuntimeException("未找到背景图资源，请检查路径是否正确");
//            }
//            Image backgroundImage = ImageIO.read(backgroundStream);
            ClassPathResource classPathResource = new ClassPathResource("images/backgroud.png");
            Image backgroundImage = ImageIO.read(classPathResource.getInputStream());

            // 3. 创建画布，开始拼接
            BufferedImage combined = new BufferedImage(
                    backgroundImage.getWidth(null),
                    backgroundImage.getHeight(null),
                    BufferedImage.TYPE_INT_RGB
            );

            Graphics2D g = combined.createGraphics();

            // 绘制背景图
            g.drawImage(backgroundImage, 0, 0, null);

            // 绘制二维码（指定位置和大小）
            int qrX = 240; // 二维码X坐标
            int qrY = 180; // 二维码Y坐标
            int qrWidth = 300; // 二维码宽度
            int qrHeight = 300; // 二维码高度
            g.drawImage(qrCodeImage, qrX, qrY, qrWidth, qrHeight, null);

            // 4. 添加文字（可选）
            g.setColor(Color.WHITE);
            g.setFont(new Font("黑体", Font.BOLD, 40));
            g.drawString("扫码报名", 150, 150); // 文字位置
            g.dispose();

            // 5. 转换为byte[]返回（如果需要）
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(combined, "png", baos);
            byte[] resultBytes = baos.toByteArray();
            return resultBytes;
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("图片处理失败");
        }

    }

    public static void main(String[] args) {
        try {
            // 测试URL，可替换为你需要生成二维码的链接
            String testUrl = "https://www.example.com";

            // 生成二维码字节数组
            byte[] qrBytes = getQR(testUrl);

            // 将二维码保存到当前目录
            File outputFile = new File("qrcode_test.png");
            BufferedImage image = ImageIO.read(new java.io.ByteArrayInputStream(qrBytes));
            ImageIO.write(image, "png", outputFile);

            System.out.println("二维码已成功保存到：" + outputFile.getAbsolutePath());
        } catch (WriterException | IOException e) {
            System.err.println("生成二维码失败：" + e.getMessage());
            e.printStackTrace();
        }
    }

}
