package com.dtsp.monitor.base.file.utils.img;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

public class ImageUtil {

    /**
     * 小图片贴到大图片形成一张图(合成)
     * @param bigFilename  大图片文件名
     * @param smallPath 小图片路径
     * @param outFilePath 输出路径
     * @param texts 写入文本
     * @param bo 是否压缩图片：true-压缩，false-不压缩
      * @return
     */
    public static String overlapImage(String bigFilename, String smallPath, String outFilePath, String[] texts,boolean bo) {
        BufferedImage small = null;
        BufferedImage big = null;
        try {
            Graphics2D g =null;
            int x = 0;
            int y = 0;
            boolean hasImg = false;
            try {
                /**
                 * 卡板背景 1008*636px
                 */
                //Image image = new ImageIcon(bigFilename).getImage();
                Image image = Toolkit.getDefaultToolkit().getImage(bigFilename);
                if(bo) {
                    big = PicUtils.resize(BufferedImageBuilder.toBufferedImage(image), 1008, 636);
                }else{
                    big = BufferedImageBuilder.toBufferedImage(image);
                }
                g = big.createGraphics();
            }catch (Exception e){
                e.printStackTrace();
                throw new RuntimeException(e.getMessage());
            }
            try {
                if (null!=smallPath&&!"".equals(smallPath)){
                    /**
                     * 人像 ：295*413px
                     */
                    File file = new File(smallPath);
                    if(file.exists()){
                        Image image = ImageIO.read(new File(smallPath));
                        //Image image = new ImageIcon(smallPath).getImage();
                        if(bo) {
                            //small = PicUtils.resize(BufferedImageBuilder.toBufferedImage(Toolkit.getDefaultToolkit().getImage(smallPath)),168,224);
                            small = PicUtils.resize(BufferedImageBuilder.toBufferedImage(image),168,224);
                        }else{
                            small = BufferedImageBuilder.toBufferedImage(image);
                        }
                        hasImg = true;
                    }
                }
            }catch (Exception e){
                e.printStackTrace();
            }
            if (hasImg){
                x = (big.getWidth() - small.getWidth())-20;
                y = (big.getHeight() -small.getHeight())-20;
                g.drawImage(small, x, y, small.getWidth(), small.getHeight(), null);
            }else{
                x = big.getWidth()-20;
            }
            if (null!=texts){
                int fontsize = 40;
                int xText = x-20;
                int yText =big.getHeight()-fontsize;
                Font font = new Font("微软雅黑", Font.BOLD, fontsize);//字体
                g.setFont(font);
                int yTextOffset = fontsize+20;
                g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                for (String str :texts){
                    if (null==str||str.equals("")) continue;
                    g = setText(str,g,xText,fontsize,yText);
                    yText=yText - yTextOffset;
                }
            }
            g.dispose();

            File file = new File(outFilePath);
            if(!file.exists()){
                file.mkdirs();
            }
            ImageIO.write(big, outFilePath.split("\\.")[1], new File(outFilePath));
            return outFilePath;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e.getMessage());
        }
    }

    public static Graphics2D setText(String text, Graphics2D g, int initXText, int fontsize, int yText){
        int rale = fontsize;
        if (!isChinese(text.toCharArray())){
            rale = fontsize/2;
        }
        //System.out.println(rale);
        int xText = initXText -  rale*text.length();
        g.drawString(text, xText, yText);  //加文字
        return g;
    }

    private static final boolean isChinese(char[] c) {
        for(char c1 :c){
            Character.UnicodeBlock ub = Character.UnicodeBlock.of(c1);
            if (ub == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS
                    || ub == Character.UnicodeBlock.CJK_COMPATIBILITY_IDEOGRAPHS
                    || ub == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS_EXTENSION_A
                    || ub == Character.UnicodeBlock.GENERAL_PUNCTUATION
                    || ub == Character.UnicodeBlock.CJK_SYMBOLS_AND_PUNCTUATION
                    || ub == Character.UnicodeBlock.HALFWIDTH_AND_FULLWIDTH_FORMS) {
                return true;
            }
        }
        return false;
    }


}
